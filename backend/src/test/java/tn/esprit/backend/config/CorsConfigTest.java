package tn.esprit.backend.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

class CorsConfigTest {

    /** Sous-classe de test pour lire la configuration enregistrée (méthode protégée). */
    static class TestRegistry extends CorsRegistry {
        Map<String, CorsConfiguration> configs() {
            return getCorsConfigurations();
        }
    }

    @Test
    void onlyDeclaredOriginIsAllowed() {
        CorsConfig config = new CorsConfig();
        ReflectionTestUtils.setField(config, "allowedOrigins", new String[] {"http://localhost:4200"});

        TestRegistry registry = new TestRegistry();
        config.addCorsMappings(registry);

        CorsConfiguration cors = registry.configs().get("/**");
        assertEquals(List.of("http://localhost:4200"), cors.getAllowedOrigins());
        assertTrue(cors.getAllowedMethods().contains("POST"));
    }
}
