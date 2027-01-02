# AGENTS.md — `judo-psm-generator-jaxrs-osgi/src/main/java/hu/blackbelt/judo/psm/generator/jackson/osgi`

Template helper for the OSGi variant of the JAX-RS generator. Gives package, class, path and application names for the generated OSGi components.

| File | Purpose |
| --- | --- |
| `JavaOsgiHelper.java` | `@TemplateHelper` class `JavaOsgiHelper` with OSGi naming helpers: `osgiPackageName()` reads the thread-local `osgiPrefix` (`equals` on a null value throws NPE), `namedElementOsgiRestFqName`, `applicationOsgiClassName` (suffix `Component`), `osgiClassName`, and `namedElementOsgiApplicationPath` and `namedElementOsgiApplicationName`, which drop `DEFAULT_TRANSFER_OBJECT_TYPES`. |
