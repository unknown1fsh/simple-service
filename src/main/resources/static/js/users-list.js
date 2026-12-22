/*
 * Kullanıcı listesi sayfası davranışları
 *
 * - Sayfa başına kayıt sayısı değiştiğinde ilk sayfaya dönerek listeyi yeniler.
 * - data-confirm özniteliği olan formlarda gönderimden önce onay ister.
 */
document.addEventListener('DOMContentLoaded', function () {
    'use strict';

    var pageSizeSelect = document.getElementById('pageSizeSelect');
    if (pageSizeSelect) {
        pageSizeSelect.addEventListener('change', function () {
            var params = new URLSearchParams(window.location.search);
            params.set('size', this.value);
            params.set('page', '0');
            window.location.href = '/users/view?' + params.toString();
        });
    }

    document.querySelectorAll('form[data-confirm]').forEach(function (form) {
        form.addEventListener('submit', function (event) {
            if (!window.confirm(form.getAttribute('data-confirm'))) {
                event.preventDefault();
            }
        });
    });
});
