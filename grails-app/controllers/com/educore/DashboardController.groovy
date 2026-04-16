package com.educore

class DashboardController {

    DashboardService dashboardService

    def index() {
        def stats = dashboardService.getAdminStats()
        [
                totalStudents:        stats.totalStudents,
                totalTeachers:        stats.totalTeachers,
                totalClasses:         stats.totalClasses,
                totalSubjects:        stats.totalSubjects,
                activeStudents:       stats.activeStudents,
                activeTeachers:       stats.activeTeachers,
                recentAnnouncements:  stats.recentAnnouncements,
                feeCollectedToday:    stats.feeCollectedToday
        ]
    }
}