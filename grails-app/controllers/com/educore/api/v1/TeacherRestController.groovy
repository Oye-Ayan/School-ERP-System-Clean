package com.educore.api.v1

import com.educore.TeacherService
import com.educore.domain.*
import grails.converters.JSON
import grails.validation.ValidationException

import grails.gorm.transactions.Transactional
@Transactional
class TeacherRestController {

    TeacherService teacherService

    static responseFormats = ['json']
    static allowedMethods = [index: 'GET', show: 'GET', save: 'POST', update: ['PUT','PATCH'], delete: 'DELETE']

    def index(Integer page, Integer size, String q) {
        int max = Math.min(size ?: 20, 100)
        int pageIndex = (page ?: 1) - 1
        int offset = pageIndex * max

        def teachers
        def total
        if (q) {
            def query = Teacher.where {
                user.firstName =~ "%${q}%" ||
                        user.lastName  =~ "%${q}%" ||
                        teacherId      =~ "%${q}%"
            }
            teachers = query.list(max: max, offset: offset, sort: 'dateCreated', order: 'desc')
            total = query.count()
        } else {
            teachers = Teacher.list(max: max, offset: offset, sort: 'dateCreated', order: 'desc')
            total = Teacher.count()
        }

        render([items: teachers.collect { toDto(it) }, page: page ?: 1, size: max, total: total] as JSON)
    }

    def show(Long id) {
        def teacher = teacherService.get(id)
        if (!teacher) {
            response.status = 404
render([error: 'NOT_FOUND', message: 'Teacher not found'] as JSON)
            return
        }
        render toDto(teacher) as JSON
    }

    def save() {
        def payload = request.JSON

        try {
            def teacher = teacherService.saveNewTeacher(payload)
            response.status = 201
        render(toDto(teacher) as JSON)
        } catch (ValidationException e) {
            response.status = 422
render([error: 'VALIDATION_ERROR', message: e.message] as JSON)
        }
    }

    def update(Long id) {
        def teacher = teacherService.get(id)
        if (!teacher) { response.status = 404
        render([error: 'NOT_FOUND'] as JSON); return }

        def payload = request.JSON

        if (payload.user) {
            teacher.user.firstName = payload.user.firstName ?: teacher.user.firstName
            teacher.user.lastName  = payload.user.lastName ?: teacher.user.lastName
            teacher.user.email     = payload.user.email ?: teacher.user.email
            teacher.user.phone     = payload.user.phone ?: teacher.user.phone
            teacher.user.save(flush: true)
        }

        teacher.qualification = payload.qualification ?: teacher.qualification
        teacher.specialization = payload.specialization ?: teacher.specialization
        teacher.designation = payload.designation ?: teacher.designation
        teacher.salary = payload.salary ? new BigDecimal(payload.salary.toString()) : teacher.salary
        teacher.status = payload.status ?: teacher.status

        try {
            teacherService.save(teacher)
            render toDto(teacher) as JSON
        } catch (ValidationException e) {
            response.status = 422
render([error: 'VALIDATION_ERROR', message: e.message] as JSON)
        }
    }

    def delete(Long id) {
        try {
            teacherService.delete(id)
            response.status = 204
        render text: ''
        } catch (e) {
            response.status = 400
render([error: 'DELETE_FAILED', message: e.message] as JSON)
        }
    }

    private Map toDto(Teacher t) {
        [
                id: t.id,
                teacherId: t.teacherId,
                user: t.user ? [id: t.user.id, username: t.user.username, firstName: t.user.firstName, lastName: t.user.lastName, email: t.user.email, phone: t.user.phone] : null,
                qualification: t.qualification,
                specialization: t.specialization,
                designation: t.designation,
                joiningDate: t.joiningDate,
                salary: t.salary,
                status: t.status
        ]
    }
}
