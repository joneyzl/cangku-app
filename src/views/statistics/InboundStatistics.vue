<template>
  <div class="inbound-statistics-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>入库统计</span>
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
            <span>入库趋势图</span>
          </template>
          <div id="inboundTrendChart" style="width: 100%; height: 400px;"></div>
        </el-card>
        <el-card class="chart-card">
          <template #header>
            <span>入库物料分布</span>
          </template>
          <div id="inboundMaterialChart" style="width: 100%; height: 400px;"></div>
        </el-card>
      </div>
      <el-card class="data-card">
        <template #header>
          <span>入库数据详情</span>
        </template>
        <el-table :data="inboundDataList" style="width: 100%">
          <el-table-column prop="date" label="日期" width="120"></el-table-column>
          <el-table-column prop="orderNo" label="入库单号"></el-table-column>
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
  name: 'InboundStatistics',
  data() {
    return {
      searchForm: {
        startDate: '',
        endDate: ''
      },
      inboundDataList: [],
      inboundTrendChart: null,
      inboundMaterialChart: null,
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
    async getInboundData() {
      try {
        const response = await statisticsApi.getInboundStatistics({
          startDate: this.searchForm.startDate,
          endDate: this.searchForm.endDate
        })
        if (response.code === 200) {
          this.inboundDataList = response.data.list || []
          this.chartData = response.data.chart || {
            trend: {
              dates: [],
              quantities: [],
              amounts: []
            },
            material: []
          }
        } else {
          this.$message.error('获取入库统计数据失败')
        }
      } catch (error) {
        console.error('获取入库统计数据失败', error)
        this.$message.error('获取入库统计数据失败')
      }
    },
    handleSearch() {
      this.getInboundData()
      this.$nextTick(() => {
        this.initCharts()
      })
    },
    resetForm() {
      this.searchForm = {
        startDate: '',
        endDate: ''
      }
      this.getInboundData()
      this.$nextTick(() => {
        this.initCharts()
      })
    },
    initCharts() {
      this.initInboundTrendChart()
      this.initInboundMaterialChart()
    },
    initInboundTrendChart() {
      if (this.inboundTrendChart) {
        this.inboundTrendChart.dispose()
      }
      this.inboundTrendChart = echarts.init(document.getElementById('inboundTrendChart'))
      const option = {
        title: {
          text: '入库趋势'
        },
        tooltip: {
          trigger: 'axis'
        },
        legend: {
          data: ['入库数量', '入库金额']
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
            name: '入库数量',
            type: 'line',
            data: this.chartData.trend.quantities.length > 0 ? this.chartData.trend.quantities : [100, 50, 500, 100, 200, 300, 400]
          },
          {
            name: '入库金额',
            type: 'line',
            data: this.chartData.trend.amounts.length > 0 ? this.chartData.trend.amounts : [10, 10, 25, 100, 50, 75, 120]
          }
        ]
      }
      this.inboundTrendChart.setOption(option)
    },
    initInboundMaterialChart() {
      if (this.inboundMaterialChart) {
        this.inboundMaterialChart.dispose()
      }
      this.inboundMaterialChart = echarts.init(document.getElementById('inboundMaterialChart'))
      const option = {
        title: {
          text: '入库物料分布'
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
            name: '入库数量',
            type: 'pie',
            radius: '50%',
            data: this.chartData.material.length > 0 ? this.chartData.material : [
              { value: 100, name: '电阻' },
              { value: 50, name: '电容' },
              { value: 500, name: '螺丝' },
              { value: 100, name: '包装盒' }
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
      this.inboundMaterialChart.setOption(option)
    }
  },
  mounted() {
    this.getInboundData()
    this.$nextTick(() => {
      this.initCharts()
    })
  },
  beforeUnmount() {
    if (this.inboundTrendChart) {
      this.inboundTrendChart.dispose()
    }
    if (this.inboundMaterialChart) {
      this.inboundMaterialChart.dispose()
    }
  }
}
</script>

<style scoped>
.inbound-statistics-container {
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