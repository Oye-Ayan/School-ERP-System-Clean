package com.educore.domain

class FeeStructure {
    SchoolClass schoolClass
    String feeType         // TUITION, TRANSPORT, LIBRARY, LAB, SPORTS
    String academicYear
    BigDecimal amount
    String frequency       // MONTHLY, QUARTERLY, ANNUAL, ONE_TIME
    String description
    Boolean isActive = true
    Date dateCreated
    Date lastUpdated

    static constraints = {
        feeType inList: ['TUITION', 'TRANSPORT', 'LIBRARY', 'LAB', 'SPORTS', 'OTHER']
        academicYear blank: false, maxSize: 20
        amount min: 0.0
        frequency inList: ['MONTHLY', 'QUARTERLY', 'ANNUAL', 'ONE_TIME']
        description nullable: true, maxSize: 500
    }

    static mapping = {
        table 'fee_structures'
    }
}