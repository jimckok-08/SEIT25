/**
*   Created this new java function ScenarioContext in order to help in capturing the scenario names
 *   for cucumber report enhancement
 *
 *   jkok - 12.12.2026
*/

package io.cucumber.core.utils;

import io.cucumber.java.Scenario;

import java.util.ArrayList;
import java.util.List;

public class ScenarioContext {

	public static final ThreadLocal<Scenario> currentScenario = new ThreadLocal<>();
	public static final ThreadLocal<List<String>> failures = ThreadLocal.withInitial(ArrayList::new);

	public static void setScenario(Scenario scenario) {
		currentScenario.set(scenario);
		failures.get().clear();
	}

	public static Scenario getScenario() {
		return currentScenario.get();
	}

	public static void log(String message) {
		String formattedMessage = "[INFO] " + message;
		System.out.println(formattedMessage);

		if (currentScenario.get() != null) {
			currentScenario.get().log(formattedMessage);
		}
	}

	public static void logPass(String message) {
		String formattedMessage = "[PASS] " + message;
		System.out.println(formattedMessage);

		if (currentScenario.get() != null) {
			currentScenario.get().log(formattedMessage);
		}
	}

	public static void logFail(String message) {
		String formattedMessage = "[FAIL] " + message;
		System.err.println(formattedMessage);

		if (currentScenario.get() != null) {
			currentScenario.get().log(formattedMessage);
		}
		failures.get().add(message);
	}

	public static void clearScenario() {
		currentScenario.remove();
		failures.remove();
	}

	public static void verifyAll() {
		List<String> stepFailures = failures.get();

		if (!stepFailures.isEmpty()) {
			String summary = "Step failed with " + stepFailures.size() + " error(s):\n - "
					+ String.join("\n - ", stepFailures);
			stepFailures.clear(); // Resets for the next step
			throw new AssertionError(summary);
		}
	}
}
