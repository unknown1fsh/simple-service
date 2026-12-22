package com.example.simple_service.exception;

import com.example.simple_service.controller.UserViewController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

//TODO: ViewExceptionHandler - Web Arayüzü (Thymeleaf) Hata Yöneticisi
// @ControllerAdvice ile controller'larda fırlatılan exception'lar merkezi olarak yakalanır.
// assignableTypes ile sadece web arayüzü controller'ı hedeflenir; REST API hataları
// ApiExceptionHandler tarafından JSON olarak döndürülür.

/**
 * Web Arayüzü Hata Yöneticisi
 *
 * Sadece {@link UserViewController} için geçerlidir.
 *
 * Davranış:
 * - Kullanıcı kaynaklı hatalar (geçersiz girdi, hatalı parametre) → mesajla birlikte
 *   kullanıcı listesine yönlendirilir (flash message).
 * - Beklenmeyen hatalar → hata sayfası gösterilir. Listeye yönlendirilmez; çünkü
 *   liste sayfası da hata veriyorsa (ör. veritabanı kapalı) sonsuz yönlendirme
 *   döngüsü oluşurdu.
 */
@ControllerAdvice(assignableTypes = UserViewController.class)
public class ViewExceptionHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(ViewExceptionHandler.class);

    /**
     * İş kuralı / validasyon hataları
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public String handleIllegalArgumentException(IllegalArgumentException ex,
                                                 RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        return "redirect:/users/view";
    }

    /**
     * Hatalı URL parametresi (ör. /users/view?id=abc)
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public String handleTypeMismatch(MethodArgumentTypeMismatchException ex,
                                     RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("errorMessage",
                "Geçersiz parametre değeri: " + ex.getName());
        return "redirect:/users/view";
    }

    /**
     * Beklenmeyen hatalar → templates/error.html
     *
     * Hata ayrıntısı loglanır, kullanıcıya genel bir mesaj gösterilir.
     */
    @ExceptionHandler(Exception.class)
    public ModelAndView handleGenericException(Exception ex) {
        LOGGER.error("Web arayüzünde beklenmeyen hata", ex);

        ModelAndView modelAndView = new ModelAndView("error", HttpStatus.INTERNAL_SERVER_ERROR);
        modelAndView.addObject("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        modelAndView.addObject("error", "Beklenmeyen bir hata oluştu. Lütfen daha sonra tekrar deneyin.");
        modelAndView.addObject("pageTitle", "Hata");
        return modelAndView;
    }
}
