package com.example.polycubeassignment.payment.entity;

public enum PaymentMethod {

    CREDIT_CARD {
        @Override
        public int applyDiscount(int amountAfterGradeDiscount) {
            return amountAfterGradeDiscount;
        }
    },
    POINT {
        @Override
        public int applyDiscount(int amountAfterGradeDiscount) {
            return amountAfterGradeDiscount;
        }
    };

    public abstract int applyDiscount(int amountAfterGradeDiscount);
}
