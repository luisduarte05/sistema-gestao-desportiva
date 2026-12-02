/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projeto_ptda;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 *
 * @author catyp
 */
public class PasswordHasher {
    
    private static final String ALGORITMO = "SHA-256";
    
    public static String hashSHA256 (String passowrd){
        try{
            MessageDigest digest = MessageDigest.getInstance(ALGORITMO);
            byte[] hash = digest.digest(passowrd.getBytes());
            
            //coverter o array de bytes para string hexadecimal
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if(hex.length() == 1 ) 
                    hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e){
            // Se o Java não suportar SHA-256 (nunca deve acontecer)
            throw new RuntimeException("Erro: Algoritmo de has SHA-256 nao disponivel", e);
        }
    }
    
    public static boolean validarPassword(String password) {
        if (password == null) return false;
        
        // Regex: 8+ caracteres, 1 Maiúscula, 1 Minúscula e 1 Número
        String regex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$";
        return password.matches(regex);
    }
    
}
