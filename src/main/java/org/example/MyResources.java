package org.example;

import javax.ws.rs.GET;
import javax.ws.rs.Path;

@Path("/test")
public class MyResources {


    @GET
    public String hello()
    {
        return "welcome";
    }
}
