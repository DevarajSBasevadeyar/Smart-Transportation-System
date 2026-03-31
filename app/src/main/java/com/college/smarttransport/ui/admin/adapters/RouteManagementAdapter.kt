package com.college.smarttransport.ui.admin.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.college.smarttransport.data.models.Route
import com.college.smarttransport.databinding.ItemRouteManagementBinding

class RouteManagementAdapter(
    private val onEditClick: (Route) -> Unit,
    private val onDeleteClick: (Route) -> Unit
) : RecyclerView.Adapter<RouteManagementAdapter.RouteViewHolder>() {

    private var routes = listOf<Route>()

    fun updateRoutes(newRoutes: List<Route>) {
        routes = newRoutes
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RouteViewHolder {
        val binding = ItemRouteManagementBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RouteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RouteViewHolder, position: Int) {
        holder.bind(routes[position])
    }

    override fun getItemCount(): Int = routes.size

    inner class RouteViewHolder(private val binding: ItemRouteManagementBinding) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(route: Route) {
            binding.apply {
                textViewBusNumber.text = "Bus ${route.busNo}"
                textViewRoute.text = "${route.from} → ${route.to}"
                textViewTime.text = route.time
                
                btnEdit.setOnClickListener {
                    onEditClick(route)
                }
                
                btnDelete.setOnClickListener {
                    onDeleteClick(route)
                }
            }
        }
    }
}