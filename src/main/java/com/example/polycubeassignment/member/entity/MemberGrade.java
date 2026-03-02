package com.example.polycubeassignment.member.entity;

public enum MemberGrade {

    NORMAL {
        @Override
        public int applyDiscount(int originAmount) {
            return originAmount;
        }
    },
    VIP {
        @Override
        public int applyDiscount(int originAmount) {
            return Math.max(0, originAmount - 1000);
        }
    },
    VVIP {
        @Override
        public int applyDiscount(int originAmount) {
            int discount = (int) Math.floor(originAmount * 0.10);
            return Math.max(0, originAmount - discount);
        }
    };

    public abstract int applyDiscount(int originAmount);
}
