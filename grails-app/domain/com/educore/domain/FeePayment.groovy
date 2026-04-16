package com.educore.domain

class FeePayment {
    Student student
    FeeStructure feeStructure
    BigDecimal amountPaid
    BigDecimal discount = 0
    BigDecimal fine = 0
    String paymentMethod   // CASH, BANK_TRANSFER, CHEQUE, ONLINE
    String transactionId
    String receiptNumber
    Date paymentDate
    String status = 'PAID' // PAID, PENDING, PARTIAL, OVERDUE
    String remarks
    User recordedBy
    Date dateCreated
    Date lastUpdated

    static constraints = {
        amountPaid min: 0.0
        discount min: 0.0
        fine min: 0.0
        paymentMethod inList: ['CASH', 'BANK_TRANSFER', 'CHEQUE', 'ONLINE']
        transactionId nullable: true, maxSize: 100
        receiptNumber nullable: true, unique: true, maxSize: 50
        status inList: ['PAID', 'PENDING', 'PARTIAL', 'OVERDUE']
        remarks nullable: true, maxSize: 500
    }

    static mapping = {
        table 'fee_payments'
    }
}