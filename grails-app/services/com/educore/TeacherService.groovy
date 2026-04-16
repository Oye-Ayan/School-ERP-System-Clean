package com.educore

import com.educore.domain.*
import grails.gorm.transactions.Transactional
import grails.validation.ValidationException

@Transactional
class TeacherService {

    def list(Map params) { Teacher.list(params) }
    def count()          { Teacher.count() }
    def get(Long id)     { Teacher.get(id) }

    def saveNewTeacher(Map params) {

        def user = new User(
                username:  params.username?.trim(),
                password:  params.password?.trim() ?: 'teacher123',
                email:     params.email?.trim(),
                firstName: params.firstName?.trim(),
                lastName:  params.lastName?.trim(),
                phone:     params.phone?.trim() ?: null,
                enabled:   true
        )

        if (!user.validate()) {
            throw new ValidationException("User validation failed", user.errors)
        }

        user.save(flush: true)

        def teacherRole = Role.findByName('TEACHER')
        if (teacherRole) {
            new UserRole(user: user, role: teacherRole).save(flush:true)
        }

        def joinDateAsDate = null
        if (params.joiningDate) {
            try {
                joinDateAsDate = java.sql.Date.valueOf(params.joiningDate)
            } catch (e) {}
        }

        def teacher = new Teacher(
                teacherId:      generateTeacherId(),
                user:           user,
                qualification:  params.qualification?.trim() ?: null,
                specialization: params.specialization?.trim() ?: null,
                designation:    params.designation?.trim() ?: null,
                joiningDate:    joinDateAsDate,
                salary:         params.salary ? new BigDecimal(params.salary) : null,
                status:         params.status ?: 'ACTIVE'
        )

        if (!teacher.validate()) {
            user.delete(flush:true)
            throw new ValidationException("Teacher validation failed", teacher.errors)
        }

        teacher.save(flush: true)
        return teacher
    }

    def save(Teacher teacher) {
        if (!teacher.save(flush: true)) {
            throw new ValidationException("Could not save teacher", teacher.errors)
        }
        teacher
    }

    def delete(Long id) {
        Teacher.get(id)?.delete(flush: true)
    }

    def generateTeacherId() {
        def year = java.time.Year.now().value
        def count = Teacher.count() + 1
        "TCH-${year}-${String.format('%03d', count)}"
    }

    def getDashboardStats() {
        [
                total:   Teacher.count(),
                active:  Teacher.countByStatus('ACTIVE'),
                onLeave: Teacher.countByStatus('ON_LEAVE')
        ]
    }
}