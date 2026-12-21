package org.hadaka.config;

import org.hadaka.exceptions.AnimeNotFoundException;
import org.hadaka.web.ListAnimesController;
import org.hadaka.web.AboutController;
import org.hadaka.web.LogInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.converter.json.JacksonJsonHttpMessageConverter;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.handler.*;
import org.springframework.web.servlet.mvc.*;
import org.springframework.web.servlet.mvc.method.annotation.*;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;

@Configuration
@ComponentScan("org.hadaka")
public class WebConfig {

    @Bean
    JsonMapper jsonMapper() {
        return JsonMapper.builder()
                .findAndAddModules()
                .build();
    }

    @Bean
    JacksonJsonHttpMessageConverter jacksonJsonHttpMessageConverter(JsonMapper jsonMapper) {
        return new JacksonJsonHttpMessageConverter(jsonMapper);
    }

    // ---------- HandlerMappings: who handles this URL? ----------

    @Bean // mapping for @Controller annotated classes
    RequestMappingHandlerMapping requestMappingHandlerMapping( @Autowired LogInterceptor logInterceptor) {
        var mapping = new RequestMappingHandlerMapping();
        mapping.setOrder(0);
        mapping.setInterceptors(logInterceptor);
        return mapping;
    }


    @Bean // mapping for classes implement (Controller, HttpRequestHandler) or extend AbstractController.
    SimpleUrlHandlerMapping simpleUrlHandlerMapping(@Autowired LogInterceptor logInterceptor) {
        var mapping = new SimpleUrlHandlerMapping();        // URL table written by us
        mapping.setUrlMap(Map.of("/about", aboutController(), "/animes", listAnimesController()));
        mapping.setOrder(2);
        mapping.setInterceptors(logInterceptor);
        return mapping;
    }

    // ---------- HandlerAdapters: how do I call it? ----------

    @Bean// Adaptor for @Controller annotated classes
    RequestMappingHandlerAdapter requestMappingHandlerAdapter(
            JacksonJsonHttpMessageConverter jacksonConverter) {
        var adapter = new RequestMappingHandlerAdapter();
        adapter.setMessageConverters(List.of(
                new StringHttpMessageConverter(),
                jacksonConverter)); // JSON <-> object
        return adapter;
    }

    @Bean  // Adapter for classes implement (Controller) or extend AbstractController.
    SimpleControllerHandlerAdapter simpleControllerHandlerAdapter() {
        return new SimpleControllerHandlerAdapter();
    }

    @Bean  // Adapter for classes implement (HttpRequestHandler)
    HttpRequestHandlerAdapter httpRequestHandlerAdapter() {
        return new HttpRequestHandlerAdapter();
    }

    // ---------- Handlers that are not annotated, to be managed by IOC  ----------
    @Bean("/animes")
    ListAnimesController listAnimesController() { return new ListAnimesController(); }

    @Bean
    AboutController aboutController() { return new AboutController(); }

    // ---------- ViewResolver: view name -> View ----------
    @Bean
    ViewResolver viewResolver() {
        return new InternalResourceViewResolver("/views/", ".jsp");
    }

    // ------------ Interceptor Registeration ------------//
//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//        registry.addInterceptor(new LogInterceptor());
//    }


}
