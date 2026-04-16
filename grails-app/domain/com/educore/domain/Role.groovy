package com.educore.domain

class Role {
    String name
    String description

    static constraints = {
        name blank: false, unique: true, maxSize: 50
        description nullable: true, maxSize: 200
    }

    static mapping = {
        table 'roles'
    }

    String toString() { name }
}