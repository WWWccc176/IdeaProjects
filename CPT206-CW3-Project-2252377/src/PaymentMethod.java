public enum PaymentMethod {
    CASH(0.0),
    CARD(0.01),
    ALIPAY(0.005),
    WECHAT(0.005);

    private final double feeRate;
    PaymentMethod(double rate) {
        this.feeRate = rate;
    }
    public double getFeeRate() {
        return feeRate;
    }


    public static PaymentMethod fromString(String s) {
        if (s == null) {
            throw new IllegalArgumentException("paymentMethod cannot be null");
        }
        if (s.isEmpty()) {
            throw new IllegalArgumentException("paymentMethod cannot be empty");
        }

        String key = s.trim().toLowerCase();

        if (key.equals("cash")) {
            return CASH;
        } else if (key.equals("card")) {
            return CARD;
        } else if (key.equals("alipay")) {
            return ALIPAY;
        } else if (key.equals("wechat")) {
            return WECHAT;
        } else {
            throw new IllegalArgumentException("Unknown method: " + s);
        }
    }
}
