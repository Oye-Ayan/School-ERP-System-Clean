package com.educore.api.v1

import com.educore.SchoolClassService
import com.educore.domain.*
import grails.converters.JSON
import grails.validation.ValidationException

import grails.gorm.transactions.Transactional
@Transactional
class SchoolClassRestController {

    SchoolClassService schoolClassService

    static responseFormats = ['json']
    static allowedMethods = [index: 'GET', show: 'GET', save: 'POST', update: ['PUT','PATCH'], delete: 'DELETE']

    def index(Integer page, Integer size, String q, String status, String academicYear) {
        int max = Math.min(size ?: 20, 100)
        int pageIndex = (page ?: 1) - 1
        int offset = pageIndex * max

        def query = SchoolClass.where {}

        if (q) {
            query = query.where {
                name =~ "%${q}%" ||
                        section =~ "%${q}%"
            }
        }

        if (status) {
            query = query.where { status == status }
        }

        if (academicYear) {
            query = query.where { academicYear == academicYear }
        }

        def classes = query.list(max: max, offset: offset, sort: 'name')
        def total = query.count()

        render([items: classes.collect { toDto(it) }, page: page ?: 1, size: max, total: total] as JSON)
    }

    def show(Long id) {
        def schoolClass = schoolClassService.get(id)
        if (!schoolClass) {
            response.status = 404
render([error: 'NOT_FOUND', message: 'School class not found'] as JSON)
            return
        }

        def students = Student.findAllBySchoolClass(schoolClass)
        def studentCount = students.size()
        def timetable = Timetable.findAllBySchoolClassAndIsActive(schoolClass, true, [sort: ['dayOfWeek', 'startTime']])

        render(toDetailedDto(schoolClass, studentCount, timetable) as JSON)
    }

    def save() {
        def payload = request.JSON

        def classTeacher = null
        if (payload.classTeacherId) {
            classTeacher = Teacher.get(payload.classTeacherId as Long)
        }

        def schoolClass = new SchoolClass(
                name: payload.name,
                section: payload.section ?: null,
                academicYear: payload.academicYear ?: '2024-2025',
                classTeacher: classTeacher,
                capacity: payload.capacity ? (payload.capacity as Integer) : 40,
                status: payload.status ?: 'ACTIVE'
        )

        if (!schoolClass.save()) {
            response.status = 422
render([error: 'VALIDATION_ERROR', details: schoolClass.errors.allErrors*.defaultMessage] as JSON)
            return
        }

        response.status = 201
        render(toDto(schoolClass) as JSON)
    }

    def update(Long id) {
        def schoolClass = schoolClassService.get(id)
        if (!schoolClass) { response.status = 404
        render([error: 'NOT_FOUND'] as JSON); return }

        def payload = request.JSON

        if (payload.classTeacher?.id) {
            schoolClass.classTeacher = Teacher.get(payload.classTeacher.id as Long)
        } else if (payload.classTeacherId) {
            schoolClass.classTeacher = Teacher.get(payload.classTeacherId as Long)
        }

        schoolClass.name = payload.name ?: schoolClass.name
        schoolClass.section = payload.section ?: schoolClass.section
        schoolClass.academicYear = payload.academicYear ?: schoolClass.academicYear
        schoolClass.capacity = payload.capacity ? (payload.capacity as Integer) : schoolClass.capacity
        schoolClass.status = payload.status ?: schoolClass.status

        if (!schoolClass.save()) {
            response.status = 422
render([error: 'VALIDATION_ERROR', details: schoolClass.errors.allErrors*.defaultMessage] as JSON)
            return
        }

        render toDto(schoolClass) as JSON
    }

    def delete(Long id) {
        try {
            schoolClassService.delete(id)
            response.status = 204
        render text: ''
        } catch (e) {
            response.status = 400
render([error: 'DELETE_FAILED', message: e.message] as JSON)
        }
    }

    private Map toDto(SchoolClass sc) {
        def studentCount = Student.countBySchoolClass(sc)
        [
                id: sc.id,
                name: sc.name,
                section: sc.section,
                academicYear: sc.academicYear,
                classTeacher: sc.classTeacher ? [id: sc.classTeacher.id, teacherId: sc.classTeacher.teacherId, fullName: sc.classTeacher.user.fullName] : null,
                capacity: sc.capacity,
                studentCount: studentCount,
                capacityPercentage: (studentCount / sc.capacity * 100).round(2),
                status: sc.status,
                dateCreated: sc.dateCreated,
                lastUpdated: sc.lastUpdated
        ]
    }

    private Map toDetailedDto(SchoolClass sc, Integer studentCount, List timetable) {
        [
                id: sc.id,
                name: sc.name,
                section: sc.section,
                academicYear: sc.academicYear,
                classTeacher: sc.classTeacher ? [id: sc.classTeacher.id, teacherId: sc.classTeacher.teacherId, fullName: sc.classTeacher.user.fullName] : null,
                capacity: sc.capacity,
                studentCount: studentCount,
                capacityPercentage: (studentCount / sc.capacity * 100).round(2),
                status: sc.status,
                subjects: sc.subjects ? sc.subjects.collect { [id: it.id, code: it.code, name: it.name] } : [],
                timetable: timetable ? timetable.collect { [id: it.id, dayOfWeek: it.dayOfWeek, startTime: it.startTime, endTime: it.endTime, subject: [id: it.subject.id, name: it.subject.name], teacher: [id: it.teacher.id, fullName: it.teacher.user.fullName]] } : [],
                dateCreated: sc.dateCreated,
                lastUpdated: sc.lastUpdated
        ]
    }
}
