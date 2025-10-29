<template>
	<div class="home_view">
		<div class="projectTitle">欢迎使用 {{projectName}}</div>
		<div class="count_list">
			<el-collapse-transition v-if="btnAuth('daxueshengxinlifenxi','首页总数')">
				<el-card v-show="countTypeList.closedaxueshengxinlifenxiCountType" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								大学生心理分析
							</div>
							<div class="card_head_right">
								<el-icon @click="countTypeClick('hiddendaxueshengxinlifenxiCountType')" class="showIcons"
									:class="countTypeList.hiddendaxueshengxinlifenxiCountType?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="countTypeClick('closedaxueshengxinlifenxiCountType')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
							
						</div>
					</template>
					<el-collapse-transition>
						<div class="count_item" v-show="countTypeList.hiddendaxueshengxinlifenxiCountType">
							<div class="count_title">大学生心理分析总数</div>
							<div class="count_num">{{daxueshengxinlifenxiCount}}</div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('zhengzhuangziceliang','首页总数')">
				<el-card v-show="countTypeList.closezhengzhuangziceliangCountType" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								症状自测量
							</div>
							<div class="card_head_right">
								<el-icon @click="countTypeClick('hiddenzhengzhuangziceliangCountType')" class="showIcons"
									:class="countTypeList.hiddenzhengzhuangziceliangCountType?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="countTypeClick('closezhengzhuangziceliangCountType')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
							
						</div>
					</template>
					<el-collapse-transition>
						<div class="count_item" v-show="countTypeList.hiddenzhengzhuangziceliangCountType">
							<div class="count_title">症状自测量总数</div>
							<div class="count_num">{{zhengzhuangziceliangCount}}</div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('jiaolvziceliang','首页总数')">
				<el-card v-show="countTypeList.closejiaolvziceliangCountType" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								焦虑自测量
							</div>
							<div class="card_head_right">
								<el-icon @click="countTypeClick('hiddenjiaolvziceliangCountType')" class="showIcons"
									:class="countTypeList.hiddenjiaolvziceliangCountType?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="countTypeClick('closejiaolvziceliangCountType')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
							
						</div>
					</template>
					<el-collapse-transition>
						<div class="count_item" v-show="countTypeList.hiddenjiaolvziceliangCountType">
							<div class="count_title">焦虑自测量总数</div>
							<div class="count_num">{{jiaolvziceliangCount}}</div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('yiyuziceliang','首页总数')">
				<el-card v-show="countTypeList.closeyiyuziceliangCountType" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								抑郁自测量
							</div>
							<div class="card_head_right">
								<el-icon @click="countTypeClick('hiddenyiyuziceliangCountType')" class="showIcons"
									:class="countTypeList.hiddenyiyuziceliangCountType?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="countTypeClick('closeyiyuziceliangCountType')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
							
						</div>
					</template>
					<el-collapse-transition>
						<div class="count_item" v-show="countTypeList.hiddenyiyuziceliangCountType">
							<div class="count_title">抑郁自测量总数</div>
							<div class="count_num">{{yiyuziceliangCount}}</div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('zhiyexingqufenxi','首页总数')">
				<el-card v-show="countTypeList.closezhiyexingqufenxiCountType" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								职业兴趣分析
							</div>
							<div class="card_head_right">
								<el-icon @click="countTypeClick('hiddenzhiyexingqufenxiCountType')" class="showIcons"
									:class="countTypeList.hiddenzhiyexingqufenxiCountType?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="countTypeClick('closezhiyexingqufenxiCountType')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
							
						</div>
					</template>
					<el-collapse-transition>
						<div class="count_item" v-show="countTypeList.hiddenzhiyexingqufenxiCountType">
							<div class="count_title">职业兴趣分析总数</div>
							<div class="count_num">{{zhiyexingqufenxiCount}}</div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
		</div>
		<div class="card_list">
			<el-collapse-transition v-if="btnAuth('daxueshengxinlifenxi','首页统计')">
				<el-card v-show="cardTypeList.closedaxueshengxinlifenxiChartType1" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								大学生心理分析
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddendaxueshengxinlifenxiChartType1')" class="showIcons"
									:class="cardTypeList.hiddendaxueshengxinlifenxiChartType1?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closedaxueshengxinlifenxiChartType1')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddendaxueshengxinlifenxiChartType1">
							<div id="daxueshengxinlifenxileixingEchart1" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('daxueshengxinlifenxi','首页统计')">
				<el-card v-show="cardTypeList.closedaxueshengxinlifenxiChartType2" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								大学生心理分析
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddendaxueshengxinlifenxiChartType2')" class="showIcons"
									:class="cardTypeList.hiddendaxueshengxinlifenxiChartType2?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closedaxueshengxinlifenxiChartType2')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddendaxueshengxinlifenxiChartType2">
							<div id="daxueshengxinlifenxifenshuEchart2" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('zhengzhuangziceliang','首页统计')">
				<el-card v-show="cardTypeList.closezhengzhuangziceliangChartType1" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								症状自测量
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenzhengzhuangziceliangChartType1')" class="showIcons"
									:class="cardTypeList.hiddenzhengzhuangziceliangChartType1?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closezhengzhuangziceliangChartType1')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenzhengzhuangziceliangChartType1">
							<div id="zhengzhuangziceliangfenshuEchart1" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('jiaolvziceliang','首页统计')">
				<el-card v-show="cardTypeList.closejiaolvziceliangChartType1" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								焦虑自测量
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenjiaolvziceliangChartType1')" class="showIcons"
									:class="cardTypeList.hiddenjiaolvziceliangChartType1?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closejiaolvziceliangChartType1')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenjiaolvziceliangChartType1">
							<div id="jiaolvziceliangfenshuEchart1" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('yiyuziceliang','首页统计')">
				<el-card v-show="cardTypeList.closeyiyuziceliangChartType1" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								抑郁自测量
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenyiyuziceliangChartType1')" class="showIcons"
									:class="cardTypeList.hiddenyiyuziceliangChartType1?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closeyiyuziceliangChartType1')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenyiyuziceliangChartType1">
							<div id="yiyuziceliangfenshuEchart1" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('zhiyexingqufenxi','首页统计')">
				<el-card v-show="cardTypeList.closezhiyexingqufenxiChartType1" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								职业兴趣分析
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenzhiyexingqufenxiChartType1')" class="showIcons"
									:class="cardTypeList.hiddenzhiyexingqufenxiChartType1?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closezhiyexingqufenxiChartType1')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenzhiyexingqufenxiChartType1">
							<div id="zhiyexingqufenxileixingEchart1" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('zhiyexingqufenxi','首页统计')">
				<el-card v-show="cardTypeList.closezhiyexingqufenxiChartType2" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								职业兴趣分析
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenzhiyexingqufenxiChartType2')" class="showIcons"
									:class="cardTypeList.hiddenzhiyexingqufenxiChartType2?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closezhiyexingqufenxiChartType2')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenzhiyexingqufenxiChartType2">
							<div id="zhiyexingqufenxifenshuEchart2" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
		</div>
	</div>
</template>

<script setup>
	import {
		inject,
		nextTick,
		ref,
		getCurrentInstance
	} from 'vue';
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const projectName = context.$project.projectName
	const countTypeList = ref({
	})
	const getCountList=()=>{
		countTypeList.value.closedaxueshengxinlifenxiCountType = true
		countTypeList.value.hiddendaxueshengxinlifenxiCountType = true
		if(btnAuth('daxueshengxinlifenxi','首页总数')){
			getdaxueshengxinlifenxiCount()
		}
		countTypeList.value.closezhengzhuangziceliangCountType = true
		countTypeList.value.hiddenzhengzhuangziceliangCountType = true
		if(btnAuth('zhengzhuangziceliang','首页总数')){
			getzhengzhuangziceliangCount()
		}
		countTypeList.value.closejiaolvziceliangCountType = true
		countTypeList.value.hiddenjiaolvziceliangCountType = true
		if(btnAuth('jiaolvziceliang','首页总数')){
			getjiaolvziceliangCount()
		}
		countTypeList.value.closeyiyuziceliangCountType = true
		countTypeList.value.hiddenyiyuziceliangCountType = true
		if(btnAuth('yiyuziceliang','首页总数')){
			getyiyuziceliangCount()
		}
		countTypeList.value.closezhiyexingqufenxiCountType = true
		countTypeList.value.hiddenzhiyexingqufenxiCountType = true
		if(btnAuth('zhiyexingqufenxi','首页总数')){
			getzhiyexingqufenxiCount()
		}
	}
	const daxueshengxinlifenxiCount = ref(0)
	const getdaxueshengxinlifenxiCount = () => {
		context?.$http({
			url:'daxueshengxinlifenxi/count',
			method: 'get'
		}).then(res=>{
			daxueshengxinlifenxiCount.value = res.data.data
		})
	}
	const zhengzhuangziceliangCount = ref(0)
	const getzhengzhuangziceliangCount = () => {
		context?.$http({
			url:'zhengzhuangziceliang/count',
			method: 'get'
		}).then(res=>{
			zhengzhuangziceliangCount.value = res.data.data
		})
	}
	const jiaolvziceliangCount = ref(0)
	const getjiaolvziceliangCount = () => {
		context?.$http({
			url:'jiaolvziceliang/count',
			method: 'get'
		}).then(res=>{
			jiaolvziceliangCount.value = res.data.data
		})
	}
	const yiyuziceliangCount = ref(0)
	const getyiyuziceliangCount = () => {
		context?.$http({
			url:'yiyuziceliang/count',
			method: 'get'
		}).then(res=>{
			yiyuziceliangCount.value = res.data.data
		})
	}
	const zhiyexingqufenxiCount = ref(0)
	const getzhiyexingqufenxiCount = () => {
		context?.$http({
			url:'zhiyexingqufenxi/count',
			method: 'get'
		}).then(res=>{
			zhiyexingqufenxiCount.value = res.data.data
		})
	}
	const countTypeClick = (e) => {
		countTypeList.value[e] = !countTypeList.value[e]
	}
	const init=()=>{
		getCountList()
		getCardList()
	}
	//权限验证
	const btnAuth = (e,a)=>{
		return context?.$toolUtil.isAuth(e,a)
	}
	let echarts = inject("echarts")
	const cardTypeClick = (e) =>{
		cardTypeList.value[e] = !cardTypeList.value[e]
		setTimeout(()=>{
			getCardList()
		},1000)
	}
	const cardTypeList = ref({
		closedaxueshengxinlifenxiChartType1: true,
		hiddendaxueshengxinlifenxiChartType1: true,
		closedaxueshengxinlifenxiChartType2: true,
		hiddendaxueshengxinlifenxiChartType2: true,
		closezhengzhuangziceliangChartType1: true,
		hiddenzhengzhuangziceliangChartType1: true,
		closejiaolvziceliangChartType1: true,
		hiddenjiaolvziceliangChartType1: true,
		closeyiyuziceliangChartType1: true,
		hiddenyiyuziceliangChartType1: true,
		closezhiyexingqufenxiChartType1: true,
		hiddenzhiyexingqufenxiChartType1: true,
		closezhiyexingqufenxiChartType2: true,
		hiddenzhiyexingqufenxiChartType2: true,
	})
	const getCardList = () => {
		if(btnAuth('daxueshengxinlifenxi','首页统计')){
			getdaxueshengxinlifenxiChart1()
		}
		if(btnAuth('daxueshengxinlifenxi','首页统计')){
			getdaxueshengxinlifenxiChart2()
		}
		if(btnAuth('zhengzhuangziceliang','首页统计')){
			getzhengzhuangziceliangChart1()
		}
		if(btnAuth('jiaolvziceliang','首页统计')){
			getjiaolvziceliangChart1()
		}
		if(btnAuth('yiyuziceliang','首页统计')){
			getyiyuziceliangChart1()
		}
		if(btnAuth('zhiyexingqufenxi','首页统计')){
			getzhiyexingqufenxiChart1()
		}
		if(btnAuth('zhiyexingqufenxi','首页统计')){
			getzhiyexingqufenxiChart2()
		}
	}
	const getdaxueshengxinlifenxiChart1 = () => {
		nextTick(()=>{
			var leixingEchart1 = echarts.init(document.getElementById("daxueshengxinlifenxileixingEchart1"),'macarons');
			context?.$http({
				url: "daxueshengxinlifenxi/group/leixing",
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].leixing);
				    yAxis.push(parseFloat((res[i].total)));
				    pArray.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].leixing
				    })
				}
				var option = {};
                option = {
                    title: {
                        text: '类型统计',
                        left: 'center'
                    },
                    legend: {
                        orient: 'vertical',
                        left: 'left'
                    },
                    tooltip: {
						trigger: 'item',
						formatter: '{b} : {c} ({d}%)'
                    },
                    series: [
                        {
                            type: 'pie',
                            radius: '55%',
                            center: ['50%', '60%'],
                            data: pArray,
                            emphasis: {
                                itemStyle: {
                                    shadowBlur: 10,
                                    shadowOffsetX: 0,
									shadowColor: 'rgba(0, 0, 0, 0.5)'
                                }
                            }
                        }
                    ]
                };
				leixingEchart1.clear()
				// 使用刚指定的配置项和数据显示图表。
				leixingEchart1.setOption(option);
				//根据窗口的大小变动图表
				leixingEchart1.resize();
			})
		})
	}
	const getdaxueshengxinlifenxiChart2 = () => {
		nextTick(()=>{
			var fenshuEchart2 = echarts.init(document.getElementById("daxueshengxinlifenxifenshuEchart2"),'macarons');
			context?.$http({
				url: `daxueshengxinlifenxi/value/ceshishijian/fenshu`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].ceshishijian);
				    yAxis.push(parseFloat((res[i].total)));
				    pArray.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].ceshishijian
				    })
				}
				var option = {};
				option = {
				    title: {
				        text: '分数分析',
				        left: 'center'
				    },
				    tooltip: {
				      trigger: 'item',
				      formatter: '{b} : {c}'
				    },
				    xAxis: {
				        type: 'category',
				        boundaryGap: false,
				        data: xAxis
				    },
				    yAxis: {
				        type: 'value'
				    },
				    series: [{
				        data: yAxis,
				        type: 'line',
                    }]
                };
				// 使用刚指定的配置项和数据显示图表。
				fenshuEchart2.clear()
				fenshuEchart2.setOption(option);
				//根据窗口的大小变动图表
				fenshuEchart2.resize();
			})
		})
	}
	const getzhengzhuangziceliangChart1 = () => {
		nextTick(()=>{
			var fenshuEchart1 = echarts.init(document.getElementById("zhengzhuangziceliangfenshuEchart1"),'macarons');
			context?.$http({
				url: `zhengzhuangziceliang/value/ceshishijian/fenshu`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].ceshishijian);
				    yAxis.push(parseFloat((res[i].total)));
				    pArray.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].ceshishijian
				    })
				}
				var option = {};
				option = {
				    title: {
				        text: '症状自测量',
				        left: 'center'
				    },
				    tooltip: {
				      trigger: 'item',
				      formatter: '{b} : {c}'
				    },
				    xAxis: {
				        type: 'category',
				        boundaryGap: false,
				        data: xAxis
				    },
				    yAxis: {
				        type: 'value'
				    },
				    series: [{
				        data: yAxis,
				        type: 'line',
                    }]
                };
				fenshuEchart1.clear()
				// 使用刚指定的配置项和数据显示图表。
				fenshuEchart1.setOption(option);
				//根据窗口的大小变动图表
				fenshuEchart1.resize();
			})
		})
	}
	const getjiaolvziceliangChart1 = () => {
		nextTick(()=>{
			var fenshuEchart1 = echarts.init(document.getElementById("jiaolvziceliangfenshuEchart1"),'macarons');
			context?.$http({
				url: `jiaolvziceliang/value/ceshishijian/fenshu`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].ceshishijian);
				    yAxis.push(parseFloat((res[i].total)));
				    pArray.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].ceshishijian
				    })
				}
				var option = {};
				option = {
				    title: {
				        text: '焦虑自测量',
				        left: 'center'
				    },
				    tooltip: {
				      trigger: 'item',
				      formatter: '{b} : {c}'
				    },
				    xAxis: {
				        type: 'category',
				        boundaryGap: false,
				        data: xAxis
				    },
				    yAxis: {
				        type: 'value'
				    },
				    series: [{
				        data: yAxis,
				        type: 'line',
                    }]
                };
				fenshuEchart1.clear()
				// 使用刚指定的配置项和数据显示图表。
				fenshuEchart1.setOption(option);
				//根据窗口的大小变动图表
				fenshuEchart1.resize();
			})
		})
	}
	const getyiyuziceliangChart1 = () => {
		nextTick(()=>{
			var fenshuEchart1 = echarts.init(document.getElementById("yiyuziceliangfenshuEchart1"),'macarons');
			context?.$http({
				url: `yiyuziceliang/value/ceshishijian/fenshu`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].ceshishijian);
				    yAxis.push(parseFloat((res[i].total)));
				    pArray.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].ceshishijian
				    })
				}
				var option = {};
				option = {
				    title: {
				        text: '抑郁自测量',
				        left: 'center'
				    },
				    tooltip: {
				      trigger: 'item',
				      formatter: '{b} : {c}'
				    },
				    xAxis: {
				        type: 'category',
				        boundaryGap: false,
				        data: xAxis
				    },
				    yAxis: {
				        type: 'value'
				    },
				    series: [{
				        data: yAxis,
				        type: 'line',
                    }]
                };
				fenshuEchart1.clear()
				// 使用刚指定的配置项和数据显示图表。
				fenshuEchart1.setOption(option);
				//根据窗口的大小变动图表
				fenshuEchart1.resize();
			})
		})
	}
	const getzhiyexingqufenxiChart1 = () => {
		nextTick(()=>{
			var leixingEchart1 = echarts.init(document.getElementById("zhiyexingqufenxileixingEchart1"),'macarons');
			context?.$http({
				url: "zhiyexingqufenxi/group/leixing",
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].leixing);
				    yAxis.push(parseFloat((res[i].total)));
				    pArray.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].leixing
				    })
				}
				var option = {};
                option = {
                    title: {
                        text: '职业兴趣类型统计',
                        left: 'center'
                    },
                    legend: {
                        orient: 'vertical',
                        left: 'left'
                    },
                    tooltip: {
						trigger: 'item',
						formatter: '{b} : {c} ({d}%)'
                    },
                    series: [
                        {
                            type: 'pie',
                            radius: '55%',
                            center: ['50%', '60%'],
                            data: pArray,
                            emphasis: {
                                itemStyle: {
                                    shadowBlur: 10,
                                    shadowOffsetX: 0,
									shadowColor: 'rgba(0, 0, 0, 0.5)'
                                }
                            }
                        }
                    ]
                };
				leixingEchart1.clear()
				// 使用刚指定的配置项和数据显示图表。
				leixingEchart1.setOption(option);
				//根据窗口的大小变动图表
				leixingEchart1.resize();
			})
		})
	}
	const getzhiyexingqufenxiChart2 = () => {
		nextTick(()=>{
			var fenshuEchart2 = echarts.init(document.getElementById("zhiyexingqufenxifenshuEchart2"),'macarons');
			context?.$http({
				url: `zhiyexingqufenxi/value/leixing/fenshu`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].leixing);
				    yAxis.push(parseFloat((res[i].total)));
				    pArray.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].leixing
				    })
				}
				var option = {};
                option = {
                    title: {
                        text: '班级类型',
                        left: 'center'
                    },
                    tooltip: {
                      trigger: 'item',
                      formatter: '{b} : {c}'
                    },
                    xAxis: {
                        type: 'category',
                        data: xAxis,
                        axisLabel: {
                            rotate: 40
                        }
                    },
                    yAxis: {
                        type: 'value'
                    },
                    series: [{
                        data: yAxis,
                        type: 'bar'
                    }]
                };
				// 使用刚指定的配置项和数据显示图表。
				fenshuEchart2.clear()
				fenshuEchart2.setOption(option);
				//根据窗口的大小变动图表
				fenshuEchart2.resize();
			})
		})
	}
	init()
</script>
<style lang="scss">
	.projectTitle{
		padding: 20px 0;
		font-weight: bold;
		display: flex;
		width: 100%;
		font-size: 30px;
		justify-content: center;
		align-items: center;
		height: 50%;
	}

	.showIcons {
		transition: transform 0.3s;
		margin-right: 10px;
	}

	.showIcons1 {
		transform: rotate(-180deg);
	}
	
	// 总数盒子
	.count_list{
		padding: 0 0 20px;
		display: flex;
		width: 100%;
		justify-content: center;
		align-items: flex-start;
		flex-wrap: wrap;
		// 总数card
		.card_view {
			border: 0px solid #e4e7ed;
			border-radius: 10px;
			box-shadow: none;
			margin: 0 10px 10px;
			flex: 1;
			background: linear-gradient(90deg, #E3EDF9 0%, #D9E6F7 100%);
			width: 100%;
			position: relative;
			box-sizing: border-box;
			height: auto;
			// card头部
			.el-card__header {
				border: 1px solid #e4e7ed;
				padding: 7px 20px;
				left: 0;
				background: #62B8FF;
				bottom: 0;
				width: 100%;
				border-width: 0;
				position: absolute;
				// 头部盒子
				.index_card_head {
					display: flex;
					width: 100%;
					justify-content: space-between;
					align-items: center;
					// 标题
					.card_head_title {
						color: #868686;
						font-weight: bold;
						font-size: 14px;
					}
					// 按钮盒子
					.card_head_right {
						display: flex;
						align-items: center;
						// 按钮
						.el-icon {
							cursor: pointer;
							color: #868686;
							font-weight: bold;
							font-size: 12px;
						}
					}
				}
			}
			// body
			.el-card__body {
				padding: 0;
				// body盒子
				.count_item{
					padding: 30px 20px 60px;
					flex-direction: column-reverse;
					display: flex;
					// 总数标题
					.count_title{
						color: #3753A2;
						font-weight: bold;
						font-size: 16px;
						line-height: 1;
						order: 1;
					}
					// 总数数字
					.count_num{
						color: #3753A2;
						font-weight: bold;
						font-size: 50px;
						line-height: 1.5;
						order: 2;
					}
				}
			}
		}
	}
	// 首页盒子
	.home_view {
		padding: 20px;
		background: url(http://clfile.zggen.cn/20240203/09a98f4852104a599055d47953ef0a23.png) no-repeat center top / 100% 100% !important;
		width: 100%;
		min-height: 100vh;
		height: auto;
	}
	// 统计图盒子
	.card_list {
		padding: 0 0 20px;
		display: flex;
		width: 100%;
		justify-content: center;
		align-items: flex-start;
		flex-wrap: wrap;
		// 统计图card
		.card_view {
			border: 0px solid #e4e7ed;
			border-radius: 10px;
			box-shadow: none;
			margin: 0 10px 10px;
			flex: 1;
			background: linear-gradient(90deg, #E3EDF9 0%, #D9E6F7 100%);
			width: 100%;
			position: relative;
			box-sizing: border-box;
			height: auto;
			// 头部
			.el-card__header {
				border: 0px solid #e4e7ed;
				padding: 7px 20px;
				left: 0;
				bottom: 0;
				background: #62B8FF;
				width: 100%;
				border-width: 0;
				position: absolute;
				// 头部盒子
				.index_card_head {
					display: flex;
					width: 100%;
					justify-content: space-between;
					align-items: center;
					// 标题
					.card_head_title {
						color: #868686;
						font-weight: bold;
						font-size: 14px;
					}
					// 按钮盒子
					.card_head_right {
						display: flex;
						align-items: center;
						// 按钮
						.el-icon{
							cursor: pointer;
							color: #868686;
							font-weight: bold;
							font-size: 12px;
						}
					}
				}
			}
			// body
			.el-card__body {
				padding: 0;
				// body盒子
				.card_item{
					padding: 30px;
					text-align: center;
				}
			}
		}
	}
</style>
