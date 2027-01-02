# AGENTS.md — `judo-psm-generator-jaxrs-api/src/main/resources/rest/api`

Handlebars templates that generate the Java API of the JAX-RS generator: the REST service interface and its operation methods, the request, response and range DTOs, the query customizer, enums, the `Error` and `Detail` types and the application config interface.

| File | Purpose |
| --- | --- |
| `application.config.java.hbs` | Template for the application config interface. Emits `OpenAPIDefinition` with one `Server` per actor and an OIDC `SecuritySchemes` block; both only under `generateOpenApiAnnotations`, and the block also needs an actor type with a realm. The interface declares `getProperties()` and `setContext(Object)`. |
| `detail.java.hbs` | Template for the interface `Detail` with `getFeature()`. Only the API package is a template variable; the file has no header fragment. |
| `dtoForCreateRequest.java.hbs` | Template for `*CreateRequest` DTOs: getter and setter pairs for embedded or mapped relations and for non-request attributes. Mapped entities get `__referenceId`. Attribute accessor bodies end with a stray `};`. |
| `dtoForQueryCustomizer.java.hbs` | Template for query customizer classes: getter and setter pairs for non-association relations and for attributes that are not query, default-value or data-property attributes. The javadoc links the target by `classFqName`. |
| `dtoForRangeRequest.java.hbs` | Template for `*RangeRequest` DTOs: getter and setter pairs for all relations and all attributes, with no filter on attribute kind. Schema names are emitted only under `generateOpenApiAnnotations`. |
| `dtoForRequest.java.hbs` | Template for `*Request` DTOs: non-association relations, non-request attributes and, for mapped entities, `__identifier`, `__signedIdentifier` and `__referenceId`. `toMap()` puts non-null attributes (not query, default-value or data-property ones) and unwraps optionals with `orElse(null)`. |
| `dtoForResponse.java.hbs` | Template for `*Response` DTOs: mapped entities get `__deleteable`, `__updateable`, `__entityType`, `__identifier`, `__signedIdentifier`, `__version` and `__referenceId`. In the relation loop the OpenAPI Schema name uses `attribute.name`, which is not defined there. |
| `enum.java.hbs` | Template for enums implementing `hu.blackbelt.judo.sdk.Enumeration`. Constants carry ordinal and name; `getByOrdinal(Integer)` switches on the ordinal and throws IllegalArgumentException for null or unknown values. `getFqName()` appends `#` and the constant name. |
| `error.java.hbs` | Template for the `Error` interface (`getCode`, `getLevel`, `getLocation`, `getDetails`) in the API default package. The name shadows `java.lang.Error` for classes in that package. |
| `rest.service.constants.fragment.hbs` | Fragment that emits `ERROR_400_MESSAGES` under `generateOpenApiAnnotations`: one concatenated string of the 22 HTTP 400 messages. "Null item is not supported." appears twice, and "requered" is misspelt. |
| `rest.service.java.hbs` | Template for the REST service interface: `@jakarta.ws.rs.Path` on `/`, the `__bindDispatcher` and `__unbindDispatcher` declarations, and one operation fragment per operation. |
| `rest.service.operation.fragment.hbs` | Fragment for one operation method: GET when stateless without input, else POST with Consumes json. Carries `@JudoOperation` with the ASM FQ name, OpenAPI responses 200, 204, 400, 401, 403, 404, 422 and 500, and `X-Judo-*` header parameters. Export operations produce octet-stream. |
