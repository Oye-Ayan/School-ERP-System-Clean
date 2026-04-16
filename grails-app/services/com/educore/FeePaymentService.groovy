package com.educore

import com.educore.domain.*
import grails.gorm.transactions.Transactional
import grails.validation.ValidationException

@Transactional
class FeePaymentService {

    def list(Map params) {
        FeePayment.list(params)
    }

    def count() {
        FeePayment.count()
    }

    def get(Long id) {
        FeePayment.get(id)
    }

    def save(FeePayment feePayment) {
        if (!feePayment.save(flush: true)) {
            throw new ValidationException("Could not save fee payment", feePayment.errors)
        }
        feePayment
    }

    def update(FeePayment feePayment, Map params) {
        feePayment.properties = params
        save(feePayment)
    }

    def delete(Long id) {
        def feePayment = get(id)
        if (!feePayment) throw new RuntimeException("Fee payment not found")
        feePayment.delete(flush: true)
    }

    def getByStudent(Long studentId) {
        Student student = Student.get(studentId)
        if (!student) throw new RuntimeException("Student not found")
        FeePayment.findAllByStudent(student, [sort: 'paymentDate', order: 'desc'])
    }

    def getByStudentAndStatus(Long studentId, String status) {
        Student student = Student.get(studentId)
        if (!student) throw new RuntimeException("Student not found")
        FeePayment.findAllByStudentAndStatus(student, status, [sort: 'paymentDate', order: 'desc'])
    }

    def getStudentFeesPending(Long studentId) {
        Student student = Student.get(studentId)
        if (!student) throw new RuntimeException("Student not found")
        FeePayment.findAllByStudentAndStatusInList(student, ['PENDING', 'PARTIAL', 'OVERDUE'], [sort: 'paymentDate', order: 'desc'])
    }

    def getTotalFeesCollected(Date startDate = null, Date endDate = null) {
        def criteria = FeePayment.where { status == 'PAID' }

        if (startDate) {
            criteria = criteria.where { paymentDate >= startDate }
        }
        if (endDate) {
            criteria = criteria.where { paymentDate <= endDate }
        }

        def payments = criteria.list()
        payments.inject(0.0) { sum, payment -> sum + (payment.amountPaid ?: 0) }
    }

    def getTotalFeesCollectedToday() {
        def today = new Date().clearTime()
        def tomorrow = today + 1
        FeePayment.where {
            status == 'PAID' &&
                    paymentDate >= today &&
                    paymentDate < tomorrow
        }.list().inject(0.0) { sum, payment -> sum + (payment.amountPaid ?: 0) }
    }

    def getPaymentsByMethod(String method) {
        FeePayment.findAllByPaymentMethod(method, [sort: 'paymentDate', order: 'desc'])
    }

    def getPaymentsByStatus(String status) {
        FeePayment.findAllByStatus(status, [sort: 'paymentDate', order: 'desc'])
    }

    def search(String query) {
        FeePayment.where {
            student.user.firstName =~ "%${query}%" ||
                    student.user.lastName  =~ "%${query}%" ||
                    transactionId =~ "%${query}%" ||
                    receiptNumber =~ "%${query}%"
        }.list()
    }
}
