package jp.co.monocrea;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/userInfo")
public class UserInfoResource {

  @GET
  @Produces(MediaType.APPLICATION_JSON)
  public String hello() {
    return "Hello from Quarkus REST";
  }
}
