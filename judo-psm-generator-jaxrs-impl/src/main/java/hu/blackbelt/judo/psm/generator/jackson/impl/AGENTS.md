# AGENTS.md — `judo-psm-generator-jaxrs-impl/src/main/java/hu/blackbelt/judo/psm/generator/jackson/impl`

Template helper for the generated REST implementation classes. Gives package, class and variable names for the `Impl` classes of the JAX-RS generator.

| File | Purpose |
| --- | --- |
| `JavaImplHelper.java` | `@TemplateHelper` class `JavaImplHelper` with naming helpers: `implPackageName()` (throws NPE when `implPrefix` is unset: it calls `equals` on the value) and `getImplPrefixLocal()` (thread-local `implPrefix`), `namedElementImplRestFqName`, `applicationImplFqName`, `variableName`, `modelImplRestPackageName`. |
