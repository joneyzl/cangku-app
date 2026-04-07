<template>
  <div class="outbound-statistics-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>出库统计</span>
        </div>
      </template>
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="开始日期">
          <el-date-picker v-model="searchForm.startDate" type="date" placeholder="请选择开始日期"></el-date-picker>
        </el-form-item>
        <el-form-item label="结束日期">
          <el-date-picker v-model="searchForm.endDate" type="date" placeholder="请选择结束日期"></el-date-picker>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
      <div class="chart-container">
        <el-card class="chart-card">
          <template #header>
            <span>出库趋势图</span>
          </template>
          <div id="outboundTrendChart" style="width: 100%; height: 400px;"></div>
        </el-card>
        <el-card class="chart-card">
          <template #header>
            <span>出库物料分布</span>
          </template>
          <div id="outboundMaterialChart" style="width: 100%; height: 400px;"></div>
        </el-card>
      </div>
      <el-card class="data-card">
        <template #header>
          <span>出库数据详情</span>
        </template>
        <el-table :data="outboundDataList" style="width: 100%">
          <el-table-column prop="date" label="日期" width="120"></el-table-column>
          <el-table-column prop="orderNo" label="出库单号"></el-table-column>
          <el-table-column prop="materialName" label="物料名称"></el-table-column>
          <el-table-column prop="quantity" label="数量"></el-table-column>
          <el-table-column prop="amount" label="金额"></el-table-column>
          <el-table-column prop="warehouseName" label="仓库"></el-table-column>
        </el-table>
      </el-card>
    </el-card>
  </div>
</template>

<script>
import * as echarts from 'echarts'
import { statisticsApi } from '../../api'

export default {
  name: 'OutboundStatistics',
  data() {
    return {
      searchForm: {
        startDate: '',
        endDate: ''
      },
      outboundDataList: [],
      outboundTrendChart: null,
      outboundMaterialChart: null,
      chartData: {
        trend: {
          dates: [],
          quantities: [],
          amounts: []
        },
        material: []
      }
    }
  },
  methods: {
    async getOutboundData() {
      try {
        const response = await statisticsApi.getOutboundStatistics({
          startDate: this.searchForm.startDate,
          endDate: this.searchForm.endDate
        })
        if (response.code === 200) {
          this.outboundDataList = response.data.list || []
          this.chartData = response.data.chart || {
            trend: {
              dates: [],
              quantities: [],
              amounts: []
            },
            material: []
          }
        } else {
          this.$message.error('获取出库统计数据失败')
        }
      } catch (error) {
        console.error('获取出库统计数据失败', error)
        this.$message.error('获取出库统计数据失败')
      }
    },
    handleSearch() {
      this.getOutboundData()
      this.$nextTick(() => {
        this.initCharts()
      })
    },
    resetForm() {
      this.searchForm = {
        startDate: '',
        endDate: ''
      }
      this.getOutboundData()
      this.$nextTick(() => {
        this.initCharts()
      })
    },
    initCharts() {
      this.initOutboundTrendChart()
      this.initOutboundMaterialChart()
    },
    initOutboundTrendChart() {
      if (this.outboundTrendChart) {
        this.outboundTrendChart.dispose()
      }
      this.outboundTrendChart = echarts.init(document.getElementById('outboundTrendChart'))
      const option = {
        title: {
          text: '出库趋势'
        },
        tooltip: {
          trigger: 'axis'
        },
        legend: {
          data: ['出库数量', '出库金额']
        },
        xAxis: {
          type: 'category',
          data: this.chartData.trend.dates.length > 0 ? this.chartData.trend.dates : ['4月1日', '4月2日', '4月3日', '4月4日', '4月5日', '4月6日', '4月7日']
        },
        yAxis: {
          type: 'value'
        },
        series: [
          {
            name: '出库数量',
            type: 'line',
            data: this.chartData.trend.quantities.length > 0 ? this.chartData.trend.quantities : [50, 30, 200, 50, 100, 150, 200]
          },
          {
            name: '出库金额',
            type: 'line',
            data: this.chartData.trend.amounts.length > 0 ? this.chartData.trend.amounts : [5, 6, 10, 50, 25, 37.5, 60]
          }
        ]
      }
      this.outboundTrendChart.setOption(option)
    },
    initOutboundMaterialChart() {
      if (this.outboundMaterialChart) {
        this.outboundMaterialChart.dispose()
      }
      this.outboundMaterialChart = echarts.init(document.getElementById('outboundMaterialChart'))
      const option = {
        title: {
          text: '出库物料分布'
        },
        tooltip: {
          trigger: 'item'
        },
        legend: {
          orient: 'vertical',
          left: 'left'
        },
        series: [
          {
            name: '出库数量',
            type: 'pie',
            radius: '50%',
            data: this.chartData.material.length > 0 ? this.chartData.material : [
              { value: 50, name: '电阻' },
              { value: 30, name: '电容' },
              { value: 200, name: '螺丝' },
              { value: 50, name: '包装盒' }
            ],
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            }
          }
        ]
      }
      this.outboundMaterialChart.setOption(option)
    }
  },
  mounted() {
    this.getOutboundData()
    this.$nextTick(() => {
      this.initCharts()
    })
  },
  beforeUnmount() {
    if (this.outboundTrendChart) {
      this.outboundTrendChart.dispose()
    }
    if (this.outboundMaterialChart) {
      this.outboundMaterialChart.dispose()
    }
  }
}
</script>

<style scoped>
.outbound-statistics-container {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.search-form {
  margin-bottom: 20px;
}

.chart-container {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}

.chart-card {
  flex: 1;
}

.data-card {
  margin-top: 20px;
}
</style>