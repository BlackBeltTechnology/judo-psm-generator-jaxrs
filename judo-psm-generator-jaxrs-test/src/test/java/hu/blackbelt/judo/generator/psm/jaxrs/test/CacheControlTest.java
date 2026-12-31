package hu.blackbelt.judo.generator.psm.jaxrs.test;

import hu.blackbelt.judo.dispatcher.api.Dispatcher;
import hu.blackbelt.judo.psm.generator.jaxrs.test.impl.rest.actiongrouptest.god.GodImpl;
import org.junit.jupiter.api.Test;

import jakarta.ws.rs.core.MultivaluedHashMap;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import java.lang.reflect.Proxy;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * GET operations of different records share one URL, so their responses must not be cached. See change: JNG-6484.
 */
class CacheControlTest {

    @Test
    void getOperationForbidsCaching() {
        assertEquals(List.of("no-store"), metadata(Map.of()).getHeaders().get("Cache-Control"));
    }

    @Test
    void cacheControlOfTheOperationWins() {
        Response response = metadata(Map.of(Dispatcher.HEADERS_KEY, Map.of("cache-control", "max-age=60")));

        assertEquals(List.of("max-age=60"), response.getHeaders().get("Cache-Control"));
    }

    @Test
    void otherHeadersOfTheOperationAreKept() {
        Response response = metadata(Map.of(Dispatcher.HEADERS_KEY, Map.of("X-Test", "1")));

        assertEquals("1", response.getHeaderString("X-Test"));
        assertEquals("no-store", response.getHeaderString("Cache-Control"));
    }

    @Test
    void postOperationIsUnchanged() {
        Response response = service(Map.of())
                ._listMatter(null, null, uriInfo(), null, null, null, Map.of());

        assertNull(response.getHeaderString("Cache-Control"));
    }

    private static Response metadata(Map<String, Object> result) {
        return service(result)._metadata(null, null, uriInfo(), null, null, null);
    }

    private static GodImpl service(Map<String, Object> result) {
        GodImpl service = new GodImpl();
        service.__bindDispatcher((Dispatcher) Proxy.newProxyInstance(CacheControlTest.class.getClassLoader(),
                new Class<?>[]{Dispatcher.class}, (proxy, method, args) -> result));
        return service;
    }

    private static UriInfo uriInfo() {
        return (UriInfo) Proxy.newProxyInstance(CacheControlTest.class.getClassLoader(),
                new Class<?>[]{UriInfo.class}, (proxy, method, args) -> new MultivaluedHashMap<>());
    }
}
