package com.educore.api.v1

import grails.converters.JSON

class HealthController {

    static responseFormats = ['json']
    static allowedMethods = [check: 'GET']

    def check() {
        render([status: 'UP', timestamp: System.currentTimeMillis()] as JSON)
    }
}
