package com.example.accounting.feature.reports

import android.os.Bundle
import android.view.View
import com.example.accounting.core.base.BaseFragment
import com.example.accounting.feature.reports.databinding.FragmentReportsBinding
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.utils.ColorTemplate
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ReportsFragment : BaseFragment<FragmentReportsBinding>(
    FragmentReportsBinding::inflate
) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupChart()
    }

    private fun setupChart() {
        val entries = listOf(
            PieEntry(40f, "خوراک"),
            PieEntry(30f, "اجاره"),
            PieEntry(20f, "تفریح"),
            PieEntry(10f, "سایر")
        )

        val dataSet = PieDataSet(entries, "هزینه‌ها")
        dataSet.colors = ColorTemplate.MATERIAL_COLORS.toList()

        val data = PieData(dataSet)
        binding.pieChart.data = data
        binding.pieChart.invalidate()
    }
}
