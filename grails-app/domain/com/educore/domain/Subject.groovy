package com.educore.domain

class Subject {
    String code            // e.g. "MATH-101"
    String name
    String description
    Integer creditHours = 3
    String type = 'CORE'   // CORE, ELECTIVE, LAB
    Date dateCreated
    Date lastUpdated

    static constraints = {
        code blank: false, unique: true, maxSize: 20
        name blank: false, maxSize: 150
        description nullable: true, maxSize: 500
        creditHours min: 1, max: 10
        type inList: ['CORE', 'ELECTIVE', 'LAB']
    }

    static mapping = {
        table 'subjects'
    }

    String toString() { "$code - $name" }
}