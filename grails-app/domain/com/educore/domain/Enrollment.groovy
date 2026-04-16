package com.educore.domain

class Enrollment {
    Student student
    SchoolClass schoolClass
    Subject subject
    String academicYear
    String semester        // FIRST, SECOND, ANNUAL
    String status = 'ENROLLED'
    Date enrollmentDate
    Date dateCreated
    Date lastUpdated

    static constraints = {
        student unique: ['schoolClass', 'subject', 'academicYear']
        semester inList: ['FIRST', 'SECOND', 'ANNUAL']
        status inList: ['ENROLLED', 'DROPPED', 'COMPLETED']
        enrollmentDate nullable: true
    }

    static mapping = {
        table 'enrollments'
    }
}