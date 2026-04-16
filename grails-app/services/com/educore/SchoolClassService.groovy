package com.educore

import com.educore.domain.*
import grails.gorm.transactions.Transactional
import grails.validation.ValidationException

@Transactional
class SchoolClassService {

    def list(Map params) {
        SchoolClass.list(params)
    }

    def count() {
        SchoolClass.count()
    }

    def get(Long id) {
        SchoolClass.get(id)
    }

    def save(SchoolClass schoolClass) {
        if (!schoolClass.save(flush: true)) {
            throw new ValidationException("Could not save school class", schoolClass.errors)
        }
        schoolClass
    }

    def update(SchoolClass schoolClass, Map params) {
        schoolClass.properties = params
        save(schoolClass)
    }

    def delete(Long id) {
        def schoolClass = get(id)
        if (!schoolClass) throw new RuntimeException("School class not found")
        schoolClass.delete(flush: true)
    }

    def getByName(String name) {
        SchoolClass.findByName(name)
    }

    def getByAcademicYear(String academicYear) {
        SchoolClass.findAllByAcademicYear(academicYear, [sort: 'name'])
    }

    def getActive() {
        SchoolClass.findAllByStatus('ACTIVE', [sort: 'name'])
    }

    def getInactive() {
        SchoolClass.findAllByStatus('INACTIVE', [sort: 'name'])
    }

    def getStudentCount(Long classId) {
        def schoolClass = get(classId)
        if (!schoolClass) throw new RuntimeException("Class not found")
        Student.countBySchoolClass(schoolClass)
    }

    def getStudents(Long classId) {
        def schoolClass = get(classId)
        if (!schoolClass) throw new RuntimeException("Class not found")
        Student.findAllBySchoolClass(schoolClass, [sort: 'user.firstName'])
    }

    def getSubjects(Long classId) {
        def schoolClass = get(classId)
        if (!schoolClass) throw new RuntimeException("Class not found")
        schoolClass.subjects.sort { it.name }
    }

    def getTimetable(Long classId) {
        def schoolClass = get(classId)
        if (!schoolClass) throw new RuntimeException("Class not found")
        Timetable.findAllBySchoolClassAndIsActive(schoolClass, true, [sort: ['dayOfWeek', 'startTime']])
    }

    def getClassTeacher(Long classId) {
        def schoolClass = get(classId)
        if (!schoolClass) throw new RuntimeException("Class not found")
        schoolClass.classTeacher
    }

    def getCapacityPercentage(Long classId) {
        def schoolClass = get(classId)
        if (!schoolClass) throw new RuntimeException("Class not found")
        def studentCount = Student.countBySchoolClass(schoolClass)
        (studentCount / schoolClass.capacity) * 100
    }

    def isAtCapacity(Long classId) {
        def schoolClass = get(classId)
        if (!schoolClass) throw new RuntimeException("Class not found")
        Student.countBySchoolClass(schoolClass) >= schoolClass.capacity
    }

    def search(String query) {
        SchoolClass.where {
            name =~ "%${query}%" ||
                    section =~ "%${query}%" ||
                    academicYear =~ "%${query}%"
        }.list()
    }
}
