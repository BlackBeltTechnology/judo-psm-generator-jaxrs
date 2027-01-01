# AGENTS.md — `judo-psm-generator-jaxrs-common/src/main/resources`

Shared generator resources of the JAX-RS generator: the header fragment every generated file includes, and the template registry file.

| File | Purpose |
| --- | --- |
| `fragment.header.hbs` | Header partial for most generated files (not the Detail, Error, RestUtils, CreateRequest or RangeRequest templates): generated-class banner, `factoryExpression`, `pathExpression` and `name` of `template`, base URL under `isDebugPrint`, and the `isGeneratePayloadValidator` and `isGenerateOptionalTypes` flags. |
| `psm-jaxrs.yaml` | Registry file with one key, `templates:`, and no entries, so it lists no templates. |
