package co.com.wompi.qa.models;

public class TransactionRequest {
    public int amount_in_cents;
    public String currency;
    public String reference;
    public String customer_email;
    public String acceptance_token;
    public String redirect_url;
    public String signature; // Indispensable para evitar el error 422 [cite: 23]

    public CustomerData customer_data;
    public PaymentMethod payment_method;

    public static class CustomerData {
        public String full_name;
        public String phone_number;
        public String email;
    }

    public static class PaymentMethod {
        public String type;
        public String user_type;
        public String user_legal_id_type;
        public String user_legal_id;
        public String financial_institution_code;
        public String payment_description;
    }

}


