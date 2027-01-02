package com.zaftips.zaftips.i18n;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import static org.assertj.core.api.Assertions.assertThat;

class SupportedLocaleTest {

    @ParameterizedTest
    @CsvSource({
            "en, en",
            "EN, en",
            "de, de",
            " DE , de",
            "am, am",
            "Am, am",
            "fr, en",
            "unknown, en"
    })
    void fromCodeResolvesSupportedLocalesWithEnglishFallback(String input, String expectedCode) {
        SupportedLocale result = SupportedLocale.fromCode(input);
        assertThat(result.code()).isEqualTo(expectedCode);
    }

    @ParameterizedTest
    @NullAndEmptySource
    void fromCodeDefaultsToEnglishForNullOrBlank(String input) {
        assertThat(SupportedLocale.fromCode(input)).isEqualTo(SupportedLocale.EN);
    }

    @Test
    void amharicLocaleUsesLanguageTagAm() {
        assertThat(SupportedLocale.AM.locale().getLanguage()).isEqualTo("am");
    }
}