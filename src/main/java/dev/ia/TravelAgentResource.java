package dev.ia;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

@Path("/chat")
public class TravelAgentResource {

    private final TravelAgentAssistant travelAgentAssistant;
    private final PackageExpert expert;

    public TravelAgentResource(TravelAgentAssistant travelAgentAssistant, PackageExpert expert) {
        this.travelAgentAssistant = travelAgentAssistant;
        this.expert = expert;
    }

//    @POST
//    @Consumes(MediaType.TEXT_PLAIN)
//    @Produces(MediaType.TEXT_PLAIN)
//    public String chat(@QueryParam("message") String message) {
//        return travelAgentAssistant.chat(message);
//    }

    @POST
    @Consumes(MediaType.TEXT_PLAIN)
    @Produces(MediaType.TEXT_PLAIN)
    public String ask(String question) {

        return expert.chat("session-123", question);
    }
}
