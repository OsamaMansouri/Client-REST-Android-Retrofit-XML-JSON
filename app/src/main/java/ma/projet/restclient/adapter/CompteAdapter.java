package ma.projet.restclient.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import ma.projet.restclient.R;
import ma.projet.restclient.entities.Compte;

import java.util.ArrayList;
import java.util.List;

/**
 * RecyclerView adapter for displaying a list of bank accounts.
 * 
 * This adapter binds account data to view holders and handles user interactions
 * for updating and deleting accounts. It implements the standard RecyclerView.Adapter
 * pattern for efficient list rendering.
 * 
 * Key responsibilities:
 * - Bind account data to view holders
 * - Notify RecyclerView of data changes
 * - Handle click events for update and delete actions
 * 
 * @author Educational Project
 * @version 1.0
 */
public class CompteAdapter extends RecyclerView.Adapter<CompteAdapter.CompteViewHolder> {
    /**
     * Interface for handling delete button clicks on account items.
     */
    public interface OnDeleteClickListener {
        void onDeleteClick(Compte compte);
    }
    
    /**
     * Interface for handling update button clicks on account items.
     */
    public interface OnUpdateClickListener {
        void onUpdateClick(Compte compte);
    }

    /** List of accounts to display */
    private List<Compte> comptes;
    
    /** Listener for delete actions */
    private OnDeleteClickListener onDeleteClickListener;
    
    /** Listener for update actions */
    private OnUpdateClickListener onUpdateClickListener;

    /**
     * Constructs a new CompteAdapter with click listeners.
     * 
     * @param onDeleteClickListener Listener for delete button clicks
     * @param onUpdateClickListener Listener for update button clicks
     */
    public CompteAdapter(OnDeleteClickListener onDeleteClickListener, OnUpdateClickListener onUpdateClickListener) {
        this.comptes = new ArrayList<>();
        this.onDeleteClickListener = onDeleteClickListener;
        this.onUpdateClickListener = onUpdateClickListener;
    }

    /**
     * Creates a new ViewHolder instance for account items.
     * 
     * @param parent The ViewGroup into which the new view will be added
     * @param viewType The view type of the new view
     * @return A new CompteViewHolder instance
     */
    @NonNull
    @Override
    public CompteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_compte, parent, false);
        return new CompteViewHolder(view);
    }

    /**
     * Binds account data to a ViewHolder at the specified position.
     * 
     * @param holder The ViewHolder to bind data to
     * @param position The position of the item in the list
     */
    @Override
    public void onBindViewHolder(@NonNull CompteViewHolder holder, int position) {
        Compte compte = comptes.get(position);
        holder.bind(compte);
    }

    /**
     * Returns the total number of items in the data set.
     * 
     * @return The number of accounts in the list
     */
    @Override
    public int getItemCount() {
        return comptes.size();
    }

    /**
     * Updates the adapter's data set and notifies RecyclerView of the change.
     * This method clears the existing list and adds all new accounts.
     * 
     * @param newComptes The new list of accounts to display
     */
    public void updateData(List<Compte> newComptes) {
        this.comptes.clear();
        this.comptes.addAll(newComptes);
        notifyDataSetChanged();
    }

    class CompteViewHolder extends RecyclerView.ViewHolder {
        private TextView tvId, tvSolde, tvType, tvDate;
        private View btnDelete, btnUpdate;

        public CompteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvId = itemView.findViewById(R.id.tvId);
            tvSolde = itemView.findViewById(R.id.tvSolde);
            tvType = itemView.findViewById(R.id.tvType);
            tvDate = itemView.findViewById(R.id.tvDate);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            btnUpdate = itemView.findViewById(R.id.btnEdit);
        }

        public void bind(Compte compte) {
            tvId.setText("ID: " + compte.getId());
            tvSolde.setText(String.format("Solde: %.2f", compte.getSolde()));
            tvType.setText("Type: " + compte.getType());
            tvDate.setText("Date: " + compte.getDateCreation());

            btnDelete.setOnClickListener(v -> {
                if (onDeleteClickListener != null) {
                    onDeleteClickListener.onDeleteClick(compte);
                }
            });
            btnUpdate.setOnClickListener(v -> {
                if (onUpdateClickListener != null) {
                    onUpdateClickListener.onUpdateClick(compte);
                }
            });
        }
    }
}