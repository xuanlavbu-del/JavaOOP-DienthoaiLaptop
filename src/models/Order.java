package models;

public class Order {

    private String orderCode;

    private String customerCode;

    private String productItemCode;

    private long orderPrice;

    private String date;

    public String getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(
            String orderCode) {

        this.orderCode = orderCode;
    }

    public String getCustomerCode() {
        return customerCode;
    }

    public void setCustomerCode(
            String customerCode) {

        this.customerCode = customerCode;
    }

    public String getProductItemCode() {
        return productItemCode;
    }

    public void setProductItemCode(
            String productItemCode) {

        this.productItemCode =
                productItemCode;
    }

    public long getOrderPrice() {
        return orderPrice;
    }

    public void setOrderPrice(
            long orderPrice) {

        this.orderPrice = orderPrice;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
