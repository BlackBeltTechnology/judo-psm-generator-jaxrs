package hu.blackbelt.judo.generator.psm.jaxrs.test;


import hu.blackbelt.judo.dispatcher.api.Dispatcher;
import hu.blackbelt.judo.psm.generator.jaxrs.test.impl.rest.actiongrouptest.view.GalaxyImpl;
import org.junit.jupiter.api.Test;

import jakarta.ws.rs.core.MultivaluedHashMap;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.Proxy;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

/**
 * An exported file can contain personal data, so it must not be written to the disk. See change: JNG-6550.
 */
class ExportTest {

    @Test
    void streamOfTheExporterIsSentWithoutAFile() {
        final InputStream excel = new ByteArrayInputStream(new byte[]{1});
        final GalaxyImpl service = new GalaxyImpl();
        service.__bindDispatcher((Dispatcher) Proxy.newProxyInstance(ExportTest.class.getClassLoader(), new Class<?>[]{Dispatcher.class},
                (proxy, method, args) -> Map.of("output", Map.of("stream", excel, "name", "stars", "extension", "xlsx"))));

        final Response response = service._exportStars(null, null, uriInfo(), null, null, null, null, null);

        assertSame(excel, response.getEntity());
        assertEquals("application/octet-stream", response.getMediaType().toString());
        assertEquals("attachment;filename=\"stars.xlsx\"", response.getHeaderString("Content-Disposition"));
    }

    private static UriInfo uriInfo() {
        return (UriInfo) Proxy.newProxyInstance(ExportTest.class.getClassLoader(),
                new Class<?>[]{UriInfo.class}, (proxy, method, args) -> new MultivaluedHashMap<>());
    }
}
