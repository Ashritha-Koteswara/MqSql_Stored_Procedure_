package org.example;

import io.dropwizard.Application;
import io.dropwizard.setup.Bootstrap;
import io.dropwizard.setup.Environment;

import javax.ws.rs.ext.ExceptionMapper;

public class MyApplication  extends Application<MyConfiguration> {

    public static void main(String[] args)  throws Exception{
        new MyApplication().run(args);

    }
   public void initialize (
        Bootstrap<MyConfiguration> bootstrap)
   {
    }
    @Override
    public void run(MyConfiguration configuration, Environment environment) throws Exception {
 environment.jersey().register(new MyResources());
        environment.jersey().register(new StudentResource());
        environment.jersey().register(new StudentExceptionMapper());
        environment.healthChecks().register("Student_health", new StudentHealthCheck());
    }
}
