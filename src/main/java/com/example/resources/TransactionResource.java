package com.example.resources;

import com.example.models.Transaction;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/transactions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TransactionResource {

    @PersistenceContext(unitName = "spend-savvy-pu")
    private EntityManager em;

    @GET
    public Response getTransactionsForUser() {
        // In a real app, you'd get the user ID from the JWT security context
        int currentUserId = 1; // Placeholder
        List<Transaction> transactions = em.createQuery("SELECT t FROM Transaction t WHERE t.user.id = :userId", Transaction.class)
                                           .setParameter("userId", currentUserId)
                                           .getResultList();
        return Response.ok(transactions).build();
    }

    @POST
    @Transactional
    public Response addTransaction(Transaction transaction) {
        // Again, associate with the logged-in user
        // User currentUser = em.find(User.class, currentUserId);
        // transaction.setUser(currentUser);
        em.persist(transaction);
        return Response.status(Response.Status.CREATED).entity(transaction).build();
    }
    
    // You would add @PUT and @DELETE methods here as well...
}