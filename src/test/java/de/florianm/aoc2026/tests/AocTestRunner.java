package de.florianm.aoc2026.tests;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;
import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.engine.discovery.DiscoverySelectors;
import org.junit.platform.launcher.Launcher;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.TagFilter;
import org.junit.platform.launcher.TestExecutionListener;
import org.junit.platform.launcher.TestIdentifier;
import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder;
import org.junit.platform.launcher.core.LauncherFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.fail;

public class AocTestRunner {
	@TestFactory
	Stream<DynamicTest> runTestsForToday() {
		LocalDate now = LocalDate.now();
		String tag = String.format("day%02d", now.getDayOfMonth());
		System.out.println(tag);

		LauncherDiscoveryRequest request = LauncherDiscoveryRequestBuilder.request()
				.selectors(DiscoverySelectors.selectPackage("de.florianm.aoc2026"))
				.filters(TagFilter.includeTags(tag))
				.build();

		List<DynamicTest> dynamicTests = new ArrayList<>();
		Launcher launcher = LauncherFactory.create();

		// Listen to each test execution and convert it into an IntelliJ UI node
		launcher.registerTestExecutionListeners(new TestExecutionListener() {
			@Override
			public void executionFinished(TestIdentifier identifier, TestExecutionResult result) {
				if (identifier.isTest()) {
					dynamicTests.add(DynamicTest.dynamicTest(identifier.getDisplayName(), () -> {
						if (result.getStatus() == TestExecutionResult.Status.FAILED) {
							Throwable error = result.getThrowable().orElse(new AssertionError("Test failed"));
							fail(error); // Propagates the exact stack trace to IntelliJ's UI
						}
					}));
				}
			}
		});

		launcher.execute(request);
		return dynamicTests.stream();
	}
}
