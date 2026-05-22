package com.taskflow.app.ui

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.taskflow.app.R
import com.taskflow.app.data.Task

class TaskAdapter(
    private val onToggleComplete: (Task) -> Unit,
    private val onDeleteTask: (Task) -> Unit
) : ListAdapter<Task, TaskAdapter.TaskViewHolder>(TaskDiffCallback()) {

    inner class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val checkbox: View = itemView.findViewById(R.id.taskCheckbox)
        val checkMark: View = itemView.findViewById(R.id.checkMark)
        val title: TextView = itemView.findViewById(R.id.taskTitle)
        val deleteBtn: ImageButton = itemView.findViewById(R.id.btnDeleteTask)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = getItem(position)

        holder.title.text = task.title

        // Completion state
        if (task.isCompleted) {
            holder.checkMark.visibility = View.VISIBLE
            holder.checkbox.setBackgroundResource(R.drawable.circle_checkbox_checked)
            holder.title.paintFlags = holder.title.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            holder.title.alpha = 0.5f
        } else {
            holder.checkMark.visibility = View.GONE
            holder.checkbox.setBackgroundResource(R.drawable.circle_checkbox_unchecked)
            holder.title.paintFlags = holder.title.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.title.alpha = 1f
        }

        // Click to toggle
        holder.checkbox.setOnClickListener {
            // Animate the check
            it.animate()
                .scaleX(0.8f)
                .scaleY(0.8f)
                .setDuration(100)
                .setInterpolator(AccelerateDecelerateInterpolator())
                .withEndAction {
                    it.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(100)
                        .start()
                }
                .start()
            onToggleComplete(task)
        }

        // Long press or delete button
        holder.deleteBtn.setOnClickListener {
            // Slide out animation
            holder.itemView.animate()
                .translationX(-holder.itemView.width.toFloat())
                .alpha(0f)
                .setDuration(250)
                .withEndAction {
                    onDeleteTask(task)
                    holder.itemView.translationX = 0f
                    holder.itemView.alpha = 1f
                }
                .start()
        }

        // Entry animation
        holder.itemView.alpha = 0f
        holder.itemView.translationY = 20f
        holder.itemView.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(300)
            .setStartDelay((position * 50).toLong())
            .start()
    }

    class TaskDiffCallback : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(oldItem: Task, newItem: Task): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Task, newItem: Task): Boolean = oldItem == newItem
    }
}
