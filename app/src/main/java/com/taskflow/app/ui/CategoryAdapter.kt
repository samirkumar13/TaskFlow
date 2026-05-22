package com.taskflow.app.ui

import android.animation.ValueAnimator
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.ImageButton
import android.widget.TextView
import androidx.lifecycle.LifecycleOwner
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.taskflow.app.R
import com.taskflow.app.data.TaskCategory

class CategoryAdapter(
    private val categories: List<TaskCategory>,
    private val viewModel: TaskViewModel,
    private val lifecycleOwner: LifecycleOwner,
    private val onCategorySelected: (TaskCategory) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    private val expandedStates = mutableMapOf<TaskCategory, Boolean>().apply {
        categories.forEach { put(it, true) } // All expanded by default
    }

    private var selectedCategory: TaskCategory = TaskCategory.TODAY

    inner class CategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val categoryHeader: View = itemView.findViewById(R.id.categoryHeader)
        val categoryName: TextView = itemView.findViewById(R.id.categoryName)
        val badge: TextView = itemView.findViewById(R.id.categoryBadge)
        val tasksRecyclerView: RecyclerView = itemView.findViewById(R.id.tasksRecyclerView)
        val expandArrow: View = itemView.findViewById(R.id.expandArrow)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]
        val isExpanded = expandedStates[category] ?: true

        holder.categoryName.text = category.displayName

        // Highlight selected category
        val isSelected = (category == selectedCategory)
        if (isSelected) {
            holder.categoryName.setTextColor(holder.itemView.context.getColor(R.color.accent_blue))
        } else {
            holder.categoryName.setTextColor(holder.itemView.context.getColor(R.color.text_primary))
        }

        // Set up inner RecyclerView for tasks
        val taskAdapter = TaskAdapter(
            onToggleComplete = { task -> viewModel.toggleComplete(task) },
            onDeleteTask = { task -> viewModel.deleteTask(task) }
        )
        holder.tasksRecyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = taskAdapter
            isNestedScrollingEnabled = false
        }

        // Observe tasks for this category
        viewModel.getTasksByCategory(category).observe(lifecycleOwner) { tasks ->
            taskAdapter.submitList(tasks)
        }

        // Observe badge count
        viewModel.getActiveCount(category).observe(lifecycleOwner) { count ->
            if (count > 0) {
                holder.badge.visibility = View.VISIBLE
                holder.badge.text = count.toString()
            } else {
                holder.badge.visibility = View.GONE
            }
        }

        // Expand/collapse
        holder.tasksRecyclerView.visibility = if (isExpanded) View.VISIBLE else View.GONE
        holder.tasksRecyclerView.alpha = if (isExpanded) 1f else 0f
        holder.expandArrow.rotation = if (isExpanded) 0f else -90f

        holder.categoryHeader.setOnClickListener {
            // Update selected category in adapter
            selectedCategory = category
            onCategorySelected(category)
            
            // Update text colors directly for all visible categories
            val parent = holder.itemView.parent as? RecyclerView
            if (parent != null) {
                for (i in 0 until parent.childCount) {
                    val child = parent.getChildAt(i)
                    val childViewHolder = parent.getChildViewHolder(child) as? CategoryAdapter.CategoryViewHolder
                    if (childViewHolder != null) {
                        val pos = childViewHolder.bindingAdapterPosition
                        if (pos != RecyclerView.NO_POSITION) {
                            val childCategory = categories[pos]
                            val isSel = (childCategory == selectedCategory)
                            childViewHolder.categoryName.setTextColor(
                                child.context.getColor(if (isSel) R.color.accent_blue else R.color.text_primary)
                            )
                        }
                    }
                }
            }

            val expanding = !(expandedStates[category] ?: true)
            expandedStates[category] = expanding

            // Animate arrow
            holder.expandArrow.animate()
                .rotation(if (expanding) 0f else -90f)
                .setDuration(200)
                .setInterpolator(AccelerateDecelerateInterpolator())
                .start()

            // Animate expand/collapse
            if (expanding) {
                holder.tasksRecyclerView.visibility = View.VISIBLE
                holder.tasksRecyclerView.alpha = 0f
                holder.tasksRecyclerView.animate()
                    .alpha(1f)
                    .setDuration(250)
                    .start()
            } else {
                holder.tasksRecyclerView.animate()
                    .alpha(0f)
                    .setDuration(200)
                    .withEndAction {
                        holder.tasksRecyclerView.visibility = View.GONE
                    }
                    .start()
            }
        }
    }

    override fun getItemCount(): Int = categories.size
}
