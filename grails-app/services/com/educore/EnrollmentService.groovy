package com.educore

import com.educore.domain.*
import grails.gorm.transactions.Transactional
import grails.validation.ValidationException

@Transactional
class EnrollmentService {

    def list(Map params) {
        Enrollment.list(params)
    }

    def count() {
        Enrollment.count()
    }

    def get(Long id) {
        Enrollment.get(id)
    }

    def save(Enrollment enrollment) {
        if (!enrollment.save(flush: true)) {
            throw new ValidationException("Could not save enrollment", enrollment.errors)
        }
        enrollment
    }

    def update(Enrollment enrollment, Map params) {
        enrollment.properties = params
        save(enrollment)
    }

    def delete(Long id) {
        def enrollment = get(id)
        if (!enrollment) throw new RuntimeException("Enrollment not found")
        enrollment.delete(flush: true)
    }

    def getByStudent(Long studentId) {
        Student student = Student.get(studentId)
        if (!student) throw new RuntimeException("Student not found")
        Enrollment.findAllByStudent(student, [sort: 'dateCreated', order: 'desc'])
    }

    def getByClass(Long classId) {
        SchoolClass schoolClass = SchoolClass.get(classId)
        if (!schoolClass) throw new RuntimeException("Class not found")
        Enrollment.findAllBySchoolClass(schoolClass, [sort: 'dateCreated', order: 'desc'])
    }

    def getBySubject(Long subjectId) {
        Subject subject = Subject.get(subjectId)
        if (!subject) throw new RuntimeException("Subject not found")
        Enrollment.findAllBySubject(subject, [sort: 'dateCreated', order: 'desc'])
    }

    def getByStudentAndAcademicYear(Long studentId, String academicYear) {
        Student student = Student.get(studentId)
        if (!student) throw new RuntimeException("Student not found")
        Enrollment.findAllByStudentAndAcademicYear(student, academicYear, [sort: 'semester'])
    }

    def enrollStudent(Long studentId, Long subjectId, Long classId, String academicYear, String semester) {
        def student = Student.get(studentId)
        def subject = Subject.get(subjectId)
        def schoolClass = SchoolClass.get(classId)

        if (!student || !subject || !schoolClass) {
            throw new RuntimeException("Invalid student, subject, or class")
        }

        def enrollment = new Enrollment(
                student: student,
                subject: subject,
                schoolClass: schoolClass,
                academicYear: academicYear,
                semester: semester,
                status: 'ENROLLED',
                enrollmentDate: new Date()
        )
        save(enrollment)
    }

    def dropCourse(Long enrollmentId) {
        def enrollment = get(enrollmentId)
        if (!enrollment) throw new RuntimeException("Enrollment not found")
        enrollment.status = 'DROPPED'
        save(enrollment)
    }

    def search(String query) {
        Enrollment.where {
            student.user.firstName =~ "%${query}%" ||
                    student.user.lastName  =~ "%${query}%" ||
                    subject.name =~ "%${query}%"
        }.list()
    }
}
