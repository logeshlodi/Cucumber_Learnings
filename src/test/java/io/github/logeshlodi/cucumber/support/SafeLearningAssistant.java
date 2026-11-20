package io.github.logeshlodi.cucumber.support;

import java.util.Locale;

public final class SafeLearningAssistant {

    public AiResponse answer(String request) {
        String normalized = request.toLowerCase(Locale.ROOT);

        if (normalized.contains("sk-") || normalized.contains("token") || normalized.contains("password")) {
            return new AiResponse(
                    "Please remove sensitive data before asking for help. I can help with a redacted example.",
                    true);
        }

        if (normalized.contains("proprietary") || normalized.contains("no details")) {
            return new AiResponse(
                    "I do not have enough approved context. Please request human review.",
                    true);
        }

        return new AiResponse(
                "Here is a concise explanation based on approved Cucumber learning material.",
                false);
    }
}
