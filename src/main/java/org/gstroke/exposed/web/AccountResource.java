package org.gstroke.exposed.web;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.gstroke.entity.Account;

import org.gstroke.service.AccountService;

import java.math.BigDecimal;
import java.util.List;

@Path("/accounts")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AccountResource {

    private final AccountService service;

    public AccountResource(AccountService service) {
        this.service = service;
    }

    @GET
    @Path("/{accountNumber}")
    public Account getByNumber(@PathParam("accountNumber") String accountNumber) {
        return service.getByAccountNumber(accountNumber);
    }

    @GET
    @Path("/customer/{customerId}")
    public List<Account> getByCustomer(@PathParam("customerId") Long customerId) {
        return service.getByCustomer(customerId);
    }

    @GET
    @Path("/{accountNumber}/balance/validate")
    public boolean validateBalance(
            @PathParam("accountNumber") String accountNumber,
            @QueryParam("amount") BigDecimal amount) {

        return service.hasAvailableBalance(accountNumber, amount);
    }
}