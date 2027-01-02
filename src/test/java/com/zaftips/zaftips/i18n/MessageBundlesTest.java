package com.zaftips.zaftips.i18n;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;

import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;

class MessageBundlesTest {

    private ReloadableResourceBundleMessageSource messageSource;

    @BeforeEach
    void setUp() {
        messageSource = new ReloadableResourceBundleMessageSource();
        messageSource.setBasename("classpath:messages");
        messageSource.setDefaultEncoding(StandardCharsets.UTF_8.name());
        messageSource.setFallbackToSystemLocale(false);
    }

    @Test
    void resolvesEnglishGermanAndAmharicMessages() {
        assertThat(messageSource.getMessage("nav.courses", null, SupportedLocale.EN.locale()))
                .isEqualTo("Courses");
        assertThat(messageSource.getMessage("nav.courses", null, SupportedLocale.DE.locale()))
                .isEqualTo("Kurse");
        assertThat(messageSource.getMessage("nav.courses", null, SupportedLocale.AM.locale()))
                .isEqualTo("ትምህርቶች");
    }

    @Test
    void resolvesAppNameInAmharicUtf8() {
        assertThat(messageSource.getMessage("app.name", null, SupportedLocale.AM.locale()))
                .isEqualTo("ዛፍቲፕስ");
    }
}