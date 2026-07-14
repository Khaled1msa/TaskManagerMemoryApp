package com.example.taskmanagermemoryapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ScoreAdapter extends RecyclerView.Adapter<ScoreAdapter.ScoreViewHolder> {

    private List<ScoreEntity> scoreList = new ArrayList<>();
    private final OnScoreDeleteListener listener;

    public interface OnScoreDeleteListener {
        void onDeleteScore(ScoreEntity score);
    }

    public ScoreAdapter(OnScoreDeleteListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ScoreViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_score, parent, false);
        return new ScoreViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ScoreViewHolder holder, int position) {
        ScoreEntity score = scoreList.get(position);
        holder.textRank.setText("#" + (position + 1));
        holder.textPlayerName.setText(score.getPlayerName());
        holder.textMoves.setText(score.getMoves() + " moves");
        holder.textDate.setText(score.getDate());
        holder.buttonDelete.setOnClickListener(v -> listener.onDeleteScore(score));
    }

    @Override
    public int getItemCount() {
        return scoreList.size();
    }

    public void setScores(List<ScoreEntity> scores) {
        this.scoreList = scores;
        notifyDataSetChanged();
    }

    static class ScoreViewHolder extends RecyclerView.ViewHolder {
        TextView textRank, textPlayerName, textMoves, textDate;
        Button   buttonDelete;

        public ScoreViewHolder(@NonNull View itemView) {
            super(itemView);
            textRank       = itemView.findViewById(R.id.textRank);
            textPlayerName = itemView.findViewById(R.id.textPlayerName);
            textMoves      = itemView.findViewById(R.id.textScoreMoves);
            textDate       = itemView.findViewById(R.id.textScoreDate);
            buttonDelete   = itemView.findViewById(R.id.buttonDeleteScore);
        }
    }
}
