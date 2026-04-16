package com.educore.api.v1

import com.educore.SubjectService
import com.educore.domain.*
import grails.converters.JSON
import grails.validation.ValidationException

import grails.gorm.transactions.Transactional
@Transactional
class SubjectRestController {

    SubjectService subjectService

    static responseFormats = ['json']
    static allowedMethods = [index: 'GET', show: 'GET', save: 'POST', update: ['PUT','PATCH'], delete: 'DELETE']

    def index(Integer page, Integer size, String q, String type) {
        int max = Math.min(size ?: 20, 100)
        int pageIndex = (page ?: 1) - 1
        int offset = pageIndex * max

        def subjects
        def total

        if (q) {
            def query = Subject.where {
                code =~ "%${q}%" ||
                        name =~ "%${q}%"
            }
            if (type) {
                query = query.where { type == type }
            }
            subjects = query.list(max: max, offset: offset, sort: 'name')
            total = query.count()
        } else {
            if (type) {
                subjects = Subject.findAllByType(type, [max: max, offset: offset, sort: 'name'])
                total = Subject.countByType(type)
            } else {
                subjects = Subject.list(max: max, offset: offset, sort: 'name')
                total = Subject.count()
            }
        }

        render([items: subjects.collect { toDto(it) }, page: page ?: 1, size: max, total: total] as JSON)
    }

    def show(Long id) {
        def subject = subjectService.get(id)
        if (!subject) {
            response.status = 404
render([error: 'NOT_FOUND', message: 'Subject not found'] as JSON)
            return
        }
        render toDto(subject) as JSON
    }

    def save() {
        def payload = request.JSON

        def subject = new Subject(
                code: payload.code,
                name: payload.name,
                description: payload.description ?: null,
                creditHours: payload.creditHours ? payload.creditHours as Integer : 3,
                type: payload.type ?: 'CORE'
        )

        if (!subject.save()) {
            response.status = 422
render([error: 'VALIDATION_ERROR', details: subject.errors.allErrors*.defaultMessage] as JSON)
            return
        }

        response.status = 201
        render(toDto(subject) as JSON)
    }

    def update(Long id) {
        def subject = subjectService.get(id)
        if (!subject) { response.status = 404
        render([error: 'NOT_FOUND'] as JSON); return }

        def payload = request.JSON

        subject.code = payload.code ?: subject.code
        subject.name = payload.name ?: subject.name
        subject.description = payload.description ?: subject.description
        subject.creditHours = payload.creditHours ? (payload.creditHours as Integer) : subject.creditHours
        subject.type = payload.type ?: subject.type

        if (!subject.save()) {
            response.status = 422
render([error: 'VALIDATION_ERROR', details: subject.errors.allErrors*.defaultMessage] as JSON)
            return
        }

        render toDto(subject) as JSON
    }

    def delete(Long id) {
        try {
            subjectService.delete(id)
            response.status = 204
        render text: ''
        } catch (e) {
            response.status = 400
render([error: 'DELETE_FAILED', message: e.message] as JSON)
        }
    }

    private Map toDto(Subject s) {
        [
                id: s.id,
                code: s.code,
                name: s.name,
                description: s.description,
                creditHours: s.creditHours,
                type: s.type,
                dateCreated: s.dateCreated,
                lastUpdated: s.lastUpdated
        ]
    }
}
