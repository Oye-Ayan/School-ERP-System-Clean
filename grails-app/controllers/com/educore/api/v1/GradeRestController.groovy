package com.educore.api.v1

import com.educore.GradeService
import com.educore.domain.*
import grails.converters.JSON
import grails.validation.ValidationException

import grails.gorm.transactions.Transactional
@Transactional
class GradeRestController {

    GradeService gradeService

    static responseFormats = ['json']
    static allowedMethods = [index: 'GET', show: 'GET', save: 'POST', update: ['PUT','PATCH'], delete: 'DELETE']

    def index(Integer page, Integer size, Long studentId, Long classId, String semester) {
        int max = Math.min(size ?: 20, 100)
        int pageIndex = (page ?: 1) - 1
        int offset = pageIndex * max

        def query = Grade.where {}

        if (studentId) {
            def student = Student.get(studentId)
            if (student) query = query.where { student == student }
        }

        if (classId) {
            def schoolClass = SchoolClass.get(classId)
            if (schoolClass) query = query.where { schoolClass == schoolClass }
        }

        if (semester) {
            query = query.where { semester == semester }
        }

        def grades = query.list(max: max, offset: offset, sort: 'examDate', order: 'desc')
        def total = query.count()

        render([items: grades.collect { toDto(it) }, page: page ?: 1, size: max, total: total] as JSON)
    }

    def show(Long id) {
        def grade = gradeService.get(id)
        if (!grade) {
            response.status = 404
render([error: 'NOT_FOUND', message: 'Grade not found'] as JSON)
            return
        }
        render toDto(grade) as JSON
    }

    def save() {
        def payload = request.JSON

        def student = Student.get(payload.studentId as Long)
        if (!student) { response.status = 400
        render([error: 'INVALID_STUDENT'] as JSON); return }

        def subject = Subject.get(payload.subjectId as Long)
        if (!subject) { response.status = 400
        render([error: 'INVALID_SUBJECT'] as JSON); return }

        def schoolClass = SchoolClass.get(payload.classId as Long)
        if (!schoolClass) { response.status = 400
        render([error: 'INVALID_CLASS'] as JSON); return }

        def gradedBy = null
        if (payload.gradedById) {
            gradedBy = Teacher.get(payload.gradedById as Long)
        }

        def examDate = null
        try { examDate = payload.examDate ? java.sql.Date.valueOf(payload.examDate.toString()) : null } catch (e) {}

        def grade = new Grade(
                student: student,
                subject: subject,
                schoolClass: schoolClass,
                gradedBy: gradedBy,
                academicYear: payload.academicYear ?: '2024-2025',
                semester: payload.semester ?: 'FIRST',
                marksObtained: payload.marksObtained ? new BigDecimal(payload.marksObtained.toString()) : null,
                totalMarks: payload.totalMarks ? new BigDecimal(payload.totalMarks.toString()) : 100,
                grade: payload.grade ?: null,
                examType: payload.examType ?: 'MIDTERM',
                remarks: payload.remarks ?: null,
                examDate: examDate
        )

        if (!grade.save()) {
            response.status = 422
render([error: 'VALIDATION_ERROR', details: grade.errors.allErrors*.defaultMessage] as JSON)
            return
        }

        response.status = 201
        render(toDto(grade) as JSON)
    }

    def update(Long id) {
        def grade = gradeService.get(id)
        if (!grade) { response.status = 404
        render([error: 'NOT_FOUND'] as JSON); return }

        def payload = request.JSON

        if (payload.student?.id) grade.student = Student.get(payload.student.id as Long)
        if (payload.subject?.id) grade.subject = Subject.get(payload.subject.id as Long)
        if (payload.schoolClass?.id) grade.schoolClass = SchoolClass.get(payload.schoolClass.id as Long)
        if (payload.gradedBy?.id) grade.gradedBy = Teacher.get(payload.gradedBy.id as Long)

        grade.academicYear = payload.academicYear ?: grade.academicYear
        grade.semester = payload.semester ?: grade.semester
        grade.marksObtained = payload.marksObtained ? new BigDecimal(payload.marksObtained.toString()) : grade.marksObtained
        grade.totalMarks = payload.totalMarks ? new BigDecimal(payload.totalMarks.toString()) : grade.totalMarks
        grade.grade = payload.grade ?: grade.grade
        grade.examType = payload.examType ?: grade.examType
        grade.remarks = payload.remarks ?: grade.remarks

        if (payload.examDate) {
            try {
                grade.examDate = java.sql.Date.valueOf(payload.examDate.toString())
            } catch (e) {}
        }

        if (!grade.save()) {
            response.status = 422
render([error: 'VALIDATION_ERROR', details: grade.errors.allErrors*.defaultMessage] as JSON)
            return
        }

        render toDto(grade) as JSON
    }

    def delete(Long id) {
        try {
            gradeService.delete(id)
            response.status = 204
        render text: ''
        } catch (e) {
            response.status = 400
render([error: 'DELETE_FAILED', message: e.message] as JSON)
        }
    }

    private Map toDto(Grade g) {
        [
                id: g.id,
                student: g.student ? [id: g.student.id, studentId: g.student.studentId, fullName: g.student.user.fullName] : null,
                subject: g.subject ? [id: g.subject.id, code: g.subject.code, name: g.subject.name] : null,
                schoolClass: g.schoolClass ? [id: g.schoolClass.id, name: g.schoolClass.name] : null,
                gradedBy: g.gradedBy ? [id: g.gradedBy.id, teacherId: g.gradedBy.teacherId, fullName: g.gradedBy.user.fullName] : null,
                academicYear: g.academicYear,
                semester: g.semester,
                marksObtained: g.marksObtained,
                totalMarks: g.totalMarks,
                percentage: g.percentage?.round(2),
                grade: g.grade,
                examType: g.examType,
                remarks: g.remarks,
                examDate: g.examDate,
                dateCreated: g.dateCreated,
                lastUpdated: g.lastUpdated
        ]
    }
}
