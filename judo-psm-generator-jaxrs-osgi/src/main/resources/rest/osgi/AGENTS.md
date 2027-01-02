# AGENTS.md — `judo-psm-generator-jaxrs-osgi/src/main/resources/rest/osgi`

Handlebars templates for the OSGi declarative-services components of the generated REST code: one component per REST service and one per JAX-RS application.

| File | Purpose |
| --- | --- |
| `application.config.osgi.java.hbs` | Template for the DS component of one `Application`. Mandatory references to CXF interceptors, exception mappers and exposed services. `activate` registers the impl as `jakarta.ws.rs.core.Application`. `unsetContext` clears the field but not the impl's context. `deactivate` ignores unregister exceptions. |
| `rest.service.osgi.java.hbs` | Template for the DS component of one REST service. `@Capability` names the API interface. `activate` registers the impl with the component properties, and `setDispatcher` binds the dispatcher dynamically. `unsetDispatcher` clears the field but does not unbind the impl. `deactivate` ignores unregister exceptions. |
