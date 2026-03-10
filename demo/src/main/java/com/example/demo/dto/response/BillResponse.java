package com.example.demo.dto.response;

public class BillResponse {
    private String productname;
    private int totalPrice;
    private int nettotal;

    public BillResponse(String productname, int totalPrice, int nettotal) {
        this.productname = productname;
        this.totalPrice = totalPrice;
        this.nettotal=nettotal;
    }

    public String getProductname() {
        return productname;
    }

    public void setProductname(String productname) {
        this.productname = productname;
    }

    public int getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }

    public int getNettotal() {
        return nettotal;
    }

    public void setNettotal(int nettotal) {
        this.nettotal = nettotal;
    }

    

    

    
    
}
