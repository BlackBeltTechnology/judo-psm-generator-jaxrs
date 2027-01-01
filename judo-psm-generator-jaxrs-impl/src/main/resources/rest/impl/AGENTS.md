# AGENTS.md — `judo-psm-generator-jaxrs-impl/src/main/resources/rest/impl`

Handlebars templates for the generated REST implementation: the application class, the service implementation and the shared request-parameter utilities.

| File | Purpose |
| --- | --- |
| `application.config.impl.java.hbs` | Template for the impl `Application` subclass. It holds a `TreeMap` of properties, one field and `set_<variable>` setter per exposed type, `getSingletons()`, and `setContext`, which stores the context under `context`. The field declaration calls `namedElementApiRestFqName` without its argument, unlike the setter. |
| `rest.service.impl.java.hbs` | Template for the impl class of a REST service. Per operation it returns 503 when no dispatcher is bound, copies query, header and mask parameters, calls `callOperation` and maps the result to an export stream, 204 or 200. GET operations get `no-store` unless the operation sets Cache-Control. Header parameters overwrite query parameters with the same key. |
| `rest.utils.java.hbs` | Template for `RestUtils` in the model's REST package. `parseHeaderRequestParams` splits on `&` and `=` and URL-decodes keys and values, throwing IllegalArgumentException on decode errors. `parseRequestParams(UriInfo)` keeps the first value of each query parameter. |
