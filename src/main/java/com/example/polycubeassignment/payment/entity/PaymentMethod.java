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
            int discount = (int) Math.floor(amountAfterGradeDiscount * 0.05);
            return Math.max(0, amountAfterGradeDiscount - discount);
        }
    };

    public abstract int applyDiscount(int amountAfterGradeDiscount);
}
