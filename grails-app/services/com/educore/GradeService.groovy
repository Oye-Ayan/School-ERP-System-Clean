package com.educore

import com.educore.domain.*
import grails.gorm.transactions.Transactional
import grails.validation.ValidationException

@Transactional
class GradeService {

    def list(Map params) {
        Grade.list(params)
    }

    def count() {
        Grade.count()
    }

    def get(Long id) {
        Grade.get(id)
    }

    def save(Grade grade) {
        if (!grade.save(flush: true)) {
            throw new ValidationException("Could not save grade", grade.errors)
        }
        grade
    }

    def update(Grade grade, Map params) {
        grade.properties = params
        save(grade)
    }

    def delete(Long id) {
        def grade = get(id)
        if (!grade) throw new RuntimeException("Grade not found")
        grade.delete(flush: true)
    }

    def getByStudent(Long studentId) {
        Student student = Student.get(studentId)
        if (!student) throw new RuntimeException("Student not found")
        Grade.findAllByStudent(student, [sort: 'examDate', order: 'desc'])
    }

    def getByStudentAndSemester(Long studentId, String semester, String academicYear) {
        Student student = Student.get(studentId)
        if (!student) throw new RuntimeException("Student not found")
        Grade.findAllByStudentAndSemesterAndAcademicYear(student, semester, academicYear, [sort: 'subject.name'])
    }

    def getByClass(Long classId) {
        SchoolClass schoolClass = SchoolClass.get(classId)
        if (!schoolClass) throw new RuntimeException("Class not found")
        Grade.findAllBySchoolClass(schoolClass, [sort: 'dateCreated', order: 'desc'])
    }

    def getBySubject(Long subjectId) {
        Subject subject = Subject.get(subjectId)
        if (!subject) throw new RuntimeException("Subject not found")
        Grade.findAllBySubject(subject, [sort: 'dateCreated', order: 'desc'])
    }

    def calculateGPA(Long studentId, String academicYear) {
        def grades = Grade.findAllByStudentAndAcademicYear(Student.get(studentId), academicYear)
        if (!grades) return 0.0

        def totalMarks = grades.inject(0.0) { sum, grade -> sum + (grade.marksObtained ?: 0) }
        def totalPossible = grades.inject(0.0) { sum, grade -> sum + (grade.totalMarks ?: 0) }

        totalPossible > 0 ? (totalMarks / totalPossible) * 4.0 : 0.0
    }

    def search(String query) {
        Grade.where {
            student.user.firstName =~ "%${query}%" ||
                    student.user.lastName  =~ "%${query}%" ||
                    subject.name =~ "%${query}%"
        }.list()
    }
}
