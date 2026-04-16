package com.educore.api.v1

import com.educore.StudentService
import com.educore.domain.*
import grails.converters.JSON
import grails.validation.ValidationException
import grails.gorm.transactions.Transactional

@Transactional
class StudentRestController {

    StudentService studentService

    static responseFormats = ['json']
    static allowedMethods = [index: 'GET', show: 'GET', save: 'POST', update: ['PUT','PATCH'], delete: 'DELETE']

    def index(Integer page, Integer size, String q) {
        int max = Math.min(size ?: 20, 100)
        int pageIndex = (page ?: 1) - 1
        int offset = pageIndex * max

        def students
        def total
        if (q) {
            // simple where query with pagination
            def query = Student.where {
                user.firstName =~ "%${q}%" ||
                        user.lastName  =~ "%${q}%" ||
                        studentId      =~ "%${q}%"
            }
            students = query.list(max: max, offset: offset, sort: 'dateCreated', order: 'desc')
            total = query.count()
        } else {
            students = Student.list(max: max, offset: offset, sort: 'dateCreated', order: 'desc')
            total = Student.count()
        }

        render([items: students.collect { toDto(it) }, page: page ?: 1, size: max, total: total] as JSON)
    }

    def show(Long id) {
        def student = studentService.get(id)
        if (!student) {
            response.status = 404
render([error: 'NOT_FOUND', message: 'Student not found'] as JSON)
            return
        }
        render toDto(student) as JSON
    }

    def save() {
        def payload = request.JSON

        // create or find guardian if provided
        Guardian guardian = null
        if (payload.guardian) {
            def g = payload.guardian
            guardian = new Guardian(
                    firstName: g.firstName,
                    lastName: g.lastName ?: '',
                    phone: g.phone ?: '',
                    email: g.email ?: null,
                    relationship: g.relationship ?: 'FATHER',
                    occupation: g.occupation ?: null,
                    address: g.address ?: null
            )
            if (!guardian.save()) {
                response.status = 422
render([error: 'VALIDATION_ERROR', details: guardian.errors.allErrors*.defaultMessage] as JSON)
                return
            }
        }

        // create user
        def u = payload.user ?: [:]
        def user = new User(
                username: u.username,
                password: u.password ?: 'student123',
                email: u.email,
                firstName: u.firstName,
                lastName: u.lastName,
                phone: u.phone ?: null,
                enabled: true
        )
        if (!user.save()) {
            response.status = 422
render([error: 'VALIDATION_ERROR', details: user.errors.allErrors*.defaultMessage] as JSON)
            return
        }

        // assign student role if exists
        def studentRole = Role.findByName('STUDENT')
        if (studentRole) new UserRole(user: user, role: studentRole).save(flush: true)

        def admissionDate = null
        try { admissionDate = payload.admissionDate ? java.sql.Date.valueOf(payload.admissionDate.toString()) : new Date() } catch (e) {}

        def student = new Student(
                studentId: studentService.generateStudentId(),
                user: user,
                guardian: guardian,
                schoolClass: payload.schoolClassId ? SchoolClass.get(payload.schoolClassId as Long) : null,
                gender: payload.gender,
                dateOfBirth: payload.dateOfBirth ? java.sql.Date.valueOf(payload.dateOfBirth.toString()) : null,
                bloodGroup: payload.bloodGroup ?: null,
                address: payload.address ?: null,
                admissionDate: admissionDate ?: new Date(),
                status: payload.status ?: 'ACTIVE'
        )

        try {
            studentService.save(student)
            response.status = 201
        render(toDto(student) as JSON)
        } catch (ValidationException e) {
            response.status = 422
render([error: 'VALIDATION_ERROR', message: e.message] as JSON)
        }
    }

    def update(Long id) {
        def student = studentService.get(id)
        if (!student) { response.status = 404
        render([error: 'NOT_FOUND'] as JSON); return }

        def payload = request.JSON

        // update user
        if (payload.user) {
            student.user.firstName = payload.user.firstName ?: student.user.firstName
            student.user.lastName  = payload.user.lastName ?: student.user.lastName
            student.user.email     = payload.user.email ?: student.user.email
            student.user.phone     = payload.user.phone ?: student.user.phone
            student.user.save(flush: true)
        }

        // update student fields
        student.schoolClass = payload.schoolClassId ? SchoolClass.get(payload.schoolClassId as Long) : student.schoolClass
        student.gender = payload.gender ?: student.gender
        student.bloodGroup = payload.bloodGroup ?: student.bloodGroup
        student.address = payload.address ?: student.address
        student.status = payload.status ?: student.status

        // guardian update/create
        if (payload.guardian) {
            if (payload.guardian.id) {
                def g = Guardian.get(payload.guardian.id as Long)
                if (g) {
                    g.firstName = payload.guardian.firstName ?: g.firstName
                    g.lastName = payload.guardian.lastName ?: g.lastName
                    g.phone = payload.guardian.phone ?: g.phone
                    g.email = payload.guardian.email ?: g.email
                    g.relationship = payload.guardian.relationship ?: g.relationship
                    g.save(flush: true)
                    student.guardian = g
                }
            } else {
                def g = new Guardian(
                        firstName: payload.guardian.firstName,
                        lastName: payload.guardian.lastName ?: '',
                        phone: payload.guardian.phone ?: '',
                        email: payload.guardian.email ?: null,
                        relationship: payload.guardian.relationship ?: 'FATHER'
                )
                g.save(flush: true)
                student.guardian = g
            }
        }

        try {
            studentService.save(student)
            render toDto(student) as JSON
        } catch (ValidationException e) {
            response.status = 422
render([error: 'VALIDATION_ERROR', message: e.message] as JSON)
        }
    }

    def delete(Long id) {
        try {
            studentService.delete(id)
            response.status = 204
        render text: ''
        } catch (e) {
            response.status = 400
render([error: 'DELETE_FAILED', message: e.message] as JSON)
        }
    }

    private Map toDto(Student s) {
        [
                id: s.id,
                studentId: s.studentId,
                user: s.user ? [id: s.user.id, username: s.user.username, firstName: s.user.firstName, lastName: s.user.lastName, email: s.user.email, phone: s.user.phone, profilePhoto: s.user.profilePhoto] : null,
                guardian: s.guardian ? [id: s.guardian.id, firstName: s.guardian.firstName, lastName: s.guardian.lastName, phone: s.guardian.phone, email: s.guardian.email] : null,
                schoolClass: s.schoolClass ? [id: s.schoolClass.id, name: s.schoolClass.name] : null,
                gender: s.gender,
                dateOfBirth: s.dateOfBirth,
                bloodGroup: s.bloodGroup,
                address: s.address,
                admissionDate: s.admissionDate,
                status: s.status
        ]
    }
}
