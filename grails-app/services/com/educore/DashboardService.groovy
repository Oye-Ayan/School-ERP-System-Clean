package com.educore

import com.educore.domain.*
import grails.gorm.transactions.Transactional

@Transactional(readOnly = true)
class DashboardService {

    def getAdminStats() {
        def today = new Date()
        def cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        def startOfDay = cal.getTime()

        [
                totalStudents:       Student.count(),
                activeStudents:      Student.countByStatus('ACTIVE'),
                totalTeachers:       Teacher.count(),
                activeTeachers:      Teacher.countByStatus('ACTIVE'),
                totalClasses:        SchoolClass.count(),
                totalSubjects:       Subject.count(),
                recentAnnouncements: Announcement.findAllByIsActive(
                        true,
                        [sort: 'dateCreated', order: 'desc', max: 5]
                ),
                feeCollectedToday:   FeePayment.where {
                    paymentDate >= startOfDay
                }.sum('amountPaid') ?: 0
        ]
    }
}