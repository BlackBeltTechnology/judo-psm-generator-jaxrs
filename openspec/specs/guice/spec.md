# guice Specification

## Purpose
Generates a Guice module that provides the REST services and applications of a model without OSGi. See JNG-6510.

## Requirements

### Requirement: One Guice module SHALL be generated per model
A class `<ModelName>RestModules` SHALL be generated in the package of the template parameter `guicePrefix`. It SHALL provide each REST service as a singleton and add one Jakarta REST `Application` per access point actor to `Set<jakarta.ws.rs.core.Application>`.

#### Scenario: Model with two actors
- **GIVEN** a model with two access point actors
- **WHEN** `Set<jakarta.ws.rs.core.Application>` is injected
- **THEN** it SHALL contain the application of each actor with its REST services set

#### Scenario: Module not listed
- **GIVEN** a build that does not list `judo-psm-generator-jaxrs-guice` in `uris`
- **WHEN** the generator runs
- **THEN** no Guice module SHALL be generated
