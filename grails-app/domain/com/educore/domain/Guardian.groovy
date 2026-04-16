package com.educore.domain

class Guardian {
    String firstName
    String lastName
    String email
    String phone
    String relationship    // FATHER, MOTHER, UNCLE, AUNT, OTHER
    String occupation
    String address
    Date dateCreated
    Date lastUpdated

    static constraints = {
        firstName blank: false, maxSize: 100
        lastName blank: false, maxSize: 100
        email nullable: true, email: true
        phone blank: false, maxSize: 20
        relationship inList: ['FATHER', 'MOTHER', 'GUARDIAN', 'OTHER']
        occupation nullable: true, maxSize: 100
        address nullable: true, maxSize: 500
    }

    static mapping = {
        table 'guardians'
    }

    String getFullName() { "$firstName $lastName" }
    String toString() { fullName }
}