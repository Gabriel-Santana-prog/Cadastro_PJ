package com.exemplo.empresaapi.service;

import org.springframework.stereotype.Service;

import java.util.regex.Pattern;


@Service
public class ValidacaoService {
    
    // Padrões regex para validação
    private static final Pattern CNPJ_PATTERN = Pattern.compile("\\d{2}\\.?\\d{3}\\.?\\d{3}/?\\d{4}-?\\d{2}");
    private static final Pattern CPF_PATTERN = Pattern.compile("\\d{3}\\.?\\d{3}\\.?\\d{3}-?\\d{2}");
    private static final Pattern CEP_PATTERN = Pattern.compile("\\d{5}-?\\d{3}");
    private static final Pattern TELEFONE_PATTERN = Pattern.compile("\\(?\\d{2}\\)?\\s?\\d{4,5}-?\\d{4}");
    
    /**
     * Valida se um CNPJ é válido
     * 
     * @param cnpj CNPJ a ser validado
     * @return true se válido, false caso contrário
     */
    public boolean validarCnpj(String cnpj) {
        if (cnpj == null || cnpj.trim().isEmpty()) {
            return false;
        }
        
        // Remove caracteres especiais
        String cnpjLimpo = cnpj.replaceAll("[^\\d]", "");
        
        // Verifica se tem 14 dígitos
        if (cnpjLimpo.length() != 14) {
            return false;
        }
        
        // Verifica se não são todos os dígitos iguais
        if (cnpjLimpo.matches("(\\d)\\1{13}")) {
            return false;
        }
        
        // Validação dos dígitos verificadores
        return validarDigitosCnpj(cnpjLimpo);
    }
    
    /**
     * Valida se um CPF é válido
     * 
     * @param cpf CPF a ser validado
     * @return true se válido, false caso contrário
     */
    public boolean validarCpf(String cpf) {
        if (cpf == null || cpf.trim().isEmpty()) {
            return false;
        }
        
        // Remove caracteres especiais
        String cpfLimpo = cpf.replaceAll("[^\\d]", "");
        
        // Verifica se tem 11 dígitos
        if (cpfLimpo.length() != 11) {
            return false;
        }
        
        // Verifica se não são todos os dígitos iguais
        if (cpfLimpo.matches("(\\d)\\1{10}")) {
            return false;
        }
        
        // Validação dos dígitos verificadores
        return validarDigitosCpf(cpfLimpo);
    }
    
    /**
     * Valida se um CEP está no formato correto
     * 
     * @param cep CEP a ser validado
     * @return true se válido, false caso contrário
     */
    public boolean validarCep(String cep) {
        if (cep == null || cep.trim().isEmpty()) {
            return false;
        }
        
        return CEP_PATTERN.matcher(cep).matches();
    }
    
    /**
     * Valida se um telefone está no formato correto
     * 
     * @param telefone Telefone a ser validado
     * @return true se válido, false caso contrário
     */
    public boolean validarTelefone(String telefone) {
        if (telefone == null || telefone.trim().isEmpty()) {
            return true; // Telefone é opcional
        }
        
        return TELEFONE_PATTERN.matcher(telefone).matches();
    }
    
    /**
     * Valida se um email está no formato correto
     * 
     * @param email Email a ser validado
     * @return true se válido, false caso contrário
     */
    public boolean validarEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        
        // Validação básica de email
        return email.contains("@") && email.contains(".") && email.length() > 5;
    }
    
    /**
     * Formata um CNPJ para o padrão XX.XXX.XXX/XXXX-XX
     * 
     * @param cnpj CNPJ a ser formatado
     * @return CNPJ formatado
     */
    public String formatarCnpj(String cnpj) {
        if (cnpj == null) return null;
        
        String cnpjLimpo = cnpj.replaceAll("[^\\d]", "");
        
        if (cnpjLimpo.length() == 14) {
            return cnpjLimpo.substring(0, 2) + "." +
                   cnpjLimpo.substring(2, 5) + "." +
                   cnpjLimpo.substring(5, 8) + "/" +
                   cnpjLimpo.substring(8, 12) + "-" +
                   cnpjLimpo.substring(12, 14);
        }
        
        return cnpj;
    }
    
    /**
     * Formata um CPF para o padrão XXX.XXX.XXX-XX
     * 
     * @param cpf CPF a ser formatado
     * @return CPF formatado
     */
    public String formatarCpf(String cpf) {
        if (cpf == null) return null;
        
        String cpfLimpo = cpf.replaceAll("[^\\d]", "");
        
        if (cpfLimpo.length() == 11) {
            return cpfLimpo.substring(0, 3) + "." +
                   cpfLimpo.substring(3, 6) + "." +
                   cpfLimpo.substring(6, 9) + "-" +
                   cpfLimpo.substring(9, 11);
        }
        
        return cpf;
    }
    
    /**
     * Formata um CEP para o padrão XXXXX-XXX
     * 
     * @param cep CEP a ser formatado
     * @return CEP formatado
     */
    public String formatarCep(String cep) {
        if (cep == null) return null;
        
        String cepLimpo = cep.replaceAll("[^\\d]", "");
        
        if (cepLimpo.length() == 8) {
            return cepLimpo.substring(0, 5) + "-" + cepLimpo.substring(5, 8);
        }
        
        return cep;
    }
    
    // Métodos privados para validação de dígitos
    
    private boolean validarDigitosCnpj(String cnpj) {
        try {
            // Primeiro dígito verificador
            int soma = 0;
            int peso = 5;
            
            for (int i = 0; i < 12; i++) {
                soma += Character.getNumericValue(cnpj.charAt(i)) * peso;
                peso = (peso == 2) ? 9 : peso - 1;
            }
            
            int digito1 = (soma % 11 < 2) ? 0 : 11 - (soma % 11);
            
            if (Character.getNumericValue(cnpj.charAt(12)) != digito1) {
                return false;
            }
            
            // Segundo dígito verificador
            soma = 0;
            peso = 6;
            
            for (int i = 0; i < 13; i++) {
                soma += Character.getNumericValue(cnpj.charAt(i)) * peso;
                peso = (peso == 2) ? 9 : peso - 1;
            }
            
            int digito2 = (soma % 11 < 2) ? 0 : 11 - (soma % 11);
            
            return Character.getNumericValue(cnpj.charAt(13)) == digito2;
            
        } catch (Exception e) {
            return false;
        }
    }
    
    private boolean validarDigitosCpf(String cpf) {
        try {
            // Primeiro dígito verificador
            int soma = 0;
            
            for (int i = 0; i < 9; i++) {
                soma += Character.getNumericValue(cpf.charAt(i)) * (10 - i);
            }
            
            int digito1 = (soma % 11 < 2) ? 0 : 11 - (soma % 11);
            
            if (Character.getNumericValue(cpf.charAt(9)) != digito1) {
                return false;
            }
            
            // Segundo dígito verificador
            soma = 0;
            
            for (int i = 0; i < 10; i++) {
                soma += Character.getNumericValue(cpf.charAt(i)) * (11 - i);
            }
            
            int digito2 = (soma % 11 < 2) ? 0 : 11 - (soma % 11);
            
            return Character.getNumericValue(cpf.charAt(10)) == digito2;
            
        } catch (Exception e) {
            return false;
        }
    }
}

