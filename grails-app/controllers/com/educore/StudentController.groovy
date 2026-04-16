package com.educore

import com.educore.domain.*
import grails.validation.ValidationException

class StudentController {

    StudentService studentService

    static defaultAction = 'list'

    def list() {
        def query = params.q?.trim()
        def students = query
                ? Student.where {
            user.firstName =~ "%${query}%" ||
                    user.lastName  =~ "%${query}%" ||
                    studentId      =~ "%${query}%"
        }.list(sort: 'dateCreated', order: 'desc')
                : Student.list(sort: 'dateCreated', order: 'desc',
                max: params.max ?: 20, offset: params.offset ?: 0)

        [
                students:     students,
                totalCount:   Student.count(),
                activeCount:  Student.countByStatus('ACTIVE'),
                query:        query,
                classes:      SchoolClass.list(),
        ]
    }

    def show(Long id) {
        def student = studentService.get(id)
        if (!student) { redirect action: 'list'; return }
        [
                student:     student,
                grades:      com.educore.domain.Grade.findAllByStudent(student, [sort: 'examDate', order: 'desc', max: 10]),
                attendance:  com.educore.domain.Attendance.findAllByStudent(student, [sort: 'attendanceDate', order: 'desc', max: 10]),
        ]
    }

    def create() {
        [
                student:  new Student(),
                classes:  SchoolClass.list(),
                guardians: Guardian.list(),
        ]
    }

    def save() {
        // Create or find Guardian
        def guardian = null
        if (params.guardian_firstName) {
            guardian = new Guardian(
                    firstName:    params.guardian_firstName,
                    lastName:     params.guardian_lastName ?: '',
                    phone:        params.guardian_phone ?: '',
                    email:        params.guardian_email ?: null,
                    relationship: params.guardian_relationship ?: 'FATHER',
                    occupation:   params.guardian_occupation ?: null,
                    address:      params.guardian_address ?: null
            ).save(failOnError: true)
        }

        // Create User account
        def user = new User(
                username:  params.username,
                password:  params.password ?: 'student123',
                email:     params.email,
                firstName: params.firstName,
                lastName:  params.lastName,
                phone:     params.phone ?: null,
                enabled:   true
        )
        if (!user.save()) {
            flash.error = user.errors.allErrors.collect { it.defaultMessage }.join(', ')
            redirect action: 'create'; return
        }

        // Assign student role
        def studentRole = com.educore.domain.Role.findByName('STUDENT')
        if (studentRole) new UserRole(user: user, role: studentRole).save()

        // Create Student
        def student = new Student(
                studentId:   studentService.generateStudentId(),
                user:        user,
                guardian:    guardian,
                schoolClass: SchoolClass.get(params.schoolClassId?.toLong()),
                gender:      params.gender,
                dateOfBirth: params.dateOfBirth ? new java.text.SimpleDateFormat('yyyy-MM-dd').parse(params.dateOfBirth) : null,
                bloodGroup:  params.bloodGroup ?: null,
                address:     params.address ?: null,
                admissionDate: params.admissionDate ?: new Date().format('yyyy-MM-dd'),
                status:      params.status ?: 'ACTIVE'
        )

        try {
            studentService.save(student)
            flash.success = "Student ${user.fullName} (${student.studentId}) added successfully!"
            redirect action: 'list'
        } catch (ValidationException e) {
            flash.error = "Could not save student: ${e.message}"
            redirect action: 'create'
        }
    }

    def edit(Long id) {
        def student = studentService.get(id)
        if (!student) { redirect action: 'list'; return }
        [
                student:   student,
                classes:   SchoolClass.list(),
                guardians: Guardian.list(),
        ]
    }

    def update(Long id) {
        def student = studentService.get(id)
        if (!student) { redirect action: 'index'; return }

        // Update user
        student.user.firstName = params.firstName
        student.user.lastName  = params.lastName
        student.user.email     = params.email
        student.user.phone     = params.phone
        student.user.save()

        // Update student fields
        student.schoolClass = SchoolClass.get(params.schoolClassId?.toLong())
        student.gender      = params.gender
        student.bloodGroup  = params.bloodGroup ?: null
        student.address     = params.address ?: null
        student.status      = params.status

        // Update or create guardian
        if (params.guardian_firstName) {
            if (params.guardianId) {
                def guardian = com.educore.domain.Guardian.get(params.guardianId.toLong())
                if (guardian) {
                    guardian.firstName    = params.guardian_firstName
                    guardian.lastName     = params.guardian_lastName ?: ''
                    guardian.phone        = params.guardian_phone ?: ''
                    guardian.email        = params.guardian_email ?: null
                    guardian.relationship = params.guardian_relationship ?: 'FATHER'
                    guardian.occupation   = params.guardian_occupation ?: null
                    guardian.save()
                }
            } else {
                def guardian = new com.educore.domain.Guardian(
                        firstName:    params.guardian_firstName,
                        lastName:     params.guardian_lastName ?: '',
                        phone:        params.guardian_phone ?: '',
                        email:        params.guardian_email ?: null,
                        relationship: params.guardian_relationship ?: 'FATHER',
                        occupation:   params.guardian_occupation ?: null
                ).save(failOnError: true)
                student.guardian = guardian
            }
        }

        try {
            studentService.save(student)
            flash.success = "Student updated successfully!"
            redirect action: 'show', id: id
        } catch (e) {
            flash.error = "Update failed: ${e.message}"
            redirect action: 'edit', id: id
        }
    }

    def delete(Long id) {
        try {
            studentService.delete(id)
            flash.success = "Student removed successfully."
        } catch (e) {
            flash.error = "Cannot delete: ${e.message}"
        }
        redirect action: 'list'
    }
}