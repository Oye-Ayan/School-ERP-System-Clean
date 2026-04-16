package com.educore.api.v1

import com.educore.TimetableService
import com.educore.domain.*
import grails.converters.JSON
import grails.validation.ValidationException

import grails.gorm.transactions.Transactional
@Transactional
class TimetableRestController {

    TimetableService timetableService

    static responseFormats = ['json']
    static allowedMethods = [index: 'GET', show: 'GET', save: 'POST', update: ['PUT','PATCH'], delete: 'DELETE']

    def index(Integer page, Integer size, Long classId, Long teacherId, Long subjectId, String dayOfWeek) {
        int max = Math.min(size ?: 20, 100)
        int pageIndex = (page ?: 1) - 1
        int offset = pageIndex * max

        def query = Timetable.where {}

        if (classId) {
            def schoolClass = SchoolClass.get(classId)
            if (schoolClass) query = query.where { schoolClass == schoolClass }
        }

        if (teacherId) {
            def teacher = Teacher.get(teacherId)
            if (teacher) query = query.where { teacher == teacher }
        }

        if (subjectId) {
            def subject = Subject.get(subjectId)
            if (subject) query = query.where { subject == subject }
        }

        if (dayOfWeek) {
            query = query.where { dayOfWeek == dayOfWeek }
        }

        def timetables = query.list(max: max, offset: offset, sort: ['dayOfWeek', 'startTime'])
        def total = query.count()

        render([items: timetables.collect { toDto(it) }, page: page ?: 1, size: max, total: total] as JSON)
    }

    def show(Long id) {
        def timetable = timetableService.get(id)
        if (!timetable) {
            response.status = 404
render([error: 'NOT_FOUND', message: 'Timetable entry not found'] as JSON)
            return
        }
        render toDto(timetable) as JSON
    }

    def save() {
        def payload = request.JSON

        def schoolClass = SchoolClass.get(payload.classId as Long)
        if (!schoolClass) { response.status = 400
        render([error: 'INVALID_CLASS'] as JSON); return }

        def subject = Subject.get(payload.subjectId as Long)
        if (!subject) { response.status = 400
        render([error: 'INVALID_SUBJECT'] as JSON); return }

        def teacher = Teacher.get(payload.teacherId as Long)
        if (!teacher) { response.status = 400
        render([error: 'INVALID_TEACHER'] as JSON); return }

        def timetable = new Timetable(
                schoolClass: schoolClass,
                subject: subject,
                teacher: teacher,
                dayOfWeek: payload.dayOfWeek,
                startTime: payload.startTime,
                endTime: payload.endTime,
                room: payload.room ?: null,
                academicYear: payload.academicYear ?: '2024-2025',
                isActive: payload.isActive != null ? payload.isActive : true
        )

        if (!timetable.save()) {
            response.status = 422
render([error: 'VALIDATION_ERROR', details: timetable.errors.allErrors*.defaultMessage] as JSON)
            return
        }

        response.status = 201
        render(toDto(timetable) as JSON)
    }

    def update(Long id) {
        def timetable = timetableService.get(id)
        if (!timetable) { response.status = 404
        render([error: 'NOT_FOUND'] as JSON); return }

        def payload = request.JSON

        if (payload.schoolClass?.id) timetable.schoolClass = SchoolClass.get(payload.schoolClass.id as Long)
        if (payload.subject?.id) timetable.subject = Subject.get(payload.subject.id as Long)
        if (payload.teacher?.id) timetable.teacher = Teacher.get(payload.teacher.id as Long)

        timetable.dayOfWeek = payload.dayOfWeek ?: timetable.dayOfWeek
        timetable.startTime = payload.startTime ?: timetable.startTime
        timetable.endTime = payload.endTime ?: timetable.endTime
        timetable.room = payload.room ?: timetable.room
        timetable.academicYear = payload.academicYear ?: timetable.academicYear
        timetable.isActive = payload.isActive != null ? payload.isActive : timetable.isActive

        if (!timetable.save()) {
            response.status = 422
render([error: 'VALIDATION_ERROR', details: timetable.errors.allErrors*.defaultMessage] as JSON)
            return
        }

        render toDto(timetable) as JSON
    }

    def delete(Long id) {
        try {
            timetableService.delete(id)
            response.status = 204
        render text: ''
        } catch (e) {
            response.status = 400
render([error: 'DELETE_FAILED', message: e.message] as JSON)
        }
    }

    private Map toDto(Timetable t) {
        [
                id: t.id,
                schoolClass: t.schoolClass ? [id: t.schoolClass.id, name: t.schoolClass.name] : null,
                subject: t.subject ? [id: t.subject.id, code: t.subject.code, name: t.subject.name] : null,
                teacher: t.teacher ? [id: t.teacher.id, teacherId: t.teacher.teacherId, fullName: t.teacher.user.fullName] : null,
                dayOfWeek: t.dayOfWeek,
                startTime: t.startTime,
                endTime: t.endTime,
                room: t.room,
                academicYear: t.academicYear,
                isActive: t.isActive,
                dateCreated: t.dateCreated,
                lastUpdated: t.lastUpdated
        ]
    }
}
