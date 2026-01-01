package ma.projet.restclient.api;

import ma.projet.restclient.entities.Compte;
import ma.projet.restclient.entities.CompteList;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

/**
 * Retrofit service interface defining all REST API endpoints for account management.
 * 
 * This interface uses Retrofit annotations to map HTTP methods and paths to Java methods.
 * It supports both JSON and XML formats through different endpoints and Accept headers.
 * 
 * Base URL: http://10.0.2.2:8082/
 * 
 * @author Educational Project
 * @version 1.0
 */
public interface CompteService {
    /**
     * Retrieves all accounts from the server in JSON format.
     * 
     * @return Call object containing a list of Compte objects
     */
    @GET("banque/comptes")
    @Headers("Accept: application/json")
    Call<List<Compte>> getAllCompteJson();

    /**
     * Retrieves all accounts from the server in XML format.
     * Returns a CompteList wrapper because XML lists require a root element.
     * 
     * @return Call object containing a CompteList wrapper
     */
    @GET("banque/comptes")
    @Headers("Accept: application/xml")
    Call<CompteList> getAllCompteXml();

    /**
     * Retrieves a single account by its ID.
     * 
     * @param id The unique identifier of the account
     * @return Call object containing a single Compte object
     */
    @GET("banque/comptes/{id}")
    Call<Compte> getCompteById(@Path("id") Long id);

    /**
     * Creates a new account on the server.
     * The account object is serialized to JSON/XML in the request body.
     * 
     * @param compte The account object to create
     * @return Call object containing the created Compte with server-generated ID
     */
    @POST("banque/comptes")
    Call<Compte> addCompte(@Body Compte compte);

    /**
     * Updates an existing account on the server.
     * The account object is serialized to JSON/XML in the request body.
     * 
     * @param id The unique identifier of the account to update
     * @param compte The updated account object
     * @return Call object containing the updated Compte
     */
    @PUT("banque/comptes/{id}")
    Call<Compte> updateCompte(@Path("id") Long id, @Body Compte compte);

    /**
     * Deletes an account from the server.
     * 
     * @param id The unique identifier of the account to delete
     * @return Call object with Void response (no body expected)
     */
    @DELETE("banque/comptes/{id}")
    Call<Void> deleteCompte(@Path("id") Long id);
}