package io.github.logeshlodi.cucumber.steps;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.DocStringType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.github.logeshlodi.cucumber.support.LessonMetadata;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class DocumentationSteps {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private LessonMetadata lessonMetadata;

    @DocStringType
    public LessonMetadata lessonMetadata(String json) throws JsonProcessingException {
        return objectMapper.readValue(json, LessonMetadata.class);
    }

    @Given("the lesson metadata:")
    public void theLessonMetadata(LessonMetadata metadata) {
        lessonMetadata = metadata;
    }

    @Then("the lesson title is {string}")
    public void theLessonTitleIs(String title) {
        assertEquals(title, lessonMetadata.title());
    }

    @Then("the lesson outcome is {string}")
    public void theLessonOutcomeIs(String outcome) {
        assertNotNull(lessonMetadata.outcome());
        assertEquals(outcome, lessonMetadata.outcome());
    }
}
