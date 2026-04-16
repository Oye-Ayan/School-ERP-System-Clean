//class UrlMappings {
//    static mappings = {
//        "/"(controller: 'dashboard', action: 'index')
//        "/dashboard"(controller: 'dashboard', action: 'index')
//        "/$controller/$action?/$id?(.$format)?"{
//            constraints {}
//        }
//        "500"(view:'/error')
//        "404"(view:'/notFound')
//    }
//}

class UrlMappings {
    static mappings = {
        "/"(controller: 'dashboard', action: 'index')

        // API v1 auth routes
        "/api/v1/auth/login"(controller: 'auth', action: 'login')
        "/api/v1/health"(controller: 'health', action: 'check')

        // API v1 REST student routes
        "/api/v1/students"(controller: 'studentRest', action: 'index', method: 'GET')
        "/api/v1/students"(controller: 'studentRest', action: 'save', method: 'POST')
        "/api/v1/students/$id"(controller: 'studentRest', action: 'show', method: 'GET')
        "/api/v1/students/$id"(controller: 'studentRest', action: 'update', method: ['PUT','PATCH'])
        "/api/v1/students/$id"(controller: 'studentRest', action: 'delete', method: 'DELETE')

        // API v1 REST teacher routes
        "/api/v1/teachers"(controller: 'teacherRest', action: 'index', method: 'GET')
        "/api/v1/teachers"(controller: 'teacherRest', action: 'save', method: 'POST')
        "/api/v1/teachers/$id"(controller: 'teacherRest', action: 'show', method: 'GET')
        "/api/v1/teachers/$id"(controller: 'teacherRest', action: 'update', method: ['PUT','PATCH'])
        "/api/v1/teachers/$id"(controller: 'teacherRest', action: 'delete', method: 'DELETE')

        // API v1 REST announcement routes
        "/api/v1/announcements"(controller: 'announcementRest', action: 'index', method: 'GET')
        "/api/v1/announcements"(controller: 'announcementRest', action: 'save', method: 'POST')
        "/api/v1/announcements/$id"(controller: 'announcementRest', action: 'show', method: 'GET')
        "/api/v1/announcements/$id"(controller: 'announcementRest', action: 'update', method: ['PUT','PATCH'])
        "/api/v1/announcements/$id"(controller: 'announcementRest', action: 'delete', method: 'DELETE')

        // API v1 REST attendance routes
        "/api/v1/attendance"(controller: 'attendanceRest', action: 'index', method: 'GET')
        "/api/v1/attendance"(controller: 'attendanceRest', action: 'save', method: 'POST')
        "/api/v1/attendance/$id"(controller: 'attendanceRest', action: 'show', method: 'GET')
        "/api/v1/attendance/$id"(controller: 'attendanceRest', action: 'update', method: ['PUT','PATCH'])
        "/api/v1/attendance/$id"(controller: 'attendanceRest', action: 'delete', method: 'DELETE')

        // API v1 REST grade routes
        "/api/v1/grades"(controller: 'gradeRest', action: 'index', method: 'GET')
        "/api/v1/grades"(controller: 'gradeRest', action: 'save', method: 'POST')
        "/api/v1/grades/$id"(controller: 'gradeRest', action: 'show', method: 'GET')
        "/api/v1/grades/$id"(controller: 'gradeRest', action: 'update', method: ['PUT','PATCH'])
        "/api/v1/grades/$id"(controller: 'gradeRest', action: 'delete', method: 'DELETE')

        // API v1 REST enrollment routes
        "/api/v1/enrollments"(controller: 'enrollmentRest', action: 'index', method: 'GET')
        "/api/v1/enrollments"(controller: 'enrollmentRest', action: 'save', method: 'POST')
        "/api/v1/enrollments/$id"(controller: 'enrollmentRest', action: 'show', method: 'GET')
        "/api/v1/enrollments/$id"(controller: 'enrollmentRest', action: 'update', method: ['PUT','PATCH'])
        "/api/v1/enrollments/$id"(controller: 'enrollmentRest', action: 'delete', method: 'DELETE')

        // API v1 REST timetable routes
        "/api/v1/timetables"(controller: 'timetableRest', action: 'index', method: 'GET')
        "/api/v1/timetables"(controller: 'timetableRest', action: 'save', method: 'POST')
        "/api/v1/timetables/$id"(controller: 'timetableRest', action: 'show', method: 'GET')
        "/api/v1/timetables/$id"(controller: 'timetableRest', action: 'update', method: ['PUT','PATCH'])
        "/api/v1/timetables/$id"(controller: 'timetableRest', action: 'delete', method: 'DELETE')

        // API v1 REST fee payment routes
        "/api/v1/fee-payments"(controller: 'feePaymentRest', action: 'index', method: 'GET')
        "/api/v1/fee-payments"(controller: 'feePaymentRest', action: 'save', method: 'POST')
        "/api/v1/fee-payments/$id"(controller: 'feePaymentRest', action: 'show', method: 'GET')
        "/api/v1/fee-payments/$id"(controller: 'feePaymentRest', action: 'update', method: ['PUT','PATCH'])
        "/api/v1/fee-payments/$id"(controller: 'feePaymentRest', action: 'delete', method: 'DELETE')

        // API v1 REST subject routes
        "/api/v1/subjects"(controller: 'subjectRest', action: 'index', method: 'GET')
        "/api/v1/subjects"(controller: 'subjectRest', action: 'save', method: 'POST')
        "/api/v1/subjects/$id"(controller: 'subjectRest', action: 'show', method: 'GET')
        "/api/v1/subjects/$id"(controller: 'subjectRest', action: 'update', method: ['PUT','PATCH'])
        "/api/v1/subjects/$id"(controller: 'subjectRest', action: 'delete', method: 'DELETE')

        // API v1 REST school class routes
        "/api/v1/classes"(controller: 'schoolClassRest', action: 'index', method: 'GET')
        "/api/v1/classes"(controller: 'schoolClassRest', action: 'save', method: 'POST')
        "/api/v1/classes/$id"(controller: 'schoolClassRest', action: 'show', method: 'GET')
        "/api/v1/classes/$id"(controller: 'schoolClassRest', action: 'update', method: ['PUT','PATCH'])
        "/api/v1/classes/$id"(controller: 'schoolClassRest', action: 'delete', method: 'DELETE')

        // catch-all for web app
        "/$controller/$action?/$id?(.$format)?"{
            constraints {}
        }
        "500"(view:'/error')
        "404"(view:'/notFound')
    }
}