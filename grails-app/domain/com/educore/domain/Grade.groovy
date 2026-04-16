package com.educore.domain

class Grade {
    Student student
    Subject subject
    SchoolClass schoolClass
    Teacher gradedBy
    String academicYear
    String semester
    BigDecimal marksObtained
    BigDecimal totalMarks
    String grade           // A+, A, B+, B, C, D, F
    String examType        // MIDTERM, FINAL, QUIZ, ASSIGNMENT
    String remarks
    Date examDate
    Date dateCreated
    Date lastUpdated

    static constraints = {
        marksObtained min: 0.0
        totalMarks min: 1.0
        grade nullable: true, maxSize: 5
        examType inList: ['MIDTERM', 'FINAL', 'QUIZ', 'ASSIGNMENT', 'PROJECT']
        semester inList: ['FIRST', 'SECOND', 'ANNUAL']
        remarks nullable: true, maxSize: 500
        examDate nullable: true
    }

    static mapping = {
        table 'grades'
    }

    BigDecimal getPercentage() {
        totalMarks > 0 ? (marksObtained / totalMarks) * 100 : 0
    }
}