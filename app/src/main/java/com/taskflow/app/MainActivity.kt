package com.taskflow.app

import android.app.TimePickerDialog
import android.os.Bundle
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.taskflow.app.data.TaskCategory
import com.taskflow.app.databinding.ActivityMainBinding
import com.taskflow.app.ui.CategoryAdapter
import com.taskflow.app.ui.TaskViewModel
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: TaskViewModel
    private var activeCategory: TaskCategory = TaskCategory.TODAY

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[TaskViewModel::class.java]

        setupCategoryList()
        setupBottomBar()
        animateEntrance()
    }

    private fun setupCategoryList() {
        val categories = TaskCategory.values().toList()
        val adapter = CategoryAdapter(
            categories = categories,
            viewModel = viewModel,
            lifecycleOwner = this,
            onCategorySelected = { category ->
                activeCategory = category
                binding.quickAddInput.hint = "Add task to ${category.displayName}..."
            }
        )

        binding.categoriesRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            this.adapter = adapter
            isNestedScrollingEnabled = true
        }
    }

    private fun setupBottomBar() {
        binding.quickAddInput.hint = "Add task to ${activeCategory.displayName}..."
        binding.quickAddInput.setOnEditorActionListener { textView, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                val text = textView.text.toString().trim()
                if (text.isNotEmpty()) {
                    viewModel.addTask(text, activeCategory)
                    textView.text = ""
                    hideKeyboard()

                    // Flash feedback
                    binding.quickAddContainer.animate()
                        .scaleX(0.97f)
                        .scaleY(0.97f)
                        .setDuration(80)
                        .withEndAction {
                            binding.quickAddContainer.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .setDuration(80)
                                .start()
                        }
                        .start()
                }
                true
            } else false
        }
    }

    private fun animateEntrance() {
        binding.toolbar.alpha = 0f
        binding.toolbar.translationY = -30f
        binding.categoriesRecyclerView.alpha = 0f
        binding.categoriesRecyclerView.translationY = 40f
        binding.bottomBar.alpha = 0f
        binding.bottomBar.translationY = 60f

        binding.toolbar.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(400)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .start()

        binding.categoriesRecyclerView.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(500)
            .setStartDelay(100)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .start()

        binding.bottomBar.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(400)
            .setStartDelay(200)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .start()
    }

    private fun hideKeyboard() {
        val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        currentFocus?.let { imm.hideSoftInputFromWindow(it.windowToken, 0) }
    }
}
