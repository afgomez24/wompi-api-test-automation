package co.com.wompi.qa.utils;

import co.com.wompi.qa.models.TransactionRequest;
import org.apache.commons.codec.digest.DigestUtils;

public class TestData {
    public static final String PRIVATE_KEY = "prv_stagtest_5i0ZGIGiFcDQifYsXxvsny7Y37tKqFWg"; // [cite: 22, 48]
    public static final String INTEGRITY_KEY = "stagtest_integrity_nAIBuqayW70XpUqJS4qf4STYiISd89Fp"; // [cite: 23]

    public static TransactionRequest buildPseTransaction() {
        TransactionRequest tr = new TransactionRequest();
        tr.amount_in_cents = 500000; // [cite: 51]
        tr.currency = "COP"; // [cite: 51]
        tr.reference = "QA-" + System.currentTimeMillis(); // [cite: 51]
        tr.customer_email = "qa.test@wompi.com"; // [cite: 51]
        tr.acceptance_token = "eyJhbGciOiJIUzI1NiJ9.eyJjb250cmFjdF9pZCI6NTA3LCJwZXJtYWxpbmsiOiJodHRwczovL3dvbXBpLmNvbS9hc3NldHMvZG93bmxvYWRibGUvcmVnbGFtZW50by1Vc3Vhcmlvcy1Db2xvbWJpYS5wZGYiLCJmaWxlX2hhc2giOiJkYzJkNGUzMDVlNGQzNmFhYjhjYzU3N2I1YTY5Nzg1MSIsImppdCI6IjE3NzAxMjU3MjktMzI5OTgiLCJlbWFpbCI6IiIsImV4cCI6MTc3MDEyOTMyOX0.MKKzf9UJ54y77_FB0zO6jp5O2J-08sMqzgV7Rf87H3I"; // [cite: 49, 51]
        tr.redirect_url = "https://www.google.com"; // [cite: 51, 52]

        // --- CALCULO DE FIRMA ---
        String cadenaHash = tr.reference + tr.amount_in_cents + tr.currency + INTEGRITY_KEY;
        tr.signature = DigestUtils.sha256Hex(cadenaHash);

        // 1. Datos Cliente
        tr.customer_data = new TransactionRequest.CustomerData();
        tr.customer_data.full_name = "QA Automation";
        tr.customer_data.phone_number = "3001234567"; // [cite: 53]
        tr.customer_data.email = tr.customer_email;

        // 2. Medio de Pago
        tr.payment_method = new TransactionRequest.PaymentMethod();
        tr.payment_method.type = "PSE";
        tr.payment_method.user_type = "0";
        tr.payment_method.user_legal_id_type = "CC";
        tr.payment_method.user_legal_id = "123456789";
        tr.payment_method.financial_institution_code = "1007";
        tr.payment_method.payment_description = "Pago de prueba QA";

        return tr;
    }
}




