package com.educore.domain

class UserRole implements Serializable {

    private static final long serialVersionUID = 1L

    User user
    Role role

    static constraints = {
        user unique: 'role'
    }

    static mapping = {
        table 'user_roles'
        id composite: ['user', 'role']
        version false
    }

    boolean equals(other) {
        if (!(other instanceof UserRole)) return false
        other.user?.id == user?.id && other.role?.id == role?.id
    }

    int hashCode() {
        def builder = new org.apache.commons.lang3.builder.HashCodeBuilder()
        if (user) builder.append(user.id)
        if (role) builder.append(role.id)
        builder.toHashCode()
    }
}