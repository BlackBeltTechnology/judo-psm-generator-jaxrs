## Tasks for judo-psm-generator-jaxrs

Part of feature: **karaf45-jakarta-runtime**

# judo-psm-generator-jaxrs (rank 6)

Change `karaf45-jakarta-runtime`. Build and test on JDK 21.

- [x] Apply findings F11 of `findings.md` of `karaf45-jakarta-spike` (archived in the superproject). `patches/judo-psm-generator-jaxrs.patch` there shows the way; it is not production code
- [x] Run `python openspec/changes/karaf45-jakarta-runtime/convert-jakarta.py <module>` from the superproject, in a commit of its own (design D2, D3). Script run, 9 files changed, `--check` finds nothing. Not committed on its own: the orchestrator commits
- [x] Tests need a Jakarta `RuntimeDelegate`: 4 of 6 fail without CXF 4 on the test classpath. CXF 4.2.5 comes with `cxf-jaxrs-application-manager`, no own dependency needed
- [x] Fix what is not mechanical: `Import-Package` ranges, SCR descriptors, library versions, changed APIs. Test module only: duplicate REST API dependency removed, `swagger-jaxrs2` replaced by `swagger-jaxrs2-jakarta`. The bundle plugin computes the `Import-Package` ranges
- [x] Convert `*.hbs` templates and expected test output. There is no expected test output in this module: the tests compile and run the generated code
- [x] Set `<revision>` in `pom.xml` from 1.0.0 to 2.0.0, keep a `-SNAPSHOT` suffix if there is one (design D5)
- [x] The module build passes, with the command from the agent prompt

