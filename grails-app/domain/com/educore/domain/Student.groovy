package com.educore.domain

class Student {
    String studentId       // e.g. STU-2024-001
    User user
    Guardian guardian
    SchoolClass schoolClass
    String gender
    Date dateOfBirth
    String bloodGroup
    String address
    String admissionDate
    String status = 'ACTIVE'   // ACTIVE, INACTIVE, GRADUATED, SUSPENDED
    Date dateCreated
    Date lastUpdated

    static constraints = {
        studentId blank: false, unique: true, maxSize: 20
        gender inList: ['MALE', 'FEMALE', 'OTHER']
        bloodGroup nullable: true, maxSize: 5
        address nullable: true, maxSize: 500
        status inList: ['ACTIVE', 'INACTIVE', 'GRADUATED', 'SUSPENDED']
        guardian nullable: true
    }

    static mapping = {
        table 'students'
    }

    String toString() { "$studentId - ${user?.fullName}" }
}