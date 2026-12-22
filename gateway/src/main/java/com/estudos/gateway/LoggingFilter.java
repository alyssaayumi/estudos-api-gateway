package com.estudos.gateway;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/** Filtro global: loga toda requisição que passa pelo gateway (preocupação transversal). */
@Component
public class LoggingFilter implements GlobalFilter, Ordered {

    private static final Logger log = LoggerFactory.getLogger(LoggingFilter.class);

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        var request = exchange.getRequest();
        log.info("--> {} {}", request.getMethod(), request.getURI().getPath());
        return chain.filter(exchange).then(Mono.fromRunnable(() ->
                log.info("<-- {} {}", exchange.getResponse().getStatusCode(), request.getURI().getPath())));
    }

    @Override
    public int getOrder() {
        return -2;
    }
}
