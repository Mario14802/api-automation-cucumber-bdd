package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import context.ScenarioContext;

public class Hooks {

    private final ScenarioContext context;

    public Hooks(ScenarioContext context) {
        this.context = context;
    }

    @Before
    public void beforeScenario() {
        System.out.println("Starting Scenario...");
    }

    @After
    public void afterScenario() {
        System.out.println("Finished Scenario: " );
        System.out.println("Status: " );
        System.out.println("=================================");
        context.clear();
    }
}