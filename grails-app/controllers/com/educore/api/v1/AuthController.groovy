package com.educore.api.v1

import com.educore.JwtService
import com.educore.domain.User
import grails.converters.JSON
import grails.gorm.transactions.Transactional

@Transactional
class AuthController {

    JwtService jwtService

    static responseFormats = ['json']
    static allowedMethods = [login: 'POST']

    def login() {
        def body = request.JSON
        if (!body?.username || !body?.password) {
            response.status = 400
            render([error: 'INVALID_REQUEST', message: 'username and password required'] as JSON)
            return
        }

        def user = User.findByUsername(body.username.toString())
        if (!user) {
            response.status = 401
            render([error: 'INVALID_CREDENTIALS'] as JSON)
            return
        }

        // NOTE: current app stores plaintext passwords in DB (BootStrap). Replace with hashed checks in production.
        if (user.password != body.password.toString()) {
            response.status = 401
            render([error: 'INVALID_CREDENTIALS'] as JSON)
            return
        }

        def claims = [sub: user.id.toString(), username: user.username, roles: user.roles*.name]
        def token = jwtService.generateToken(claims)

        response.status = 200
        render([access_token: token, token_type: 'Bearer', expires_in: jwtService.expirationSeconds, user: [id: user.id, username: user.username, fullName: user.fullName]] as JSON)
    }
}
