/*
 * Tailwind CSS (Play CDN) yapılandırması
 *
 * Bu dosya Tailwind CDN script'inden SONRA yüklenmelidir.
 * Not: Play CDN eğitim/prototip içindir. Production'da Tailwind CLI ile
 * derlenmiş bir CSS dosyası kullanılması önerilir.
 */
tailwind.config = {
    theme: {
        extend: {
            fontFamily: {
                sans: ['Inter', 'ui-sans-serif', 'system-ui', '-apple-system', 'Segoe UI', 'sans-serif'],
                mono: ['JetBrains Mono', 'ui-monospace', 'SFMono-Regular', 'Menlo', 'Consolas', 'monospace']
            },
            colors: {
                surface: {
                    950: '#090d16',
                    900: '#0f1624',
                    850: '#131c2e',
                    800: '#182235',
                    700: '#24314a'
                }
            },
            boxShadow: {
                'glow-indigo': '0 0 0 1px rgba(99, 102, 241, 0.25), 0 12px 32px -12px rgba(99, 102, 241, 0.35)',
                'card-dark': '0 1px 0 0 rgba(255, 255, 255, 0.04) inset, 0 12px 32px -16px rgba(0, 0, 0, 0.65)'
            }
        }
    }
};
