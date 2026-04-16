package com.educore.api.v1

import com.educore.FeePaymentService
import com.educore.domain.*
import grails.converters.JSON
import grails.validation.ValidationException

import grails.gorm.transactions.Transactional
@Transactional
class FeePaymentRestController {

    FeePaymentService feePaymentService

    static responseFormats = ['json']
    static allowedMethods = [index: 'GET', show: 'GET', save: 'POST', update: ['PUT','PATCH'], delete: 'DELETE']

    def index(Integer page, Integer size, Long studentId, String status, String paymentMethod) {
        int max = Math.min(size ?: 20, 100)
        int pageIndex = (page ?: 1) - 1
        int offset = pageIndex * max

        def query = FeePayment.where {}

        if (studentId) {
            def student = Student.get(studentId)
            if (student) query = query.where { student == student }
        }

        if (status) {
            query = query.where { status == status }
        }

        if (paymentMethod) {
            query = query.where { paymentMethod == paymentMethod }
        }

        def payments = query.list(max: max, offset: offset, sort: 'paymentDate', order: 'desc')
        def total = query.count()

        render([items: payments.collect { toDto(it) }, page: page ?: 1, size: max, total: total] as JSON)
    }

    def show(Long id) {
        def payment = feePaymentService.get(id)
        if (!payment) {
            response.status = 404
render([error: 'NOT_FOUND', message: 'Fee payment not found'] as JSON)
            return
        }
        render toDto(payment) as JSON
    }

    def save() {
        def payload = request.JSON

        def student = Student.get(payload.studentId as Long)
        if (!student) { response.status = 400
        render([error: 'INVALID_STUDENT'] as JSON); return }

        def feeStructure = FeeStructure.get(payload.feeStructureId as Long)
        if (!feeStructure) { response.status = 400
        render([error: 'INVALID_FEE_STRUCTURE'] as JSON); return }

        def recordedBy = null
        if (payload.recordedById) {
            recordedBy = User.get(payload.recordedById as Long)
        }

        def paymentDate = null
        try { paymentDate = payload.paymentDate ? java.sql.Date.valueOf(payload.paymentDate.toString()) : new Date() } catch (e) {}

        def payment = new FeePayment(
                student: student,
                feeStructure: feeStructure,
                amountPaid: new BigDecimal(payload.amountPaid?.toString() ?: '0'),
                discount: new BigDecimal(payload.discount?.toString() ?: '0'),
                fine: new BigDecimal(payload.fine?.toString() ?: '0'),
                paymentMethod: payload.paymentMethod ?: 'CASH',
                transactionId: payload.transactionId ?: null,
                receiptNumber: payload.receiptNumber ?: null,
                paymentDate: paymentDate,
                status: payload.status ?: 'PAID',
                remarks: payload.remarks ?: null,
                recordedBy: recordedBy
        )

        if (!payment.save()) {
            response.status = 422
render([error: 'VALIDATION_ERROR', details: payment.errors.allErrors*.defaultMessage] as JSON)
            return
        }

        response.status = 201
        render(toDto(payment) as JSON)
    }

    def update(Long id) {
        def payment = feePaymentService.get(id)
        if (!payment) { response.status = 404
        render([error: 'NOT_FOUND'] as JSON); return }

        def payload = request.JSON

        if (payload.student?.id) payment.student = Student.get(payload.student.id as Long)
        if (payload.feeStructure?.id) payment.feeStructure = FeeStructure.get(payload.feeStructure.id as Long)
        if (payload.recordedBy?.id) payment.recordedBy = User.get(payload.recordedBy.id as Long)

        payment.amountPaid = payload.amountPaid ? new BigDecimal(payload.amountPaid.toString()) : payment.amountPaid
        payment.discount = payload.discount ? new BigDecimal(payload.discount.toString()) : payment.discount
        payment.fine = payload.fine ? new BigDecimal(payload.fine.toString()) : payment.fine
        payment.paymentMethod = payload.paymentMethod ?: payment.paymentMethod
        payment.transactionId = payload.transactionId ?: payment.transactionId
        payment.receiptNumber = payload.receiptNumber ?: payment.receiptNumber
        payment.status = payload.status ?: payment.status
        payment.remarks = payload.remarks ?: payment.remarks

        if (payload.paymentDate) {
            try {
                payment.paymentDate = java.sql.Date.valueOf(payload.paymentDate.toString())
            } catch (e) {}
        }

        if (!payment.save()) {
            response.status = 422
render([error: 'VALIDATION_ERROR', details: payment.errors.allErrors*.defaultMessage] as JSON)
            return
        }

        render toDto(payment) as JSON
    }

    def delete(Long id) {
        try {
            feePaymentService.delete(id)
            response.status = 204
        render text: ''
        } catch (e) {
            response.status = 400
render([error: 'DELETE_FAILED', message: e.message] as JSON)
        }
    }

    private Map toDto(FeePayment fp) {
        [
                id: fp.id,
                student: fp.student ? [id: fp.student.id, studentId: fp.student.studentId, fullName: fp.student.user.fullName] : null,
                feeStructure: fp.feeStructure ? [id: fp.feeStructure.id, feeType: fp.feeStructure.feeType, amount: fp.feeStructure.amount] : null,
                amountPaid: fp.amountPaid,
                discount: fp.discount,
                fine: fp.fine,
                paymentMethod: fp.paymentMethod,
                transactionId: fp.transactionId,
                receiptNumber: fp.receiptNumber,
                paymentDate: fp.paymentDate,
                status: fp.status,
                remarks: fp.remarks,
                recordedBy: fp.recordedBy ? [id: fp.recordedBy.id, username: fp.recordedBy.username, fullName: fp.recordedBy.fullName] : null,
                dateCreated: fp.dateCreated,
                lastUpdated: fp.lastUpdated
        ]
    }
}
