package com.educore.domain

class User {
    String username
    String password
    String email
    String firstName
    String lastName
    String phone
    String profilePhoto
    Boolean enabled = true
    Boolean accountExpired = false
    Boolean accountLocked = false
    Boolean passwordExpired = false
    Date dateCreated
    Date lastUpdated

    static hasMany = [roles: Role]
    static belongsTo = Role

    static constraints = {
        username blank: false, unique: true, maxSize: 50
        password blank: false, maxSize: 255
        email blank: false, unique: true, email: true
        firstName blank: false, maxSize: 100
        lastName blank: false, maxSize: 100
        phone nullable: true, maxSize: 20
        profilePhoto nullable: true
    }

    static mapping = {
        table 'users'
        password column: '`password`'
    }

    String getFullName() { "$firstName $lastName" }
    String toString() { "$firstName $lastName ($username)" }
}