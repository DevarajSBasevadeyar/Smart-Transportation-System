package com.college.smarttransport.ui.admin.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.college.smarttransport.R
import com.college.smarttransport.data.models.AlertType
import com.college.smarttransport.data.models.OperationAlert
import com.college.smarttransport.databinding.ItemAlertBinding
import java.text.SimpleDateFormat
import java.util.*

class AlertsAdapter(
    private val onAlertClick: (OperationAlert) -> Unit
) : RecyclerView.Adapter<AlertsAdapter.AlertViewHolder>() {

    private var alerts = listOf<OperationAlert>()

    fun updateAlerts(newAlerts: List<OperationAlert>) {
        alerts = newAlerts
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AlertViewHolder {
        val binding = ItemAlertBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AlertViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AlertViewHolder, position: Int) {
        holder.bind(alerts[position])
    }

    override fun getItemCount(): Int = alerts.size

    inner class AlertViewHolder(private val binding: ItemAlertBinding) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(alert: OperationAlert) {
            binding.apply {
                textViewBusNumber.text = "Bus ${alert.busNo}"
                textViewAlertType.text = getAlertTypeDisplayName(alert.type)
                textViewDetails.text = alert.details
                textViewTimestamp.text = formatTimestamp(alert.timestamp)
                
                // Set alert type color
                val color = when (alert.type) {
                    AlertType.OVERSPEEDING -> ContextCompat.getColor(root.context, R.color.red_alert)
                    AlertType.ROUTE_DEVIATION -> ContextCompat.getColor(root.context, R.color.yellow_warning)
                    AlertType.PROLONGED_STOP -> ContextCompat.getColor(root.context, R.color.accent_orange)
                }
                
                cardView.strokeColor = color
                textViewAlertType.setTextColor(color)
                
                root.setOnClickListener {
                    onAlertClick(alert)
                }
            }
        }
        
        private fun getAlertTypeDisplayName(type: AlertType): String {
            return when (type) {
                AlertType.OVERSPEEDING -> "Overspeeding"
                AlertType.ROUTE_DEVIATION -> "Route Deviation"
                AlertType.PROLONGED_STOP -> "Prolonged Stop"
            }
        }
        
        private fun formatTimestamp(timestamp: Long): String {
            val date = Date(timestamp)
            val format = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
            return format.format(date)
        }
    }
}