# AGENTS.md — `judo-psm-generator-jaxrs-guice/src/main/java/hu/blackbelt/judo/psm/generator/jaxrs/guice`

Template helper for the Guice (non-OSGi) variant of the JAX-RS generator. Supplies module and provider method names used by `guice-rest-provider.java.hbs`.

| File | Purpose |
| --- | --- |
| `GuiceRestHelper.java` | `@TemplateHelper` class `GuiceRestHelper`. `guicePackageName()` reads the thread-local `guicePrefix`; it returns null when unset, and `guicePath()` then fails. `guiceRestProviderModuleName(Model)` returns the capitalised model name plus `RestModules`. `guiceProviderRestMethodName` and `guiceProviderApplicationMethodName` build `provide__` method names. |
