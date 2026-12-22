package com.example.simple_service.exception;

/**
 * Email adresi başka bir kullanıcı tarafından kullanılıyorsa fırlatılır.
 *
 * IllegalArgumentException'dan türetilmiştir; böylece "geçersiz girdi" olarak
 * yakalayan mevcut kodlar çalışmaya devam eder. REST katmanı bu özel tipi
 * ayırt ederek 409 CONFLICT döndürür.
 */
public class EmailAlreadyInUseException extends IllegalArgumentException {

    public EmailAlreadyInUseException(String message) {
        super(message);
    }
}
