package com.educore.domain

class Teacher {
    String teacherId       // e.g. TCH-2024-001
    User user
    String qualification
    String specialization
    String designation
    Date joiningDate
    BigDecimal salary
    String status = 'ACTIVE'
    Date dateCreated
    Date lastUpdated

    static hasMany = [subjects: Subject]

    static constraints = {
        teacherId blank: false, unique: true, maxSize: 20
        qualification nullable: true, maxSize: 200
        specialization nullable: true, maxSize: 200
        designation nullable: true, maxSize: 100
        joiningDate nullable: true
        salary nullable: true
        status inList: ['ACTIVE', 'INACTIVE', 'ON_LEAVE']
    }

    static mapping = {
        table 'teachers'
    }

    String toString() { "$teacherId - ${user?.fullName}" }
}