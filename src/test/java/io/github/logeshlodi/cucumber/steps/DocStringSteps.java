package io.github.logeshlodi.cucumber.steps;

import io.cucumber.java.DocStringType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.logeshlodi.cucumber.support.ReleaseNote;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class DocStringSteps {

    private final List<String> notes = new ArrayList<>();
    private ReleaseNote latest;
    private Exception rejection;

    /**
     * Converts """xml Doc Strings into a ReleaseNote.
     *
     * <p>The parser refuses DOCTYPE declarations. That blocks XML External
     * Entity (XXE) attacks, where a crafted document reads local files. Test
     * code parses untrusted input too, so it deserves the same care as
     * production code (OWASP XXE Prevention Cheat Sheet).
     */
    @DocStringType(contentType = "xml")
    public ReleaseNote releaseNote(String xml) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        factory.setXIncludeAware(false);
        factory.setExpandEntityReferences(false);

        Document document = factory.newDocumentBuilder().parse(new InputSource(new StringReader(xml)));
        String title = document.getElementsByTagName("title").item(0).getTextContent().trim();
        int lines = Integer.parseInt(document.getElementsByTagName("lines").item(0).getTextContent().trim());
        return new ReleaseNote(title, lines);
    }

    @Given("the release notes are empty")
    public void theReleaseNotesAreEmpty() {
        notes.clear();
        latest = null;
        rejection = null;
    }

    /** No content type, so the Doc String arrives as a plain String. */
    @When("I add these release notes:")
    public void iAddTheseReleaseNotes(String text) {
        notes.addAll(text.lines().toList());
    }

    @Then("the release notes have {int} lines")
    public void theReleaseNotesHaveLines(int count) {
        assertEquals(count, notes.size());
    }

    @When("I add this release note:")
    public void iAddThisReleaseNote(ReleaseNote note) {
        latest = note;
    }

    @Then("the latest note is {string} with {int} line(s)")
    public void theLatestNoteIs(String title, int lines) {
        assertEquals(new ReleaseNote(title, lines), latest);
    }

    /**
     * Takes the raw text and calls the converter itself, so the scenario can
     * check the error instead of failing during conversion.
     */
    @When("I try to add this release note:")
    public void iTryToAddThisReleaseNote(String xml) {
        try {
            latest = releaseNote(xml);
        } catch (Exception exception) {
            rejection = exception;
        }
    }

    @Then("the release note is rejected")
    public void theReleaseNoteIsRejected() {
        assertNotNull(rejection, "Expected the DOCTYPE to be refused");
        assertInstanceOf(org.xml.sax.SAXParseException.class, rejection);
    }
}
