package com.zaftips.zaftips.i18n;

import java.util.Locale;

public record SupportedLocale(String code, Locale locale) {

    public static final SupportedLocale EN = new SupportedLocale("en", Locale.ENGLISH);
    public static final SupportedLocale DE = new SupportedLocale("de", Locale.GERMAN);
    public static final SupportedLocale AM = new SupportedLocale("am", Locale.forLanguageTag("am"));

    public static SupportedLocale fromCode(String code) {
        if (code == null) {
            return EN;
        }
        return switch (code.trim().toLowerCase(Locale.ROOT)) {
            case "de" -> DE;
            case "am" -> AM;
            default -> EN;
        };
    }
}