package com.educore

import com.educore.domain.*
import grails.gorm.transactions.Transactional

@Transactional
class AnnouncementService {

    def list(Map params)  { Announcement.list(params) }
    def count()           { Announcement.count() }
    def get(Long id)      { Announcement.get(id) }
    def active()          { Announcement.findAllByIsActive(true, [sort: 'dateCreated', order: 'desc', max: 10]) }

    def save(Announcement announcement) {
        announcement.save(flush: true, failOnError: true)
    }

    def delete(Long id) {
        Announcement.get(id)?.delete(flush: true)
    }
}
