/*
 * Simple Service - Genel arayüz etkileşimleri
 *
 * - Mobil navigasyon menüsü aç/kapat (erişilebilir aria-expanded yönetimi + Escape desteği)
 * - Flash bildirim kartlarını kapatma
 * - Kod blokları için panoya kopyalama düğmeleri
 */
document.addEventListener('DOMContentLoaded', function () {
    'use strict';

    // Mobil menü düğmesi
    var menuToggle = document.getElementById('mobileMenuToggle');
    var mobileMenu = document.getElementById('mobileMenu');
    var iconOpen = document.getElementById('mobileMenuIconOpen');
    var iconClose = document.getElementById('mobileMenuIconClose');

    function setMenuOpen(isOpen) {
        if (!menuToggle || !mobileMenu) {
            return;
        }
        menuToggle.setAttribute('aria-expanded', isOpen ? 'true' : 'false');
        mobileMenu.classList.toggle('hidden', !isOpen);
        if (iconOpen && iconClose) {
            iconOpen.classList.toggle('hidden', isOpen);
            iconClose.classList.toggle('hidden', !isOpen);
        }
    }

    if (menuToggle && mobileMenu) {
        menuToggle.addEventListener('click', function () {
            var currentlyOpen = menuToggle.getAttribute('aria-expanded') === 'true';
            setMenuOpen(!currentlyOpen);
        });

        mobileMenu.querySelectorAll('a').forEach(function (link) {
            link.addEventListener('click', function () {
                setMenuOpen(false);
            });
        });

        document.addEventListener('keydown', function (event) {
            if (event.key === 'Escape' && menuToggle.getAttribute('aria-expanded') === 'true') {
                setMenuOpen(false);
                menuToggle.focus();
            }
        });
    }

    // Flash mesaj kapatma düğmeleri
    document.querySelectorAll('[data-dismiss-alert]').forEach(function (btn) {
        btn.addEventListener('click', function () {
            var alertBox = btn.closest('[data-alert-box]');
            if (alertBox) {
                alertBox.remove();
            }
        });
    });

    // Kod kopyalama düğmeleri (REST API örnekleri)
    document.querySelectorAll('[data-copy-target]').forEach(function (btn) {
        btn.addEventListener('click', function () {
            var targetId = btn.getAttribute('data-copy-target');
            var source = targetId ? document.getElementById(targetId) : null;
            if (!source || !navigator.clipboard) {
                return;
            }
            var text = source.textContent || '';
            var labelEl = btn.querySelector('[data-copy-label]');
            navigator.clipboard.writeText(text.trim()).then(function () {
                if (labelEl) {
                    var original = labelEl.textContent;
                    labelEl.textContent = 'Kopyalandı';
                    window.setTimeout(function () {
                        labelEl.textContent = original;
                    }, 1800);
                }
            }).catch(function () {
                // Pano erişimi reddedilirse sessizce geç
            });
        });
    });
});
