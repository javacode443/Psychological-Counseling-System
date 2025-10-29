import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import login from '../views/pages/login.vue'
import xueshengList from '@/views/pages/xuesheng/list'
import xueshengDetail from '@/views/pages/xuesheng/formModel'
import xueshengAdd from '@/views/pages/xuesheng/formAdd'
import xueshengRegister from '@/views/pages/xuesheng/register'
import xueshengCenter from '@/views/pages/xuesheng/center'
import xinliyishengList from '@/views/pages/xinliyisheng/list'
import xinliyishengDetail from '@/views/pages/xinliyisheng/formModel'
import xinliyishengAdd from '@/views/pages/xinliyisheng/formAdd'
import yuyueyishengList from '@/views/pages/yuyueyisheng/list'
import yuyueyishengDetail from '@/views/pages/yuyueyisheng/formModel'
import yuyueyishengAdd from '@/views/pages/yuyueyisheng/formAdd'
import newsList from '@/views/pages/news/list'
import ceshileixingList from '@/views/pages/ceshileixing/list'
import ceshileixingDetail from '@/views/pages/ceshileixing/formModel'
import ceshileixingAdd from '@/views/pages/ceshileixing/formAdd'
import shujufenxiList from '@/views/pages/shujufenxi/list'
import shujufenxiDetail from '@/views/pages/shujufenxi/formModel'
import shujufenxiAdd from '@/views/pages/shujufenxi/formAdd'
import fudaoyuanList from '@/views/pages/fudaoyuan/list'
import fudaoyuanDetail from '@/views/pages/fudaoyuan/formModel'
import fudaoyuanAdd from '@/views/pages/fudaoyuan/formAdd'
import shetuanzhaoxinList from '@/views/pages/shetuanzhaoxin/list'
import shetuanzhaoxinDetail from '@/views/pages/shetuanzhaoxin/formModel'
import shetuanzhaoxinAdd from '@/views/pages/shetuanzhaoxin/formAdd'
import jiarushenqingList from '@/views/pages/jiarushenqing/list'
import jiarushenqingDetail from '@/views/pages/jiarushenqing/formModel'
import jiarushenqingAdd from '@/views/pages/jiarushenqing/formAdd'
import zhiyeguihuaList from '@/views/pages/zhiyeguihua/list'
import zhiyeguihuaDetail from '@/views/pages/zhiyeguihua/formModel'
import zhiyeguihuaAdd from '@/views/pages/zhiyeguihua/formAdd'
import daxueshengxinlifenxiList from '@/views/pages/daxueshengxinlifenxi/list'
import daxueshengxinlifenxiDetail from '@/views/pages/daxueshengxinlifenxi/formModel'
import daxueshengxinlifenxiAdd from '@/views/pages/daxueshengxinlifenxi/formAdd'
import zhengzhuangziceliangList from '@/views/pages/zhengzhuangziceliang/list'
import zhengzhuangziceliangDetail from '@/views/pages/zhengzhuangziceliang/formModel'
import zhengzhuangziceliangAdd from '@/views/pages/zhengzhuangziceliang/formAdd'
import jiaolvziceliangList from '@/views/pages/jiaolvziceliang/list'
import jiaolvziceliangDetail from '@/views/pages/jiaolvziceliang/formModel'
import jiaolvziceliangAdd from '@/views/pages/jiaolvziceliang/formAdd'
import yiyuziceliangList from '@/views/pages/yiyuziceliang/list'
import yiyuziceliangDetail from '@/views/pages/yiyuziceliang/formModel'
import yiyuziceliangAdd from '@/views/pages/yiyuziceliang/formAdd'
import zhiyexingqufenxiList from '@/views/pages/zhiyexingqufenxi/list'
import zhiyexingqufenxiDetail from '@/views/pages/zhiyexingqufenxi/formModel'
import zhiyexingqufenxiAdd from '@/views/pages/zhiyexingqufenxi/formAdd'
import exampaperList from '@/views/pages/exam/exampaperList'
import examination from '@/views/pages/exam/examination'
import examrecordList from '@/views/pages/exam/examrecordList'
import examfailrecord from '@/views/pages/exam/examfailrecord'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'xueshengList',
			component: xueshengList
		}, {
			path: 'xueshengDetail',
			component: xueshengDetail
		}, {
			path: 'xueshengAdd',
			component: xueshengAdd
		}
		, {
			path: 'xueshengCenter',
			component: xueshengCenter
		}
		, {
			path: 'xinliyishengList',
			component: xinliyishengList
		}, {
			path: 'xinliyishengDetail',
			component: xinliyishengDetail
		}, {
			path: 'xinliyishengAdd',
			component: xinliyishengAdd
		}
		, {
			path: 'yuyueyishengList',
			component: yuyueyishengList
		}, {
			path: 'yuyueyishengDetail',
			component: yuyueyishengDetail
		}, {
			path: 'yuyueyishengAdd',
			component: yuyueyishengAdd
		}
		, {
			path: 'newsList',
			component: newsList
		}
		, {
			path: 'ceshileixingList',
			component: ceshileixingList
		}, {
			path: 'ceshileixingDetail',
			component: ceshileixingDetail
		}, {
			path: 'ceshileixingAdd',
			component: ceshileixingAdd
		}
		, {
			path: 'shujufenxiList',
			component: shujufenxiList
		}, {
			path: 'shujufenxiDetail',
			component: shujufenxiDetail
		}, {
			path: 'shujufenxiAdd',
			component: shujufenxiAdd
		}
		, {
			path: 'fudaoyuanList',
			component: fudaoyuanList
		}, {
			path: 'fudaoyuanDetail',
			component: fudaoyuanDetail
		}, {
			path: 'fudaoyuanAdd',
			component: fudaoyuanAdd
		}
		, {
			path: 'shetuanzhaoxinList',
			component: shetuanzhaoxinList
		}, {
			path: 'shetuanzhaoxinDetail',
			component: shetuanzhaoxinDetail
		}, {
			path: 'shetuanzhaoxinAdd',
			component: shetuanzhaoxinAdd
		}
		, {
			path: 'jiarushenqingList',
			component: jiarushenqingList
		}, {
			path: 'jiarushenqingDetail',
			component: jiarushenqingDetail
		}, {
			path: 'jiarushenqingAdd',
			component: jiarushenqingAdd
		}
		, {
			path: 'zhiyeguihuaList',
			component: zhiyeguihuaList
		}, {
			path: 'zhiyeguihuaDetail',
			component: zhiyeguihuaDetail
		}, {
			path: 'zhiyeguihuaAdd',
			component: zhiyeguihuaAdd
		}
		, {
			path: 'daxueshengxinlifenxiList',
			component: daxueshengxinlifenxiList
		}, {
			path: 'daxueshengxinlifenxiDetail',
			component: daxueshengxinlifenxiDetail
		}, {
			path: 'daxueshengxinlifenxiAdd',
			component: daxueshengxinlifenxiAdd
		}
		, {
			path: 'zhengzhuangziceliangList',
			component: zhengzhuangziceliangList
		}, {
			path: 'zhengzhuangziceliangDetail',
			component: zhengzhuangziceliangDetail
		}, {
			path: 'zhengzhuangziceliangAdd',
			component: zhengzhuangziceliangAdd
		}
		, {
			path: 'jiaolvziceliangList',
			component: jiaolvziceliangList
		}, {
			path: 'jiaolvziceliangDetail',
			component: jiaolvziceliangDetail
		}, {
			path: 'jiaolvziceliangAdd',
			component: jiaolvziceliangAdd
		}
		, {
			path: 'yiyuziceliangList',
			component: yiyuziceliangList
		}, {
			path: 'yiyuziceliangDetail',
			component: yiyuziceliangDetail
		}, {
			path: 'yiyuziceliangAdd',
			component: yiyuziceliangAdd
		}
		, {
			path: 'zhiyexingqufenxiList',
			component: zhiyexingqufenxiList
		}, {
			path: 'zhiyexingqufenxiDetail',
			component: zhiyexingqufenxiDetail
		}, {
			path: 'zhiyexingqufenxiAdd',
			component: zhiyexingqufenxiAdd
		}
		, {
			path: 'exampaperList',
			component: exampaperList
		}, {
			path: 'examrecordList',
			component: examrecordList
		}, {
			path: 'examfailrecord',
			component: examfailrecord
		}
		]
	},
	{
		path: '/login',
		component: login
	}
	,{
		path: '/xueshengRegister',
		component: xueshengRegister
	}
	, {
		path: '/examination',
		component: examination
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})

export default router
