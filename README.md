# A green build with a missing test suite

Maven can report success even when an expected test suite never runs. This Spring Boot project demonstrates the problem and shows [Exevra](https://github.com/Exevra/exevra) catching it.

The project has two JUnit suites, each with two tests. The [broken discovery branch](https://github.com/Exevra/demo-spring-boot/tree/demo/broken-test-discovery) adds a Surefire include filter that silently excludes `GreetingFormatterTest`.

| Run | Maven | Exevra |
| --- | --- | --- |
| [main](https://github.com/Exevra/demo-spring-boot/tree/main) | 4 tests pass | Passes |
| [broken test discovery](https://github.com/Exevra/demo-spring-boot/tree/demo/broken-test-discovery) | 2 tests pass, build succeeds | **Blocks** because an expected report is missing |

## Try the broken run

You need **Java 21**, **Maven**, **Node.js 22 or later**, and Bash. Clone the broken branch into a separate directory:

```sh
git clone --branch demo/broken-test-discovery \
  https://github.com/Exevra/demo-spring-boot.git demo-broken
cd demo-broken
```

Run Maven:

```sh
mvn -B clean test
```

The output ends with a successful build, even though only the controller suite ran:

```text
[INFO] Tests run: 2, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

Now run Exevra against the committed configuration and baseline:

```sh
npx --yes --package @exevra-dev/cli@0.6.1 exevra check
```

Exevra runs the configured Maven command again, then checks the fresh reports. The relevant output is:

```text
EXEVRA BLOCKED
[REPORT_MISSING] Required report was not produced: .../TEST-io.exevra.demo.GreetingFormatterTest.xml
```

The path above is shortened for readability. The command exits with status **1**, as expected for this demonstration.

## Compare with the complete run

Clone the default branch separately:

```sh
git clone https://github.com/Exevra/demo-spring-boot.git demo-complete
cd demo-complete
npx --yes --package @exevra-dev/cli@0.6.1 exevra check
```

Both suites run, Maven reports four passing tests, and Exevra prints `EXEVRA PASSED`. The baseline in `.exevra/baseline.json` records both expected suites. The configuration in `.exevra.yml` requires their JUnit XML reports.

> [!IMPORTANT]
> A baseline records the suites observed when it is created. Review the initial run and baseline before committing them. Exevra cannot identify a suite that was already missing from that first run.

## See the difference in CI

The [workflow](.github/workflows/test-execution.yml) runs Maven and Exevra in separate jobs. In this [actual broken-branch run](https://github.com/Exevra/demo-spring-boot/actions/runs/48967608345), the two jobs reached different conclusions:

| GitHub Actions job | Result | What happened |
| --- | --- | --- |
| [Maven tests](https://github.com/Exevra/demo-spring-boot/actions/runs/48967608345/job/150610868707) | **Passed** | The selected tests passed. |
| [Exevra execution check](https://github.com/Exevra/demo-spring-boot/actions/runs/48967608345/job/150610868900) | **Failed as intended** | The expected formatter suite report was missing. |

Maven evaluates the selected tests. Exevra also checks the fresh execution evidence against the reviewed baseline.

## Use Exevra in your project

Install Exevra, initialize a baseline, and review the generated configuration and reports. Then run `npx exevra check` locally and in CI.

[Get started with Exevra](https://exevra.github.io/exevra/getting-started/) · [How the GitHub Action works](https://exevra.github.io/exevra/guides/github-action/)

Exevra checks that expected test execution occurred. It does not assess test quality or prove that a change is safe.
