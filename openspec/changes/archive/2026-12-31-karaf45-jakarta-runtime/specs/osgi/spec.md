## MODIFIED Requirements

### Requirement: Application configuration OSGi component SHALL be generated per access point actor
One OSGi application config component SHALL be generated for each access point actor, wrapping the corresponding implementation. The component SHALL register the implementation as an OSGi service of type `jakarta.ws.rs.core.Application`.

#### Scenario: Application config OSGi component
- **GIVEN** an access point actor `AdminActor` in the PSM model
- **WHEN** code generation runs
- **THEN** an application config component class is generated with `Component` suffix
- **THEN** `namedElementOsgiApplicationPath()` provides the correct application path
- **THEN** `namedElementOsgiApplicationName()` provides the component name

#### Scenario: Service type of the application
- **WHEN** the generated application config component is activated
- **THEN** it registers the application as a `jakarta.ws.rs.core.Application` service
