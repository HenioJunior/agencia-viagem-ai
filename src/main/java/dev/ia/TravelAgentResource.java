package dev.ia;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/chat")
public class TravelAgentResource {

    private final TravelAgentAssistant travelAgentAssistant;

    public TravelAgentResource(TravelAgentAssistant travelAgentAssistant) {
        this.travelAgentAssistant = travelAgentAssistant;
    }

    @POST
    @Consumes(MediaType.TEXT_PLAIN)
    @Produces(MediaType.TEXT_PLAIN)
    public String chat(@QueryParam("message") String message) {
        return travelAgentAssistant.chat(message);
    }
}
