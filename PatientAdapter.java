package com.example.app;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class PatientAdapter extends RecyclerView.Adapter<PatientAdapter.PatientViewHolder> {
    private Context context;
    private List<Patient> patientList;

    public PatientAdapter(Context context, List<Patient> patientList) {
        this.context = context;
        this.patientList = patientList;
    }

    @NonNull
    @Override
    public PatientViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(context).inflate(R.layout.item_patient, parent, false);
        return new PatientViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull PatientViewHolder holder, int position) {
        Patient patient = patientList.get(position);

        holder.tvPatientId.setText("Patient ID: " + patient.getPatientId());
        holder.tvUsername.setText("Name: " + patient.getUsername());
        holder.tvAge.setText("Age: " + patient.getAge());
        holder.tvReasonForAdmit.setText("Reason: " + patient.getReasonForAdmit());
        holder.tvAddress.setText("Address: " + patient.getAddress());
        holder.tvGender.setText("Gender: " + patient.getGender());
        holder.tvHeight.setText("Height: " + patient.getHeight());
        holder.tvWeight.setText("Weight: " + patient.getWeight());

        if (patient.getPatientImage() != null && !patient.getPatientImage().isEmpty()) {
            Glide.with(context)
                    .load(patient.getPatientImage())
                    .into(holder.ivPatientImage);
        }
    }

    @Override
    public int getItemCount() {
        return patientList.size();
    }

    public void updateList(List<Patient> newPatientList) {
        patientList = newPatientList;
        notifyDataSetChanged();
    }

    public static class PatientViewHolder extends RecyclerView.ViewHolder {
        TextView tvPatientId, tvUsername, tvAge, tvReasonForAdmit, tvAddress, tvGender, tvHeight, tvWeight;
        ImageView ivPatientImage;

        public PatientViewHolder(View itemView) {
            super(itemView);
            tvPatientId = itemView.findViewById(R.id.tvPatientId);
            tvUsername = itemView.findViewById(R.id.tvUsername);
            tvAge = itemView.findViewById(R.id.tvAge);
            tvReasonForAdmit = itemView.findViewById(R.id.tvReasonForAdmit);
            tvAddress = itemView.findViewById(R.id.tvAddress);
            tvGender = itemView.findViewById(R.id.tvGender);
            tvHeight = itemView.findViewById(R.id.tvHeight);
            tvWeight = itemView.findViewById(R.id.tvWeight);
            ivPatientImage = itemView.findViewById(R.id.ivPatientImage);
        }
    }
}
