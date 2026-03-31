package com.college.smarttransport.ui.user.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.college.smarttransport.data.models.Route
import com.college.smarttransport.databinding.ItemBusBinding

class BusListAdapter(
    private val onBusClick: (Route) -> Unit
) : RecyclerView.Adapter<BusListAdapter.BusViewHolder>() {

    private var routes = listOf<Route>()

    fun updateRoutes(newRoutes: List<Route>) {
        routes = newRoutes
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BusViewHolder {
        val binding = ItemBusBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BusViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BusViewHolder, position: Int) {
        holder.bind(routes[position])
    }

    override fun getItemCount(): Int = routes.size

    inner class BusViewHolder(private val binding: ItemBusBinding) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(route: Route) {
            binding.apply {
                textViewBusNumber.text = "Bus ${route.busNo}"
                textViewRoute.text = "${route.from} → ${route.to}"
                textViewTime.text = route.time
                
                root.setOnClickListener {
                    onBusClick(route)
                }
            }
        }
    }
}