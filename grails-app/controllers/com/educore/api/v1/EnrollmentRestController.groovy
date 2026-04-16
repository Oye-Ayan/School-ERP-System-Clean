package com.educore.api.v1

import com.educore.EnrollmentService
import com.educore.domain.*
import grails.converters.JSON
import grails.validation.ValidationException

import grails.gorm.transactions.Transactional
@Transactional
class EnrollmentRestController {

    EnrollmentService enrollmentService

    static responseFormats = ['json']
    static allowedMethods = [index: 'GET', show: 'GET', save: 'POST', update: ['PUT','PATCH'], delete: 'DELETE']

    def index(Integer page, Integer size, Long studentId, Long classId, Long subjectId, String academicYear) {
        int max = Math.min(size ?: 20, 100)
        int pageIndex = (page ?: 1) - 1
        int offset = pageIndex * max

        def query = Enrollment.where {}

        if (studentId) {
            def student = Student.get(studentId)
            if (student) query = query.where { student == student }
        }

        if (classId) {
            def schoolClass = SchoolClass.get(classId)
            if (schoolClass) query = query.where { schoolClass == schoolClass }
        }

        if (subjectId) {
            def subject = Subject.get(subjectId)
            if (subject) query = query.where { subject == subject }
        }

        if (academicYear) {
            query = query.where { academicYear == academicYear }
        }

        def enrollments = query.list(max: max, offset: offset, sort: 'dateCreated', order: 'desc')
        def total = query.count()

        render([items: enrollments.collect { toDto(it) }, page: page ?: 1, size: max, total: total] as JSON)
    }

    def show(Long id) {
        def enrollment = enrollmentService.get(id)
        if (!enrollment) {
            response.status = 404
render([error: 'NOT_FOUND', message: 'Enrollment not found'] as JSON)
            return
        }
        render toDto(enrollment) as JSON
    }

    def save() {
        def payload = request.JSON

        def student = Student.get(payload.studentId as Long)
        if (!student) { response.status = 400
        render([error: 'INVALID_STUDENT'] as JSON); return }

        def schoolClass = SchoolClass.get(payload.classId as Long)
        if (!schoolClass) { response.status = 400
        render([error: 'INVALID_CLASS'] as JSON); return }

        def subject = Subject.get(payload.subjectId as Long)
        if (!subject) { response.status = 400
        render([error: 'INVALID_SUBJECT'] as JSON); return }

        def enrollmentDate = null
        try { enrollmentDate = payload.enrollmentDate ? java.sql.Date.valueOf(payload.enrollmentDate.toString()) : new Date() } catch (e) {}

        def enrollment = new Enrollment(
                student: student,
                schoolClass: schoolClass,
                subject: subject,
                academicYear: payload.academicYear ?: '2024-2025',
                semester: payload.semester ?: 'FIRST',
                status: payload.status ?: 'ENROLLED',
                enrollmentDate: enrollmentDate
        )

        if (!enrollment.save()) {
            response.status = 422
render([error: 'VALIDATION_ERROR', details: enrollment.errors.allErrors*.defaultMessage] as JSON)
            return
        }

        response.status = 201
        render(toDto(enrollment) as JSON)
    }

    def update(Long id) {
        def enrollment = enrollmentService.get(id)
        if (!enrollment) { response.status = 404
        render([error: 'NOT_FOUND'] as JSON); return }

        def payload = request.JSON

        if (payload.student?.id) enrollment.student = Student.get(payload.student.id as Long)
        if (payload.schoolClass?.id) enrollment.schoolClass = SchoolClass.get(payload.schoolClass.id as Long)
        if (payload.subject?.id) enrollment.subject = Subject.get(payload.subject.id as Long)

        enrollment.academicYear = payload.academicYear ?: enrollment.academicYear
        enrollment.semester = payload.semester ?: enrollment.semester
        enrollment.status = payload.status ?: enrollment.status

        if (payload.enrollmentDate) {
            try {
                enrollment.enrollmentDate = java.sql.Date.valueOf(payload.enrollmentDate.toString())
            } catch (e) {}
        }

        if (!enrollment.save()) {
            response.status = 422
render([error: 'VALIDATION_ERROR', details: enrollment.errors.allErrors*.defaultMessage] as JSON)
            return
        }

        render toDto(enrollment) as JSON
    }

    def delete(Long id) {
        try {
            enrollmentService.delete(id)
            response.status = 204
        render text: ''
        } catch (e) {
            response.status = 400
render([error: 'DELETE_FAILED', message: e.message] as JSON)
        }
    }

    private Map toDto(Enrollment e) {
        [
                id: e.id,
                student: e.student ? [id: e.student.id, studentId: e.student.studentId, fullName: e.student.user.fullName] : null,
                schoolClass: e.schoolClass ? [id: e.schoolClass.id, name: e.schoolClass.name] : null,
                subject: e.subject ? [id: e.subject.id, code: e.subject.code, name: e.subject.name] : null,
                academicYear: e.academicYear,
                semester: e.semester,
                status: e.status,
                enrollmentDate: e.enrollmentDate,
                dateCreated: e.dateCreated,
                lastUpdated: e.lastUpdated
        ]
    }
}
