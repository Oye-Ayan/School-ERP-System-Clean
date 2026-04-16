package com.educore.api.v1

import com.educore.domain.*
import grails.converters.JSON

import grails.gorm.transactions.Transactional
@Transactional
class AttendanceRestController {

    static responseFormats = ['json']
    static allowedMethods = [index: 'GET', show: 'GET', save: 'POST', update: ['PUT','PATCH'], delete: 'DELETE']

    def index(Integer page, Integer size, Long studentId, Long classId, String date) {
        int max = Math.min(size ?: 20, 100)
        int pageIndex = (page ?: 1) - 1
        int offset = pageIndex * max

        def query = Attendance.where {}

        if (studentId) {
            def student = Student.get(studentId)
            query = query.where { student == student }
        }

        if (classId) {
            def schoolClass = SchoolClass.get(classId)
            query = query.where { schoolClass == schoolClass }
        }

        if (date) {
            try {
                def d = java.sql.Date.valueOf(date)
                query = query.where { attendanceDate == d }
            } catch (e) {}
        }

        def attendances = query.list(max: max, offset: offset, sort: 'attendanceDate', order: 'desc')
        def total = query.count()

        render([items: attendances.collect { toDto(it) }, page: page ?: 1, size: max, total: total] as JSON)
    }

    def show(Long id) {
        def attendance = Attendance.get(id)
        if (!attendance) {
            response.status = 404
render([error: 'NOT_FOUND', message: 'Attendance record not found'] as JSON)
            return
        }
        render toDto(attendance) as JSON
    }

    def save() {
        def payload = request.JSON

        def student = Student.get(payload.studentId as Long)
        if (!student) { response.status = 400
        render([error: 'INVALID_STUDENT'] as JSON); return }

        def schoolClass = SchoolClass.get(payload.classId as Long)
        if (!schoolClass) { response.status = 400
        render([error: 'INVALID_CLASS'] as JSON); return }

        def attendanceDate = null
        try { attendanceDate = java.sql.Date.valueOf(payload.attendanceDate.toString()) } catch (e) {}
        if (!attendanceDate) { response.status = 400
        render([error: 'INVALID_DATE'] as JSON); return }

        def attendance = new Attendance(
                student: student,
                schoolClass: schoolClass,
                attendanceDate: attendanceDate,
                isPresent: payload.isPresent ?: false,
                remarks: payload.remarks ?: null
        )

        if (!attendance.save()) {
            response.status = 422
render([error: 'VALIDATION_ERROR', details: attendance.errors.allErrors*.defaultMessage] as JSON)
            return
        }

        response.status = 201
        render(toDto(attendance) as JSON)
    }

    def update(Long id) {
        def attendance = Attendance.get(id)
        if (!attendance) { response.status = 404
        render([error: 'NOT_FOUND'] as JSON); return }

        def payload = request.JSON

        attendance.isPresent = payload.isPresent != null ? payload.isPresent : attendance.isPresent
        attendance.remarks = payload.remarks ?: attendance.remarks

        if (!attendance.save()) {
            response.status = 422
render([error: 'VALIDATION_ERROR', details: attendance.errors.allErrors*.defaultMessage] as JSON)
            return
        }

        render toDto(attendance) as JSON
    }

    def delete(Long id) {
        def attendance = Attendance.get(id)
        if (!attendance) { response.status = 404
        render([error: 'NOT_FOUND'] as JSON); return }

        attendance.delete(flush: true)
        response.status = 204
        render text: ''
    }

    private Map toDto(Attendance a) {
        [
                id: a.id,
                student: a.student ? [id: a.student.id, studentId: a.student.studentId, user: [firstName: a.student.user?.firstName, lastName: a.student.user?.lastName]] : null,
                schoolClass: a.schoolClass ? [id: a.schoolClass.id, name: a.schoolClass.name] : null,
                attendanceDate: a.attendanceDate,
                isPresent: a.isPresent,
                remarks: a.remarks
        ]
    }
}
