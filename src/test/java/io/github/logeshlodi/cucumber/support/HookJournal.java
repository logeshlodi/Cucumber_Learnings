package io.github.logeshlodi.cucumber.support;

import java.util.ArrayList;
import java.util.List;

/**
 * Scenario-scoped record of which hooks ran, so the lesson can assert hook
 * order instead of printing it. PicoContainer creates a new journal for every
 * scenario, which is why the list never leaks between scenarios.
 */
public final class HookJournal {

    private final List<String> beforeHooks = new ArrayList<>();
    private final List<String> afterHooks = new ArrayList<>();
    private int beforeSteps;
    private int afterSteps;

    public void before(String hook) {
        beforeHooks.add(hook);
    }

    public void after(String hook) {
        afterHooks.add(hook);
    }

    public void beforeStep() {
        beforeSteps++;
    }

    public void afterStep() {
        afterSteps++;
    }

    public List<String> beforeHooks() {
        return List.copyOf(beforeHooks);
    }

    public List<String> afterHooks() {
        return List.copyOf(afterHooks);
    }

    public int beforeSteps() {
        return beforeSteps;
    }

    public int afterSteps() {
        return afterSteps;
    }
}
