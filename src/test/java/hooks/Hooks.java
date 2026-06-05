package hooks;

import context.ScenarioContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    private final ScenarioContext context;

    public Hooks(ScenarioContext context) {
        this.context = context;
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        System.out.println("\n=================================");
        System.out.println(" Starting Scenario: " + scenario.getName());
        System.out.println("Thread: " + Thread.currentThread().getName());
        System.out.println("Tags: " + scenario.getSourceTagNames());
        System.out.println("=================================\n");
    }

    @After
    public void afterScenario(Scenario scenario) {

        System.out.println("\n=================================");
        System.out.println(" Finished Scenario: " + scenario.getName());
        System.out.println("Status: " + scenario.getStatus());
        System.out.println("Thread: " + Thread.currentThread().getName());
        System.out.println("=================================\n");

        context.clear();
    }
}