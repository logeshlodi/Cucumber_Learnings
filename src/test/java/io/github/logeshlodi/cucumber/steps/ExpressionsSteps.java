package io.github.logeshlodi.cucumber.steps;

import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.logeshlodi.cucumber.support.Learner;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Cucumber Expressions lesson.
 *
 * <ul>
 *   <li>{@code {int}}, {@code {double}}, {@code {word}} and {@code {string}} are built-in parameter types.</li>
 *   <li>{@code laptop(s)} is optional text: it matches "laptop" and "laptops".</li>
 *   <li>{@code has/have} is alternative text: either word matches.</li>
 *   <li>{@code {learner}} is a custom type declared with {@code @ParameterType}.</li>
 * </ul>
 */
public class ExpressionsSteps {

    private int practiceExercises;
    private Learner learner;
    private String currentModule;
    private int laptops;
    private double cgpa;
    private String favouriteLanguage;

    @ParameterType("[A-Z][a-z]+")
    public Learner learner(String name) {
        return new Learner(name);
    }

    @Given("I have {int} practice exercises")
    public void iHavePracticeExercises(int exercises) {
        practiceExercises = exercises;
    }

    @When("I complete {int} practice exercise")
    public void iCompletePracticeExercise(int completed) {
        practiceExercises -= completed;
    }

    @Then("I have {int} practice exercises left")
    public void iHavePracticeExercisesLeft(int expectedExercises) {
        assertEquals(expectedExercises, practiceExercises);
    }

    @Given("learner {learner} starts the {string} module")
    public void learnerStartsTheModule(Learner learner, String module) {
        this.learner = learner;
        this.currentModule = module;
    }

    @Then("the learner name is {string}")
    public void theLearnerNameIs(String name) {
        assertEquals(name, learner.name());
    }

    @Then("the current module is {string}")
    public void theCurrentModuleIs(String module) {
        assertEquals(module, currentModule);
    }

    @Given("I own {int} laptop(s)")
    public void iOwnLaptops(int count) {
        laptops += count;
    }

    @Given("my CGPA is {double}")
    public void myCgpaIs(double value) {
        cgpa = value;
        assertEquals(7.5, cgpa, 0.0001);
    }

    @Given("my favourite language is {word}")
    public void myFavouriteLanguageIs(String language) {
        favouriteLanguage = language;
        assertEquals("Java", favouriteLanguage);
    }

    @Then("{string} is elder to {string} and {string}")
    public void isElderTo(String elder, String first, String second) {
        List<String> siblings = List.of(elder, first, second);
        assertEquals(3, siblings.size());
        assertTrue(siblings.stream().noneMatch(String::isBlank));
    }

    @Then("I own {int} laptops in total")
    public void iOwnLaptopsInTotal(int expected) {
        assertEquals(expected, laptops);
    }

    @Then("the shelf has/have {int} device(s)")
    public void theShelfHasDevices(int expected) {
        assertEquals(expected, laptops);
    }
}
