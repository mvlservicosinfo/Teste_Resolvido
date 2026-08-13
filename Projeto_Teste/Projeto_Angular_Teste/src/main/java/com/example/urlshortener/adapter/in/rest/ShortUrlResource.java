package com.example.urlshortener.adapter.in.rest;

import com.example.urlshortener.application.port.in.CreateShortUrlUseCase;
import com.example.urlshortener.application.port.out.ShortUrlRepository;
import com.example.urlshortener.domain.model.ShortUrl;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.net.URI;
import org.springframework.stereotype.Component;

@Component
@Path("/api/short-urls")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ShortUrlResource {

    private final CreateShortUrlUseCase createShortUrlUseCase;
    private final ShortUrlRepository repository;

    public ShortUrlResource(CreateShortUrlUseCase createShortUrlUseCase,
                            ShortUrlRepository repository) {
        this.createShortUrlUseCase = createShortUrlUseCase;
        this.repository = repository;
    }

    @POST
    public Response create(CreateShortUrlRequest request) {
        if (request == null || request.getOriginalUrl() == null) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }

        ShortUrl result = createShortUrlUseCase.create(request.getOriginalUrl());
        return Response.status(Response.Status.CREATED)
                .entity(ShortUrlResponse.from(result))
                .build();
    }

    @GET
    @Path("/{code}")
    public Response redirect(@PathParam("code") String code) {
        return repository.findByCode(code)
                .map(shortUrl -> Response.seeOther(URI.create(shortUrl.getOriginalUrl())).build())
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND).build());
    }
}
