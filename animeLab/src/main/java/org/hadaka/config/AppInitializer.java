package org.hadaka.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

/** Replaces web.xml: creates the DispatcherServlet and its context. */
public class AppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {
    protected Class<?>[] getRootConfigClasses() { return null; }
    protected Class<?>[] getServletConfigClasses() { return new Class<?>[]{ WebConfig.class }; }
    protected String[] getServletMappings() { return new String[]{ "/" }; }

    // use our subclass so every step is printed
//    @Override
//    protected DispatcherServlet createDispatcherServlet(WebApplicationContext context) {
//        return new TracingDispatcherServlet(context);
//    }
}
