package cloud.retail.platform.gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.Map;

/**
 * Temporary health check controller for Step 2 verification.
 * Actuator provides /actuator/health, but this gives us a simple test endpoint.
 */
@RestController
public class HealthController {

    @GetMapping("/")
    public Mono<Map<String, String>> root() {
        return Mono.just(Map.of(
            "service", "gateway-service",
            "status", "UP",
            "message", "Gateway is running"
        ));
    }
}

