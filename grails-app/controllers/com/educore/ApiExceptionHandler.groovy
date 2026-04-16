package com.educore

import grails.converters.JSON
import grails.validation.ValidationException

class ApiExceptionHandler {

    static def handle(Exception e, def response) {
        if (e instanceof ValidationException) {
            response.status = 422
            response.json = [status: 422, error: 'VALIDATION_ERROR', message: "email should be unique", details: e.errors.allErrors*.defaultMessage]
            return
        }
        response.status = 500
        response.json = [status: 500, error: 'INTERNAL_ERROR', message: e.message]
    }
}
