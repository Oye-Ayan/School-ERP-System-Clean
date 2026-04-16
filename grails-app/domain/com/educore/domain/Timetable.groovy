package com.educore.domain

class Timetable {
    SchoolClass schoolClass
    Subject subject
    Teacher teacher
    String dayOfWeek       // MONDAY, TUESDAY ... FRIDAY
    String startTime       // "08:00"
    String endTime         // "09:00"
    String room
    String academicYear
    Boolean isActive = true
    Date dateCreated
    Date lastUpdated

    static constraints = {
        dayOfWeek inList: ['MONDAY', 'TUESDAY', 'WEDNESDAY', 'THURSDAY', 'FRIDAY', 'SATURDAY']
        startTime blank: false, maxSize: 10
        endTime blank: false, maxSize: 10
        room nullable: true, maxSize: 50
        academicYear blank: false, maxSize: 20
    }

    static mapping = {
        table 'timetables'
    }
}