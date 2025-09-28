package souradippatra.Spring_Cloud_API_Gateway.gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder routeLocatorBuilder){
        return routeLocatorBuilder.routes()
                .route("food_service_route", r -> r.path("/api/food-items/**")
                        .uri("http://localhost:8081"))
                .route("seller_service_route", r -> r.path("/api/sellers/**")
                        .uri("http://localhost:8082"))
                .route("customer_service_route", r -> r.path("/api/customers/**")
                        .uri("http://localhost:8083"))
                .build();
    }

}
