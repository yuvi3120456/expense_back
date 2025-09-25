package com.example.resources;

import com.example.models.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.mindrot.jbcrypt.BCrypt;

// JWT generation logic would go here or in a separate service

@Path("/users")
public class UserResource {

    @PersistenceContext(unitName = "spend-savvy-pu")
    private EntityManager em;

    @POST
    @Path("/register")
    @Consumes(MediaType.APPLICATION_JSON)
    @Transactional
    public Response registerUser(User user) {
        // Hash the password before saving
        String hashedPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());
        user.setPassword(hashedPassword);
        em.persist(user);
        return Response.status(Response.Status.CREATED).entity("User registered successfully").build();
    }

    @POST
    @Path("/login")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response loginUser(User loginCredentials) {
        User user = em.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class)
                      .setParameter("email", loginCredentials.getEmail())
                      .getSingleResult();

        if (user != null && BCrypt.checkpw(loginCredentials.getPassword(), user.getPassword())) {
            // Passwords match, generate a JWT token
            // String token = generateJwtToken(user);
            // return Response.ok().entity(token).build();
            return Response.ok().entity("Login successful! (JWT generation not shown)").build();
        }

        return Response.status(Response.Status.UNAUTHORIZED).entity("Invalid credentials").build();
    }
}