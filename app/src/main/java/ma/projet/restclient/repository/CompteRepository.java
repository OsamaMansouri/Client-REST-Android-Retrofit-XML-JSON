package ma.projet.restclient.repository;

import ma.projet.restclient.api.CompteService;
import ma.projet.restclient.entities.Compte;
import ma.projet.restclient.entities.CompteList;
import ma.projet.restclient.config.RetrofitClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Repository class for managing account data operations.
 * 
 * This class implements the Repository pattern, providing a clean abstraction
 * layer between the UI and data sources. It handles the complexity of format
 * conversion (JSON/XML) and provides a unified interface for CRUD operations.
 * 
 * The repository automatically handles the difference between JSON and XML
 * responses, converting XML CompteList to List<Compte> for consistent usage.
 * 
 * @author Educational Project
 * @version 1.0
 */
public class CompteRepository {
    /** Retrofit service interface for API calls */
    private CompteService compteService;
    
    /** Current format (JSON or XML) */
    private String format;

    /**
     * Constructs a new CompteRepository with the specified format.
     * 
     * @param converterType The format type: "JSON" or "XML"
     */
    public CompteRepository(String converterType) {
        compteService = RetrofitClient.getClient(converterType).create(CompteService.class);
        this.format = converterType;
    }

    /**
     * Retrieves all accounts from the server.
     * Handles both JSON and XML formats, converting XML CompteList to List<Compte>.
     * 
     * @param callback Callback to handle the response or failure
     */
    public void getAllCompte(Callback<List<Compte>> callback) {
        if ("JSON".equals(format)) {
            Call<List<Compte>> call = compteService.getAllCompteJson();
            call.enqueue(callback);
        } else {
            Call<CompteList> call = compteService.getAllCompteXml();
            call.enqueue(new Callback<CompteList>() {
                @Override
                public void onResponse(Call<CompteList> call, Response<CompteList> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        List<Compte> comptes = response.body().getComptes();
                        callback.onResponse(null, Response.success(comptes));
                    }
                }

                @Override
                public void onFailure(Call<CompteList> call, Throwable t) {
                }
            });
        }
    }

    /**
     * Retrieves a single account by its ID.
     * 
     * @param id The account ID
     * @param callback Callback to handle the response or failure
     */
    public void getCompteById(Long id, Callback<Compte> callback) {
        Call<Compte> call = compteService.getCompteById(id);
        call.enqueue(callback);
    }

    /**
     * Creates a new account on the server.
     * 
     * @param compte The account object to create
     * @param callback Callback to handle the response or failure
     */
    public void addCompte(Compte compte, Callback<Compte> callback) {
        Call<Compte> call = compteService.addCompte(compte);
        call.enqueue(callback);
    }

    /**
     * Updates an existing account on the server.
     * 
     * @param id The account ID to update
     * @param compte The updated account object
     * @param callback Callback to handle the response or failure
     */
    public void updateCompte(Long id, Compte compte, Callback<Compte> callback) {
        Call<Compte> call = compteService.updateCompte(id, compte);
        call.enqueue(callback);
    }

    /**
     * Deletes an account from the server.
     * 
     * @param id The account ID to delete
     * @param callback Callback to handle the response or failure
     */
    public void deleteCompte(Long id, Callback<Void> callback) {
        Call<Void> call = compteService.deleteCompte(id);
        call.enqueue(callback);
    }
}