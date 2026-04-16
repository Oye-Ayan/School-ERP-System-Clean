package com.educore

import com.educore.domain.*
import java.text.SimpleDateFormat

class BootStrap {

    def init = { servletContext ->
        log.info "=== EduCore ERP Bootstrap Starting ==="
    }
       /* // ── Roles ──────────────────────────────────────
        def adminRole   = Role.findOrSaveWhere(name: 'ADMIN',   description: 'System Administrator')
        def teacherRole = Role.findOrSaveWhere(name: 'TEACHER', description: 'Teaching Staff')
        def studentRole = Role.findOrSaveWhere(name: 'STUDENT', description: 'Enrolled Student')
        def parentRole  = Role.findOrSaveWhere(name: 'PARENT',  description: 'Parent / Guardian')

        // ── Admin User ─────────────────────────────────
        if (!User.findByUsername('admin')) {
            def admin = new User(
                    username: 'admin',
                    password: 'admin123',   // hash in production!
                    email: 'admin@educore.com',
                    firstName: 'System',
                    lastName: 'Administrator',
                    phone: '0300-0000000',
                    enabled: true
            ).save(failOnError: true)
            new UserRole(user: admin, role: adminRole).save(failOnError: true)
        }

        // ── Subjects ───────────────────────────────────
        def math    = Subject.findOrSaveWhere(code: 'MATH-101', name: 'Mathematics',       type: 'CORE',     creditHours: 4)
        def science = Subject.findOrSaveWhere(code: 'SCI-101',  name: 'General Science',   type: 'CORE',     creditHours: 4)
        def english = Subject.findOrSaveWhere(code: 'ENG-101',  name: 'English Language',  type: 'CORE',     creditHours: 3)
        def urdu    = Subject.findOrSaveWhere(code: 'URD-101',  name: 'Urdu',              type: 'CORE',     creditHours: 3)
        def ict     = Subject.findOrSaveWhere(code: 'ICT-101',  name: 'Computer Science',  type: 'ELECTIVE', creditHours: 2)

        // ── Teacher User ───────────────────────────────
        if (!User.findByUsername('teacher1')) {
            def tUser = new User(
                    username: 'teacher1',
                    password: 'teacher123',
                    email: 'teacher1@educore.com',
                    firstName: 'Ahmed',
                    lastName: 'Khan',
                    phone: '0301-1111111',
                    enabled: true
            ).save(failOnError: true)
            new UserRole(user: tUser, role: teacherRole).save(failOnError: true)

            def teacher = new Teacher(
                    teacherId: 'TCH-2024-001',
                    user: tUser,
                    qualification: 'M.Sc Mathematics',
                    specialization: 'Mathematics',
                    designation: 'Senior Teacher',
                    joiningDate: new Date() - 365,
                    salary: 50000,
                    status: 'ACTIVE'
            ).save(failOnError: true)
        }

        // ── School Class ───────────────────────────────
        def grade10A = SchoolClass.findOrSaveWhere(
                name: 'Grade 10',
                section: 'A',
                academicYear: '2024-2025',
                capacity: 35,
                status: 'ACTIVE'
        )

        // ── Guardian ───────────────────────────────────
        def guardian1 = Guardian.findOrSaveWhere(
                firstName: 'Imran',
                lastName: 'Ali',
                phone: '0302-2222222',
                relationship: 'FATHER'
        )

        // ── Student User ───────────────────────────────
        if (!User.findByUsername('student1')) {
            def sUser = new User(
                    username: 'student1',
                    password: 'student123',
                    email: 'student1@educore.com',
                    firstName: 'Sara',
                    lastName: 'Ali',
                    phone: '0303-3333333',
                    enabled: true
            ).save(failOnError: true)
            new UserRole(user: sUser, role: studentRole).save(failOnError: true)

            new Student(
                    studentId: 'STU-2024-001',
                    user: sUser,
                    guardian: guardian1,
                    schoolClass: grade10A,
                    gender: 'FEMALE',
                    dateOfBirth: new java.text.SimpleDateFormat('yyyy-MM-dd').parse('2009-05-15'),
                    bloodGroup: 'O+',
                    address: 'House 5, Street 3, Lahore',
                    admissionDate: '2024-04-01',
                    status: 'ACTIVE'
            ).save(failOnError: true)
        }

        // ── Announcement ───────────────────────────────
        def admin = User.findByUsername('admin')
        if (admin && Announcement.count() == 0) {
            new Announcement(
                    title: 'Welcome to EduCore ERP!',
                    content: 'The school management system is now live. All students and teachers can log in using their assigned credentials.',
                    targetAudience: 'ALL',
                    priority: 'HIGH',
                    createdBy: admin,
                    publishDate: new Date(),
                    isActive: true
            ).save(failOnError: true)
        }

        log.info "=== EduCore ERP Bootstrap Complete ==="
    */

    def destroy = {}
}
