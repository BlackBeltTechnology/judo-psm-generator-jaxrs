# AGENTS.md — `judo-psm-generator-jaxrs-guice/src/main/resources/rest/guice`

Handlebars template for the Guice module that wires the generated REST services and applications without OSGi.

| File | Purpose |
| --- | --- |
| `guice-rest-provider.java.hbs` | Template for a Guice `AbstractModule` subclass. `configure` creates the `Application` multibinder, even when the model has no actor. Per exposed service, a `@Provides` singleton binds the dispatcher into the impl. Per actor, a `@ProvidesIntoSet` application gets each exposed service through `services.getInstance`. |
