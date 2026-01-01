package ma.projet.restclient;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import ma.projet.restclient.adapter.CompteAdapter;
import ma.projet.restclient.entities.Compte;
import ma.projet.restclient.repository.CompteRepository;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Main Activity for the REST Client application.
 * 
 * This activity serves as the primary user interface for managing bank accounts
 * through REST API calls. It supports both JSON and XML data formats and provides
 * full CRUD (Create, Read, Update, Delete) operations.
 * 
 * Features:
 * - Display list of accounts in a RecyclerView
 * - Switch between JSON and XML formats dynamically
 * - Add new accounts with balance and type
 * - Update existing accounts
 * - Delete accounts with confirmation
 * 
 * @author Educational Project
 * @version 1.0
 */
public class MainActivity extends AppCompatActivity implements CompteAdapter.OnDeleteClickListener, CompteAdapter.OnUpdateClickListener {
    /** RecyclerView for displaying the list of accounts */
    private RecyclerView recyclerView;
    
    /** Adapter for managing account data in RecyclerView */
    private CompteAdapter adapter;
    
    /** RadioGroup for selecting JSON or XML format */
    private RadioGroup formatGroup;
    
    /** Floating action button for adding new accounts */
    private FloatingActionButton addbtn;

    /**
     * Initializes the activity and sets up all UI components.
     * 
     * @param savedInstanceState Previously saved instance state
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupRecyclerView();
        setupFormatSelection();
        setupAddButton();

        loadData("JSON");
    }

    /**
     * Initializes all view references from the layout.
     */
    private void initViews() {
        recyclerView = findViewById(R.id.recyclerView);
        formatGroup = findViewById(R.id.formatGroup);
        addbtn = findViewById(R.id.fabAdd);
    }

    /**
     * Configures the RecyclerView with a LinearLayoutManager and adapter.
     * Sets up vertical list layout for displaying accounts.
     */
    private void setupRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CompteAdapter(this, this);
        recyclerView.setAdapter(adapter);
    }

    /**
     * Sets up the format selection RadioGroup to switch between JSON and XML.
     * When a format is selected, data is reloaded with the new format.
     */
    private void setupFormatSelection() {
        formatGroup.setOnCheckedChangeListener((group, checkedId) -> {
            String format = checkedId == R.id.radioJson ? "JSON" : "XML";
            loadData(format);
        });
    }

    /**
     * Configures the floating action button to show the add account dialog.
     */
    private void setupAddButton() {
        addbtn.setOnClickListener(v -> showAddCompteDialog());
    }

    /**
     * Displays a dialog for adding a new account.
     * The dialog includes fields for balance and account type selection.
     */
    private void showAddCompteDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_compte, null);

        EditText etSolde = dialogView.findViewById(R.id.etSolde);
        RadioGroup typeGroup = dialogView.findViewById(R.id.typeGroup);

        builder.setView(dialogView)
                .setTitle("Ajouter un compte")
                .setPositiveButton("Ajouter", (dialog, which) -> {
                    String solde = etSolde.getText().toString();
                    String type = typeGroup.getCheckedRadioButtonId() == R.id.radioCourant
                            ? "COURANT" : "EPARGNE";

                    String formattedDate = getCurrentDateFormatted();
                    Compte compte = new Compte(null, Double.parseDouble(solde), type, formattedDate);
                    addCompte(compte);
                })
                .setNegativeButton("Annuler", null);

        AlertDialog dialog = builder.create();
        dialog.show();
    }

    /**
     * Gets the current date formatted as yyyy-MM-dd.
     * 
     * @return Formatted date string
     */
    private String getCurrentDateFormatted() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        return formatter.format(calendar.getTime());
    }

    /**
     * Adds a new account to the server using JSON format.
     * After successful addition, refreshes the account list.
     * 
     * @param compte The account object to add
     */
    private void addCompte(Compte compte) {
        CompteRepository compteRepository = new CompteRepository("JSON");
        compteRepository.addCompte(compte, new Callback<Compte>() {
            @Override
            public void onResponse(Call<Compte> call, Response<Compte> response) {
                if (response.isSuccessful()) {
                    showToast("Compte ajouté");
                    loadData("JSON");
                }
            }

            @Override
            public void onFailure(Call<Compte> call, Throwable t) {
                showToast("Erreur lors de l'ajout");
            }
        });
    }

    /**
     * Loads all accounts from the server in the specified format.
     * Updates the RecyclerView adapter with the fetched data.
     * 
     * @param format The data format to use ("JSON" or "XML")
     */
    private void loadData(String format) {
        CompteRepository compteRepository = new CompteRepository(format);
        compteRepository.getAllCompte(new Callback<List<Compte>>() {
            @Override
            public void onResponse(Call<List<Compte>> call, Response<List<Compte>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Compte> comptes = response.body();
                    runOnUiThread(() -> adapter.updateData(comptes));
                }
            }

            @Override
            public void onFailure(Call<List<Compte>> call, Throwable t) {
                showToast("Erreur: " + t.getMessage());
            }
        });
    }

    /**
     * Callback method called when the user clicks the update button on an account item.
     * 
     * @param compte The account to update
     */
    @Override
    public void onUpdateClick(Compte compte) {
        showUpdateCompteDialog(compte);
    }

    /**
     * Displays a dialog for updating an existing account.
     * Pre-fills the dialog with current account data.
     * 
     * @param compte The account to update
     */
    private void showUpdateCompteDialog(Compte compte) {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_compte, null);

        EditText etSolde = dialogView.findViewById(R.id.etSolde);
        RadioGroup typeGroup = dialogView.findViewById(R.id.typeGroup);
        etSolde.setText(String.valueOf(compte.getSolde()));
        if (compte.getType().equalsIgnoreCase("COURANT")) {
            typeGroup.check(R.id.radioCourant);
        } else if (compte.getType().equalsIgnoreCase("EPARGNE")) {
            typeGroup.check(R.id.radioEpargne);
        }

        builder.setView(dialogView)
                .setTitle("Modifier un compte")
                .setPositiveButton("Modifier", (dialog, which) -> {
                    String solde = etSolde.getText().toString();
                    String type = typeGroup.getCheckedRadioButtonId() == R.id.radioCourant
                            ? "COURANT" : "EPARGNE";
                    compte.setSolde(Double.parseDouble(solde));
                    compte.setType(type);
                    updateCompte(compte);
                })
                .setNegativeButton("Annuler", null);

        AlertDialog dialog = builder.create();
        dialog.show();
    }

    /**
     * Updates an existing account on the server using JSON format.
     * After successful update, refreshes the account list.
     * 
     * @param compte The account object with updated data
     */
    private void updateCompte(Compte compte) {
        CompteRepository compteRepository = new CompteRepository("JSON");
        compteRepository.updateCompte(compte.getId(), compte, new Callback<Compte>() {
            @Override
            public void onResponse(Call<Compte> call, Response<Compte> response) {
                if (response.isSuccessful()) {
                    showToast("Compte modifié");
                    loadData("JSON");
                }
            }

            @Override
            public void onFailure(Call<Compte> call, Throwable t) {
                showToast("Erreur lors de la modification");
            }
        });
    }

    /**
     * Callback method called when the user clicks the delete button on an account item.
     * 
     * @param compte The account to delete
     */
    @Override
    public void onDeleteClick(Compte compte) {
        showDeleteConfirmationDialog(compte);
    }

    /**
     * Shows a confirmation dialog before deleting an account.
     * 
     * @param compte The account to delete
     */
    private void showDeleteConfirmationDialog(Compte compte) {
        new AlertDialog.Builder(this)
                .setTitle("Confirmation")
                .setMessage("Voulez-vous vraiment supprimer ce compte ?")
                .setPositiveButton("Oui", (dialog, which) -> deleteCompte(compte))
                .setNegativeButton("Non", null)
                .show();
    }

    /**
     * Deletes an account from the server using JSON format.
     * After successful deletion, refreshes the account list.
     * 
     * @param compte The account to delete
     */
    private void deleteCompte(Compte compte) {
        CompteRepository compteRepository = new CompteRepository("JSON");
        compteRepository.deleteCompte(compte.getId(), new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    showToast("Compte supprimé");
                    loadData("JSON");
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                showToast("Erreur lors de la suppression");
            }
        });
    }

    /**
     * Displays a toast message on the UI thread.
     * 
     * @param message The message to display
     */
    private void showToast(String message) {
        runOnUiThread(() -> Toast.makeText(MainActivity.this, message, Toast.LENGTH_LONG).show());
    }
}