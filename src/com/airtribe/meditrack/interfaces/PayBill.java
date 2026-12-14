package com.airtribe.meditrack.interfaces;

import com.airtribe.meditrack.entity.Bill;

/**
 * PayBill
 */
public interface PayBill {

    Bill genertateBill();

    default double calculateTaxAmount(double baseAmount, double taxRate){
         if(baseAmount <= 0.0 || taxRate <= 0.0){
            return 0.0;
         }

         return baseAmount * taxRate;

    }

    default double calculateTotalBillWithTax(double baseAmount, double taxRate){

        return baseAmount + calculateTaxAmount(baseAmount, taxRate);
    }

}