# AGENTS.md — `judo-psm-generator-jaxrs-test/src/test/java/hu/blackbelt/judo/generator/psm/jaxrs/test`

JUnit tests for generated JAX-RS code. Run against the generated `actiongrouptest` implementations, with a dispatcher and `UriInfo` stubbed by `java.lang.reflect.Proxy`.

| File | Purpose |
| --- | --- |
| `CacheControlTest.java` | `getOperationForbidsCaching` expects `no-store` on GET metadata. `cacheControlOfTheOperationWins` keeps `max-age=60` from the operation. `otherHeadersOfTheOperationAreKept` keeps `X-Test`. `postOperationIsUnchanged` expects no Cache-Control on POST. Uses `GodImpl`. Javadoc references JNG-6484. |
| `ExportTest.java` | `streamOfTheExporterIsSentWithoutAFile` checks that the dispatcher's `stream` becomes the response entity, with `application/octet-stream` and `attachment;filename=`. It does not check the file system, though the javadoc (JNG-6550) requires that no file is written. |
| `SerializationTest.java` | Jackson `Optional` round trip for `CreatureRequest` with `Jdk8Module`. An unset name serialises to `{}`, an empty Optional to `{"name":null}`, and a value to its string. Deserialisation checks the same three cases. |
