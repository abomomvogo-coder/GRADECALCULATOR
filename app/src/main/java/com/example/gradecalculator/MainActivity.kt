package com.example.gradecalculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

class MainActivity : AppCompatActivity() {

    private lateinit var btnImport: Button
    private lateinit var btnCalculate: Button
    private lateinit var btnExportExcel: Button
    private lateinit var btnExportPdf: Button
    private lateinit var tvFileName: TextView
    private lateinit var tvAdmis: TextView
    private lateinit var tvRecales: TextView
    private lateinit var tvMoyenne: TextView
    private lateinit var recyclerView: RecyclerView
    private var results: List<Result> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnImport      = findViewById(R.id.btnImport)
        btnCalculate   = findViewById(R.id.btnCalculate)
        btnExportExcel = findViewById(R.id.btnExportExcel)
        btnExportPdf   = findViewById(R.id.btnExportPdf)
        tvFileName     = findViewById(R.id.tvFileName)
        tvAdmis        = findViewById(R.id.tvAdmis)
        tvRecales      = findViewById(R.id.tvRecales)
        tvMoyenne      = findViewById(R.id.tvMoyenne)
        recyclerView   = findViewById(R.id.recyclerView)

        recyclerView.layoutManager = LinearLayoutManager(this)

        btnImport.setOnClickListener {
            tvFileName.text = "fichier_notes.xlsx"
            btnCalculate.isEnabled = true
            Toast.makeText(this, "Fichier importé !", Toast.LENGTH_SHORT).show()
        }

        btnCalculate.setOnClickListener {
            val students = listOf(
                Student(1, "Alice",   listOf(14.0, 16.0, 12.0)),
                Student(2, "Bob",     listOf(8.0,  9.0,  7.0)),
                Student(3, "Charlie", listOf(11.0, 13.0, 15.0)),
                Student(4, "Diana",   listOf(5.0,  6.0,  4.0)),
                Student(5, "Eric",    listOf(18.0, 17.0, 19.0))
            )
            results = processStudents(students) { calculateAverage(it) }
            val admis   = results.getAdmis()
            val recales = results.getRecales()
            val moyenne = results.map { it.average }.average()
            tvAdmis.text   = "Admis: ${admis.size}"
            tvRecales.text = "Recalés: ${recales.size}"
            tvMoyenne.text = "Moy: ${moyenne.toFormattedString()}"
            recyclerView.adapter = ResultAdapter(results)
            btnExportExcel.isEnabled = true
            btnExportPdf.isEnabled   = true
        }

        btnExportPdf.setOnClickListener {
            Toast.makeText(this, "Export PDF !", Toast.LENGTH_SHORT).show()
        }

        btnExportExcel.setOnClickListener {
            Toast.makeText(this, "Export Excel !", Toast.LENGTH_SHORT).show()
        }
    }
}

class ResultAdapter(
    private val results: List<Result>
) : RecyclerView.Adapter<ResultAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName   : TextView = view.findViewById(R.id.tvName)
        val tvAverage: TextView = view.findViewById(R.id.tvAverage)
        val tvMention: TextView = view.findViewById(R.id.tvMention)
        val tvStatus : TextView = view.findViewById(R.id.tvStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_result, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val result = results[position]
        holder.tvName.text    = result.student.name
        holder.tvAverage.text = result.average.toFormattedString()
        holder.tvMention.text = result.mention
        holder.tvStatus.text  = result.status
    }

    override fun getItemCount() = results.size
}
