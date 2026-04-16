package com.educore

import com.educore.domain.*
import grails.gorm.transactions.Transactional
import grails.validation.ValidationException

@Transactional
class SubjectService {

    def list(Map params) {
        Subject.list(params)
    }

    def count() {
        Subject.count()
    }

    def get(Long id) {
        Subject.get(id)
    }

    def save(Subject subject) {
        if (!subject.save(flush: true)) {
            throw new ValidationException("Could not save subject", subject.errors)
        }
        subject
    }

    def update(Subject subject, Map params) {
        subject.properties = params
        save(subject)
    }

    def delete(Long id) {
        def subject = get(id)
        if (!subject) throw new RuntimeException("Subject not found")
        subject.delete(flush: true)
    }

    def getByCode(String code) {
        Subject.findByCode(code)
    }

    def getByType(String type) {
        Subject.findAllByType(type, [sort: 'name'])
    }

    def getByClass(Long classId) {
        SchoolClass schoolClass = SchoolClass.get(classId)
        if (!schoolClass) throw new RuntimeException("Class not found")
        schoolClass.subjects.sort { it.name }
    }

    def getCoreSubjects() {
        Subject.findAllByType('CORE', [sort: 'name'])
    }

    def getElectiveSubjects() {
        Subject.findAllByType('ELECTIVE', [sort: 'name'])
    }

    def getLabSubjects() {
        Subject.findAllByType('LAB', [sort: 'name'])
    }

    def search(String query) {
        Subject.where {
            code =~ "%${query}%" ||
                    name =~ "%${query}%" ||
                    description =~ "%${query}%"
        }.list()
    }
}
