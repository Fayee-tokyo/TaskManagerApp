package com.example.taskmanagerapp.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.fragment.app.Fragment
import com.example.taskmanagerapp.R
import com.example.taskmanagerapp.TaskDatabaseHelper
import com.google.android.material.floatingactionbutton.FloatingActionButton

class TaskListFragment : Fragment() {

    private lateinit var db: TaskDatabaseHelper
    private lateinit var listView: ListView
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_task_list, container, false)

        db = TaskDatabaseHelper(requireContext())
        listView = view.findViewById(R.id.task_list)

        loadTasks()

        val fab: FloatingActionButton = view.findViewById(R.id.fab_add)
        fab.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AddTaskFragment())
                .addToBackStack(null)
                .commit()
        }

        return view
    }

    private fun loadTasks() {
        val tasks = db.getAllTasks()
        val taskTitles = tasks.map { it.title }
        adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, taskTitles)
        listView.adapter = adapter
    }
}
