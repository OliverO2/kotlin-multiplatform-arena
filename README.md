### Project Structure

```
- base
  |
  +-- dependent1
  |
  +-- dependent2
```

#### Running individual tests

* `./gradlew :base:test --tests "com.example.BaseTestSuiteA↘middle↘t-middle 1" --rerun-tasks`

* `./gradlew :dependent1:test --tests "com.example.Dependent1BaseTestSuiteA↘middle↘t-middle 1" --rerun-tasks`
* `./gradlew :dependent1:test --tests "com.example.Dependent1TestSuite↘middle↘t-middle 1" --rerun-tasks`

* `./gradlew :dependent2:test --tests "com.example.Dependent2BaseTestSuiteA↘middle↘t-middle 1" --rerun-tasks`
* `./gradlew :dependent2:test --tests "com.example.Dependent2TestSuite↘middle↘t-middle 1" --rerun-tasks`

Instead of the separator `↘`, you can use `|`, or a custom separator defined by a prefix to the pattern, like so:

* `./gradlew :dependent2:test --tests ";com.example.Dependent2TestSuite;middle;t-middle 1" --rerun-tasks`

The wildcard `*` matches any substring in the test element path.

* `./gradlew :dependent2:test --tests "*t-middle 1" --rerun-tasks`
