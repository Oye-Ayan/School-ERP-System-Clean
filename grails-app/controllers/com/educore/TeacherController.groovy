package com.educore

import com.educore.domain.*
import grails.validation.ValidationException

class TeacherController {

    TeacherService teacherService
    static defaultAction = 'index'

    def index() {
        def query = params.q?.trim()
        def teachers = query
                ? Teacher.where {
            user.firstName =~ "%${query}%" ||
                    user.lastName  =~ "%${query}%" ||
                    teacherId      =~ "%${query}%"
        }.list(sort: 'dateCreated', order: 'desc')
                : Teacher.list(sort: 'dateCreated', order: 'desc',
                max: params.max ?: 20, offset: params.offset ?: 0)
        [
                teachers:     teachers,
                totalCount:   Teacher.count(),
                activeCount:  Teacher.countByStatus('ACTIVE'),
                query:        query
        ]
    }

    def show(Long id) {
        def teacher = teacherService.get(id)
        if (!teacher) { redirect action: 'index'; return }
        [
                teacher:   teacher,
                subjects:  teacher.subjects ?: [],
                classes:   SchoolClass.findAllByClassTeacher(teacher)
        ]
    }

    def create() {
        [ teacher: new Teacher(), subjects: Subject.list() ]
    }

    def save() {
        try {
            def teacher = teacherService.saveNewTeacher(params)
            flash.success = "Teacher ${teacher.user.fullName} (${teacher.teacherId}) added successfully!"
            redirect action: 'index'

        } catch (ValidationException e) {

            def teacher = new Teacher()
            teacher.errors = e.errors

            flash.error = "Please fix the errors below."
            render view: 'create', model: [teacher: teacher, subjects: Subject.list()]
        }
    }

    def edit(Long id) {
        def teacher = teacherService.get(id)
        if (!teacher) { redirect action: 'index'; return }
        [ teacher: teacher, subjects: Subject.list() ]
    }

    def update(Long id) {
        def teacher = teacherService.get(id)
        if (!teacher) { redirect action: 'index'; return }

        teacher.user.firstName = params.firstName
        teacher.user.lastName  = params.lastName
        teacher.user.email     = params.email
        teacher.user.phone     = params.phone
        teacher.user.save()

        teacher.qualification  = params.qualification ?: null
        teacher.specialization = params.specialization ?: null
        teacher.designation    = params.designation ?: null
        teacher.salary         = params.salary ? new BigDecimal(params.salary) : null
        teacher.status         = params.status

        try {
            teacherService.save(teacher)
            flash.success = "Teacher updated successfully!"
            redirect action: 'show', id: id
        } catch (ValidationException e) {
            flash.error = "Please correct the errors below."
            render view: 'edit', model: [teacher: teacher, errors : e.errors]
        }
    }

    def delete(Long id) {
        try {
            teacherService.delete(id)
            flash.success = "Teacher removed successfully."
        } catch (e) {
            flash.error = "Cannot delete: ${e.message}"
        }
        redirect action: 'index'
    }
}