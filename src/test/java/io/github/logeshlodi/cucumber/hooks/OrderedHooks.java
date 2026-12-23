package io.github.logeshlodi.cucumber.hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.BeforeStep;
import io.github.logeshlodi.cucumber.support.HookJournal;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Every hook kind Cucumber-JVM offers, limited to the {@code @hook-order}
 * lesson with tag expressions so other lessons are not affected.
 *
 * <p>Order rules: {@code @Before} runs lowest {@code order} first (default
 * 10000); {@code @After} runs highest {@code order} first. {@code @BeforeAll}
 * and {@code @AfterAll} must be static and cannot take a tag expression,
 * because they run once, outside any scenario.
 */
public class OrderedHooks {

    private static final AtomicInteger BEFORE_ALL_RUNS = new AtomicInteger();

    private final HookJournal journal;

    public OrderedHooks(HookJournal journal) {
        this.journal = journal;
    }

    public static int beforeAllRuns() {
        return BEFORE_ALL_RUNS.get();
    }

    @BeforeAll
    public static void beforeAll() {
        BEFORE_ALL_RUNS.incrementAndGet();
    }

    @AfterAll
    public static void afterAll() {
        // A real suite stops a shared server, container or browser pool here.
    }

    @Before(value = "@hook-order", order = 0)
    public void openTestDataStore() {
        journal.before("open the test data store");
    }

    @Before(value = "@hook-order", order = 10)
    public void signInTestUser() {
        journal.before("sign in the test user");
    }

    @Before("@hook-order and @first")
    public void onlyForFirst() {
        journal.before("only for @first");
    }

    @Before("@hook-order and (@second or @third)")
    public void forSecondOrThird() {
        journal.before("for @second or @third");
    }

    @Before(value = "@hook-order and @third and not @wip", order = 20000)
    public void forThirdAndNotWip() {
        journal.before("for @third and not @wip");
    }

    @BeforeStep("@hook-order")
    public void beforeEveryStep() {
        journal.beforeStep();
    }

    @AfterStep("@hook-order")
    public void afterEveryStep() {
        journal.afterStep();
    }

    @After(value = "@hook-order", order = 10)
    public void signOutTestUser() {
        journal.after("sign out the test user");
    }

    /**
     * Runs after {@link #signOutTestUser()} because lower order runs later
     * for After hooks. Failing here fails the scenario, which is how the
     * lesson proves the reverse order instead of just describing it.
     */
    @After(value = "@hook-order", order = 0)
    public void closeTestDataStore() {
        journal.after("close the test data store");
        if (!journal.afterHooks().equals(List.of("sign out the test user", "close the test data store"))) {
            throw new IllegalStateException("After hooks ran out of order: " + journal.afterHooks());
        }
    }
}
