package com.educore.domain

class Announcement {
    String title
    String content
    String targetAudience  // ALL, STUDENTS, TEACHERS, PARENTS
    String priority        // LOW, MEDIUM, HIGH, URGENT
    User createdBy
    Date publishDate
    Date expiryDate
    Boolean isActive = true
    Date dateCreated
    Date lastUpdated

    static constraints = {
        title blank: false, maxSize: 200
        content blank: false, maxSize: 5000
        targetAudience inList: ['ALL', 'STUDENTS', 'TEACHERS', 'PARENTS']
        priority inList: ['LOW', 'MEDIUM', 'HIGH', 'URGENT']
        publishDate nullable: true
        expiryDate nullable: true
    }

    static mapping = {
        table 'announcements'
        content type: 'text'
    }
}