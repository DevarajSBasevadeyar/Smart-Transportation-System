# EXCEL CHARTS GUIDE
## Create Test Result Charts and Performance Graphs

**Time**: 20-30 minutes for all charts

---

## Figure 6.3: Unit Testing Results Bar Chart

### Step 1: Create Data Table
Open Excel and create this table:

| Function | Tests Passed | Tests Failed |
|----------|--------------|--------------|
| Speed Calculation | 5 | 0 |
| Authentication | 5 | 0 |
| RBAC | 3 | 0 |
| Alert Threshold | 5 | 0 |
| GPS Parsing | 4 | 0 |
| JSON Formatting | 3 | 0 |

### Step 2: Create Chart
1. Select all data (including headers)
2. Insert → Charts → Bar Chart
3. Choose "Clustered Bar"

### Step 3: Format Chart
1. Chart Title: "Unit Testing Results"
2. X-axis: "Number of Tests"
3. Y-axis: "Function Name"
4. Colors: Green for Passed, Red for Failed

### Step 4: Export
1. Right-click chart
2. Save as Picture
3. Choose PNG format
4. Save as: `Figure_6_3_Unit_Test_Results.png`

---

## Figure 6.6: Performance Test Results Graph

### Step 1: Create Data Table

| Concurrent Users | Avg Latency (s) | Peak Latency (s) |
|------------------|-----------------|------------------|
| 10 | 1.8 | 2.5 |
| 25 | 2.0 | 3.0 |
| 50 | 2.3 | 3.8 |
| 75 | 2.6 | 4.2 |
| 100 | 2.8 | 4.5 |

### Step 2: Create Chart
1. Select all data
2. Insert → Charts → Line Chart
3. Choose "Line with Markers"

### Step 3: Format Chart
1. Chart Title: "Performance Test Results"
2. X-axis: "Concurrent Users"
3. Y-axis: "Latency (seconds)"
4. Add horizontal line at 5.0s (target)

### Step 4: Export
Save as: `Figure_6_6_Performance_Graph.png`

---

## Figure 6.7: Load Testing Results

### Step 1: Create Data Table

| Scenario | Avg Latency | Peak Latency | Success Rate |
|----------|-------------|--------------|--------------|
| Morning Rush | 2.1 | 3.8 | 99.2 |
| Evening Rush | 2.3 | 4.1 | 98.8 |
| Midday Usage | 1.9 | 3.2 | 99.5 |

### Step 2: Create Chart
1. Select Scenario, Avg Latency, Peak Latency
2. Insert → Charts → Column Chart
3. Choose "Clustered Column"

### Step 3: Format Chart
1. Chart Title: "Load Testing Results"
2. X-axis: "Scenario"
3. Y-axis: "Latency (seconds)"
4. Legend: Show

### Step 4: Export
Save as: `Figure_6_7_Load_Test_Results.png`

---

## Figure 6.8: Latency Breakdown Chart

### Step 1: Create Data Table

| Stage | Time (seconds) |
|-------|----------------|
| GPS Reading | 0.3 |
| ESP32 Processing | 0.0 |
| Network Transmission | 0.8 |
| Firebase Update | 0.4 |
| Client Processing | 0.7 |
| Map Update | 0.3 |

### Step 2: Create Chart
1. Select all data
2. Insert → Charts → Bar Chart
3. Choose "Stacked Bar"

### Step 3: Format Chart
1. Chart Title: "End-to-End Latency Breakdown"
2. X-axis: "Time (seconds)"
3. Y-axis: "Pipeline Stage"
4. Different color for each stage

### Step 4: Add Total
Add text box showing: "Total: 2.5 seconds"

### Step 5: Export
Save as: `Figure_6_8_Latency_Breakdown.png`

---

## Figure 6.9: Test Case Summary Pie Chart

### Step 1: Create Data Table

| Status | Count |
|--------|-------|
| Passed | 40 |
| Failed | 0 |
| Blocked | 0 |

### Step 2: Create Chart
1. Select all data
2. Insert → Charts → Pie Chart
3. Choose "Pie"

### Step 3: Format Chart
1. Chart Title: "Test Case Summary"
2. Show percentages on slices
3. Colors: Green for Passed
4. Add data labels

### Step 4: Export
Save as: `Figure_6_9_Test_Summary.png`

---

## Figure 6.26: Performance Benchmark Chart

### Step 1: Create Data Table

| Metric | Target | Achieved |
|--------|--------|----------|
| Latency | 5.0 | 2.5 |
| Uptime % | 95 | 99.2 |
| Concurrent Users | 50 | 100 |
| Data Accuracy % | 95 | 98 |
| User Satisfaction % | 70 | 85 |

### Step 2: Create Chart
1. Select all data
2. Insert → Charts → Column Chart
3. Choose "Clustered Column"

### Step 3: Format Chart
1. Chart Title: "Performance Benchmarks: Target vs Achieved"
2. X-axis: "Metric"
3. Y-axis: "Value"
4. Legend: Target (Blue), Achieved (Green)

### Step 4: Export
Save as: `Figure_6_26_Performance_Benchmarks.png`

---

## Figure 2.1: Comparison Table (as Image)

### Step 1: Create Table

| Feature | Existing System 1 | Existing System 2 | Proposed System |
|---------|-------------------|-------------------|-----------------|
| Real-time Tracking | ❌ | ✅ | ✅ |
| Hardware GPS | ❌ | ❌ | ✅ |
| Alert System | ❌ | ✅ | ✅ |
| Web Dashboard | ❌ | ❌ | ✅ |
| Role-based Access | ❌ | ✅ | ✅ |
| ETA Calculation | ❌ | ❌ | ✅ |
| Cost | Low | High | Medium |

### Step 2: Format Table
1. Bold headers
2. Color code: Green for ✅, Red for ❌
3. Borders around cells
4. Professional font (Arial or Calibri)

### Step 3: Export
1. Select table
2. Copy
3. Paste as Picture
4. Save as: `Figure_2_1_Comparison_Table.png`

---

## Network Condition Testing Chart

### Step 1: Create Data Table

| Network Type | Avg Latency (s) | Status |
|--------------|-----------------|--------|
| WiFi (Strong) | 2.2 | Excellent |
| 4G (Good) | 2.8 | Good |
| 4G (Weak) | 4.1 | Acceptable |
| 3G | 5.8 | Marginal |

### Step 2: Create Chart
1. Select Network Type and Avg Latency
2. Insert → Charts → Column Chart
3. Add horizontal line at 5.0s (target)

### Step 3: Format Chart
1. Chart Title: "Latency by Network Type"
2. Color code by status
3. Add data labels

### Step 4: Export
Save as: `Figure_6_6_Network_Latency.png`

---

## EXCEL TIPS:

### Chart Formatting:
- **Font Size**: 12-14pt for readability
- **Colors**: Use consistent color scheme
- **Gridlines**: Light gray, not too bold
- **Legend**: Position at bottom or right
- **Data Labels**: Show values on bars/lines

### Professional Look:
1. Remove chart border
2. Use subtle colors (not neon)
3. Align text properly
4. Remove unnecessary elements
5. Keep it simple and clean

### Export Settings:
- **Format**: PNG
- **Resolution**: High (300 DPI)
- **Size**: Fit to page width
- **Background**: White

---

## QUICK CHART CREATION:

### Shortcut Method:
1. Select data
2. Press **F11** (creates instant chart)
3. Format as needed
4. Export

### Copy-Paste Method:
1. Create chart in Excel
2. Copy chart (Ctrl+C)
3. Paste in PowerPoint
4. Export slide as PNG

---

## ALL CHARTS NEEDED:

✅ Unit Testing Results (Bar Chart)
✅ Performance Test Graph (Line Chart)
✅ Load Testing Results (Column Chart)
✅ Latency Breakdown (Stacked Bar)
✅ Test Summary (Pie Chart)
✅ Performance Benchmarks (Column Chart)
✅ Comparison Table (Table as Image)
✅ Network Latency (Column Chart)

**Total**: 8 charts
**Time**: 20-30 minutes

---

## SAMPLE DATA PROVIDED:

All the data tables above are ready to use!
Just copy-paste into Excel and create charts.

**You're almost done with all images!** 📊

