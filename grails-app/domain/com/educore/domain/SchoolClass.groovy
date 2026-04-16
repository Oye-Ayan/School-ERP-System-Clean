package com.educore.domain

class SchoolClass {
    String name             // e.g. "Grade 10"
    String section          // e.g. "A", "B"
    String academicYear     // e.g. "2024-2025"
    Teacher classTeacher
    Integer capacity = 40
    String status = 'ACTIVE'
    Date dateCreated
    Date lastUpdated

    static hasMany = [students: Student, subjects: Subject]

    static constraints = {
        name blank: false, maxSize: 100
        section nullable: true, maxSize: 10
        academicYear blank: false, maxSize: 20
        classTeacher nullable: true
        capacity min: 1, max: 200
        status inList: ['ACTIVE', 'INACTIVE']
    }

    static mapping = {
        table 'school_classes'
    }

    String toString() { "$name - $section ($academicYear)" }
}