package com.educore.domain

class Attendance {
    Student student
    SchoolClass schoolClass
    Subject subject
    Teacher markedBy
    Date attendanceDate
    String status          // PRESENT, ABSENT, LATE, EXCUSED
    String remarks
    Date dateCreated

    static constraints = {
        student unique: ['attendanceDate', 'subject']
        status inList: ['PRESENT', 'ABSENT', 'LATE', 'EXCUSED']
        remarks nullable: true, maxSize: 300
        subject nullable: true
    }

    static mapping = {
        table 'attendances'
    }
}