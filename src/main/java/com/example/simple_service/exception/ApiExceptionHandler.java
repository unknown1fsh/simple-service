package com.example.simple_service.exception;

import com.example.simple_service.controller.UserController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * REST API Hata Yöneticisi
 *
 * Sadece REST controller'larına (assignableTypes) uygulanır; böylece JSON API
 * hataları HTML sayfalarına yönlendirilmez.
 *
 * Yanıtlar RFC 7807 / RFC 9457 "Problem Details" formatındadır:
 * <pre>
 * {
 *   "type": "about:blank",
 *   "title": "Conflict",
 *   "status": 409,
 *   "detail": "Bu email adresi zaten kullanılıyor: ali@example.com",
 *   "instance": "/users"
 * }
 * </pre>
 *
 * ResponseEntityExceptionHandler'dan türetilerek Spring MVC'nin standart
 * hataları (ör. bozuk JSON, desteklenmeyen HTTP metodu) da aynı formatta döner.
 */
@RestControllerAdvice(assignableTypes = UserController.class)
public class ApiExceptionHandler extends ResponseEntityExceptionHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(ApiExceptionHandler.class);

    /**
     * Email çakışması → 409 CONFLICT
     */
    @ExceptionHandler(EmailAlreadyInUseException.class)
    public ProblemDetail handleEmailAlreadyInUse(EmailAlreadyInUseException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
    }

    /**
     * İş kuralı / validasyon hatası → 400 BAD REQUEST
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail handleIllegalArgument(IllegalArgumentException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    /**
     * Veritabanı kısıtı ihlali → 409 CONFLICT
     *
     * Service'teki email kontrolü ile kayıt arasında başka bir istek aynı email'i
     * kaydederse (race condition) unique constraint devreye girer.
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail handleDataIntegrityViolation(DataIntegrityViolationException ex) {
        // Sürücü mesajı çakışan değeri (ör. email) içerebileceği için loglanmaz
        LOGGER.warn("Veri bütünlüğü ihlali: {}", ex.getMostSpecificCause().getClass().getSimpleName());
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                "Kayıt veritabanı kısıtlarını ihlal ediyor (ör. email zaten kayıtlı).");
    }

    /**
     * Beklenmeyen hata → 500 INTERNAL SERVER ERROR
     *
     * Hatanın ayrıntısı loglanır ama istemciye gönderilmez (bilgi sızıntısını önler).
     */
    @ExceptionHandler(Exception.class)
    public ProblemDetail handleUnexpected(Exception ex) {
        LOGGER.error("Beklenmeyen REST API hatası", ex);
        return ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR,
                "Beklenmeyen bir hata oluştu.");
    }

    /**
     * @Valid başarısız olduğunda → 400 BAD REQUEST + alan bazlı hata listesi
     *
     * Örnek: { ..., "detail": "İstek doğrulanamadı.", "errors": { "email": "Geçersiz email formatı!" } }
     */
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(@NonNull MethodArgumentNotValidException ex,
                                                                  @NonNull HttpHeaders headers,
                                                                  @NonNull HttpStatusCode status,
                                                                  @NonNull WebRequest request) {
        Map<String, String> errors = new LinkedHashMap<>();
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            errors.putIfAbsent(fieldError.getField(), fieldError.getDefaultMessage());
        }

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "İstek doğrulanamadı.");
        problem.setProperty("errors", errors);
        return ResponseEntity.badRequest().body(problem);
    }
}
