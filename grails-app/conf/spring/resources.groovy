// Place your Spring DSL code here
import org.springframework.web.cors.CorsConfiguration
import org.springframework.web.cors.UrlBasedCorsConfigurationSource
import org.springframework.web.filter.CorsFilter

beans = {
    corsFilter(CorsFilter, new UrlBasedCorsConfigurationSource().with {
        def config = new CorsConfiguration()
        config.allowedOrigins = ['http://localhost:3000', 'http://localhost:8080', 'http://localhost:19006', '*']
        config.allowedMethods = ['GET', 'POST', 'PUT', 'PATCH', 'DELETE', 'OPTIONS', 'HEAD']
        config.allowedHeaders = ['*']
        config.exposedHeaders = ['Content-Length', 'X-Total-Count', 'X-Page-Count']
        config.allowCredentials = true
        config.maxAge = 3600L
        registerCorsConfiguration('/api/**', config)
        it
    })
}
