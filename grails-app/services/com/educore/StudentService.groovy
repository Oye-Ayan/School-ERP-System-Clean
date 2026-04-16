package com.educore

import com.educore.domain.*
import grails.gorm.transactions.Transactional
import grails.validation.ValidationException

@Transactional
class StudentService {

    def list(Map params) {
        Student.list(params)
    }

    def count() {
        Student.count()
    }

    def get(Long id) {
        Student.get(id)
    }

    def save(Student student) {
        if (!student.save(flush: true)) {
            throw new ValidationException("Could not save student", student.errors)
        }
        student
    }

    def update(Student student, Map params) {
        student.properties = params
        save(student)
    }

    def delete(Long id) {
        def student = get(id)
        if (!student) throw new RuntimeException("Student not found")
        student.delete(flush: true)
    }

    def search(String query) {
        Student.where {
            user.firstName =~ "%${query}%" ||
                    user.lastName  =~ "%${query}%" ||
                    studentId      =~ "%${query}%"
        }.list()
    }

    def getByClass(Long classId) {
        Student.findAllBySchoolClass(SchoolClass.get(classId))
    }

    def generateStudentId() {
        def year = java.time.Year.now().value
        def count = Student.count() + 1
        "STU-${year}-${String.format('%03d', count)}"
    }

    // Dashboard stats
    def getDashboardStats() {
        [
                total:     Student.count(),
                active:    Student.countByStatus('ACTIVE'),
                inactive:  Student.countByStatus('INACTIVE'),
                graduated: Student.countByStatus('GRADUATED')
        ]
    }
}