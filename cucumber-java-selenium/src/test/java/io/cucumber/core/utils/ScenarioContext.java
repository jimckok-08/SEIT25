/**
*   Created this new java function ScenarioContext in order to help in capturing the scenario names
 *   for cucumber report enhancement
 *
 *   jkok - 12.12.2026
*/

package io.cucumber.core.utils;

import io.cucumber.java.Scenario;

public class ScenarioContext {

	public static final ThreadLocal<Scenario> currentScenario = new ThreadLocal<>();

	public static void setScenario(Scenario scenario) {
		currentScenario.set(scenario);
	}

	public static Scenario getScenario() {
		return currentScenario.get();
	}

	public static void clearScenario() {
		currentScenario.remove();
	}
}
