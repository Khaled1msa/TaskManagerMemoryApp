package com.example.taskmanagermemoryapp;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private List<TaskEntity> taskList = new ArrayList<>();
    private final OnTaskListener listener;

    // Interface for communicating user actions back to the Activity
    public interface OnTaskListener {
        void onDeleteTask(TaskEntity task);
        void onToggleComplete(TaskEntity task, boolean isChecked);
    }

    public TaskAdapter(OnTaskListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        TaskEntity task = taskList.get(position);

        holder.textTitle.setText(task.getTitle());
        holder.textDescription.setText(task.getDescription());

        // Prevent listener firing during bind
        holder.checkBox.setOnCheckedChangeListener(null);
        holder.checkBox.setChecked(task.isCompleted());

        // Strike-through completed tasks
        if (task.isCompleted()) {
            holder.textTitle.setPaintFlags(
                holder.textTitle.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            holder.textTitle.setPaintFlags(
                holder.textTitle.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
        }

        holder.checkBox.setOnCheckedChangeListener(
                (btn, isChecked) -> listener.onToggleComplete(task, isChecked));

        holder.buttonDelete.setOnClickListener(
                v -> listener.onDeleteTask(task));
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    public void setTasks(List<TaskEntity> tasks) {
        this.taskList = tasks;
        notifyDataSetChanged();
    }

    // ViewHolder holds references to one list item's views
    static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView    textTitle;
        TextView    textDescription;
        CheckBox    checkBox;
        ImageButton buttonDelete;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            textTitle       = itemView.findViewById(R.id.textTaskTitle);
            textDescription = itemView.findViewById(R.id.textTaskDescription);
            checkBox        = itemView.findViewById(R.id.checkBoxComplete);
            buttonDelete    = itemView.findViewById(R.id.buttonDeleteTask);
        }
    }
}
