package com.educore

import com.educore.domain.*
import grails.gorm.transactions.Transactional
import grails.validation.ValidationException

@Transactional
class TimetableService {

    def list(Map params) {
        Timetable.list(params)
    }

    def count() {
        Timetable.count()
    }

    def get(Long id) {
        Timetable.get(id)
    }

    def save(Timetable timetable) {
        if (!timetable.save(flush: true)) {
            throw new ValidationException("Could not save timetable", timetable.errors)
        }
        timetable
    }

    def update(Timetable timetable, Map params) {
        timetable.properties = params
        save(timetable)
    }

    def delete(Long id) {
        def timetable = get(id)
        if (!timetable) throw new RuntimeException("Timetable not found")
        timetable.delete(flush: true)
    }

    def getByClass(Long classId) {
        SchoolClass schoolClass = SchoolClass.get(classId)
        if (!schoolClass) throw new RuntimeException("Class not found")
        Timetable.findAllBySchoolClass(schoolClass, [sort: ['dayOfWeek', 'startTime']])
    }

    def getByClassAndDay(Long classId, String dayOfWeek) {
        SchoolClass schoolClass = SchoolClass.get(classId)
        if (!schoolClass) throw new RuntimeException("Class not found")
        Timetable.findAllBySchoolClassAndDayOfWeek(schoolClass, dayOfWeek, [sort: 'startTime'])
    }

    def getByTeacher(Long teacherId) {
        Teacher teacher = Teacher.get(teacherId)
        if (!teacher) throw new RuntimeException("Teacher not found")
        Timetable.findAllByTeacher(teacher, [sort: ['dayOfWeek', 'startTime']])
    }

    def getBySubject(Long subjectId) {
        Subject subject = Subject.get(subjectId)
        if (!subject) throw new RuntimeException("Subject not found")
        Timetable.findAllBySubject(subject, [sort: ['dayOfWeek', 'startTime']])
    }

    def getByAcademicYear(String academicYear) {
        Timetable.findAllByAcademicYear(academicYear, [sort: ['dayOfWeek', 'startTime']])
    }

    def getActiveForClass(Long classId) {
        SchoolClass schoolClass = SchoolClass.get(classId)
        if (!schoolClass) throw new RuntimeException("Class not found")
        Timetable.findAllBySchoolClassAndIsActive(schoolClass, true, [sort: ['dayOfWeek', 'startTime']])
    }

    def search(String query) {
        Timetable.where {
            schoolClass.name =~ "%${query}%" ||
                    subject.name =~ "%${query}%" ||
                    teacher.user.firstName =~ "%${query}%" ||
                    teacher.user.lastName  =~ "%${query}%"
        }.list()
    }
}
