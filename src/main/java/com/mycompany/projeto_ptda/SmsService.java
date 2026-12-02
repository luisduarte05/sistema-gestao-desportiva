package com.mycompany.projeto_ptda;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

public class SmsService {
    // Substitui pelos teus dados do Dashboard do Twilio
    private static final String ACCOUNT_SID =
        System.getenv("TWILIO_ACCOUNT_SID");

private static final String AUTH_TOKEN =
        System.getenv("TWILIO_AUTH_TOKEN");
    public static final String TWILIO_NUMBER = "+15707474732"; 
    public static void enviarCodigo(String telemovelDestino, String codigo) {
        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
        
        // Garante que o número tem o prefixo (ex: +351 para Portugal)
        if (!telemovelDestino.startsWith("+")) {
            telemovelDestino = "+351" + telemovelDestino; 
        }

        Message message = Message.creator(
                new PhoneNumber(telemovelDestino),
                new PhoneNumber(TWILIO_NUMBER),
                "O seu código de recuperação é: " + codigo
        ).create();

        System.out.println("SMS enviado com ID: " + message.getSid());
    }
}