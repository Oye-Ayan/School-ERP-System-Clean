package com.educore.api.v1

import com.educore.AnnouncementService
import com.educore.domain.*
import grails.converters.JSON
import grails.validation.ValidationException

import grails.gorm.transactions.Transactional
@Transactional
class AnnouncementRestController {

    AnnouncementService announcementService

    static responseFormats = ['json']
    static allowedMethods = [index: 'GET', show: 'GET', save: 'POST', update: ['PUT','PATCH'], delete: 'DELETE']

    def index(Integer page, Integer size, String q) {
        int max = Math.min(size ?: 20, 100)
        int pageIndex = (page ?: 1) - 1
        int offset = pageIndex * max

        def announcements
        def total
        if (q) {
            def query = Announcement.where {
                title =~ "%${q}%" ||
                        content =~ "%${q}%"
            }
            announcements = query.list(max: max, offset: offset, sort: 'dateCreated', order: 'desc')
            total = query.count()
        } else {
            announcements = Announcement.list(max: max, offset: offset, sort: 'dateCreated', order: 'desc')
            total = Announcement.count()
        }

        render([items: announcements.collect { toDto(it) }, page: page ?: 1, size: max, total: total] as JSON)
    }

    def show(Long id) {
        def announcement = announcementService.get(id)
        if (!announcement) {
            response.status = 404
render([error: 'NOT_FOUND', message: 'Announcement not found'] as JSON)
            return
        }
        render toDto(announcement) as JSON
    }

    def save() {
        def payload = request.JSON

        def announcement = new Announcement(
                title: payload.title,
                content: payload.content,
                isActive: payload.isActive ?: true
        )

        try {
            announcementService.save(announcement)
            response.status = 201
        render(toDto(announcement) as JSON)
        } catch (ValidationException e) {
            response.status = 422
render([error: 'VALIDATION_ERROR', message: e.message] as JSON)
        }
    }

    def update(Long id) {
        def announcement = announcementService.get(id)
        if (!announcement) { response.status = 404
        render([error: 'NOT_FOUND'] as JSON); return }

        def payload = request.JSON

        announcement.title = payload.title ?: announcement.title
        announcement.content = payload.content ?: announcement.content
        announcement.isActive = payload.isActive != null ? payload.isActive : announcement.isActive

        try {
            announcementService.save(announcement)
            render toDto(announcement) as JSON
        } catch (ValidationException e) {
            response.status = 422
render([error: 'VALIDATION_ERROR', message: e.message] as JSON)
        }
    }

    def delete(Long id) {
        try {
            announcementService.delete(id)
            response.status = 204
        render text: ''
        } catch (e) {
            response.status = 400
render([error: 'DELETE_FAILED', message: e.message] as JSON)
        }
    }

    private Map toDto(Announcement a) {
        [
                id: a.id,
                title: a.title,
                content: a.content,
                isActive: a.isActive,
                dateCreated: a.dateCreated,
                lastUpdated: a.lastUpdated
        ]
    }
}
