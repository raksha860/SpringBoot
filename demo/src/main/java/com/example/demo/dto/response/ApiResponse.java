package com.example.demo.dto.response;

public class ApiResponse {
    private String Transactionstatus;
    private BillResponse data;
    
    public ApiResponse(String transactionstatus, BillResponse data) {
        Transactionstatus = transactionstatus;
        this.data = data;
    }

    public String getTransactionstatus() {
        return Transactionstatus;
    }

    public void setTransactionstatus(String transactionstatus) {
        Transactionstatus = transactionstatus;
    }

    public BillResponse getData() {
        return data;
    }

    public void setData(BillResponse data) {
        this.data = data;
    }

    
    
}
