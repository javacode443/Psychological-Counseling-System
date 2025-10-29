	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import xinliyisheng from '@/views/xinliyisheng/list'
	import news from '@/views/news/list'
	import zhiyexingqufenxi from '@/views/zhiyexingqufenxi/list'
	import daxueshengxinlifenxi from '@/views/daxueshengxinlifenxi/list'
	import jiaolvziceliang from '@/views/jiaolvziceliang/list'
	import xuesheng from '@/views/xuesheng/list'
	import examquestion from '@/views/exam/examquestion/list'
	import ceshileixing from '@/views/ceshileixing/list'
	import shujufenxi from '@/views/shujufenxi/list'
	import exampaper from '@/views/exampaper/list'
	import shetuanzhaoxin from '@/views/shetuanzhaoxin/list'
	import zhiyeguihua from '@/views/zhiyeguihua/list'
	import yiyuziceliang from '@/views/yiyuziceliang/list'
	import zhengzhuangziceliang from '@/views/zhengzhuangziceliang/list'
	import jiarushenqing from '@/views/jiarushenqing/list'
	import yuyueyisheng from '@/views/yuyueyisheng/list'
	import fudaoyuan from '@/views/fudaoyuan/list'
	import config from '@/views/config/list'
	import exampaperlist from '@/views/exam/exampaperlist/list'
	import examination from '@/views/exam/exampaperlist/examination'
	import examrecord from '@/views/exam/examrecord/list'
	import examfailrecord from '@/views/exam/examfailrecord/list'
	import xinliyishengRegister from '@/views/xinliyisheng/register'
	import xinliyishengCenter from '@/views/xinliyisheng/center'
	import fudaoyuanRegister from '@/views/fudaoyuan/register'
	import fudaoyuanCenter from '@/views/fudaoyuan/center'

export const routes = [{
		path: '/login',
		name: 'login',
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: '首页',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true
			}
		}, {
			path: '/updatepassword',
			name: '修改密码',
			component: () => import('../views/updatepassword.vue')
		}
		
		,{
			path: '/xinliyishengCenter',
			name: '心理医生个人中心',
			component: xinliyishengCenter
		}
		,{
			path: '/fudaoyuanCenter',
			name: '辅导员个人中心',
			component: fudaoyuanCenter
		}
		,{
			path: '/xinliyisheng',
			name: '心理医生',
			component: xinliyisheng
		}
		,{
			path: '/news',
			name: '内容推荐',
			component: news
		}
		,{
			path: '/zhiyexingqufenxi',
			name: '职业兴趣分析',
			component: zhiyexingqufenxi
		}
		,{
			path: '/daxueshengxinlifenxi',
			name: '大学生心理分析',
			component: daxueshengxinlifenxi
		}
		,{
			path: '/jiaolvziceliang',
			name: '焦虑自测量',
			component: jiaolvziceliang
		}
		,{
			path: '/xuesheng',
			name: '学生',
			component: xuesheng
		}
		,{
			path: '/examquestion',
			name: '试题管理',
			component: examquestion
		}
		,{
			path: '/ceshileixing',
			name: '测试类型',
			component: ceshileixing
		}
		,{
			path: '/shujufenxi',
			name: '数据分析',
			component: shujufenxi
		}
		,{
			path: '/exampaper',
			name: '试卷列表',
			component: exampaper
		}
		,{
			path: '/shetuanzhaoxin',
			name: '社团招新',
			component: shetuanzhaoxin
		}
		,{
			path: '/zhiyeguihua',
			name: '职业规划',
			component: zhiyeguihua
		}
		,{
			path: '/yiyuziceliang',
			name: '抑郁自测量',
			component: yiyuziceliang
		}
		,{
			path: '/zhengzhuangziceliang',
			name: '症状自测量',
			component: zhengzhuangziceliang
		}
		,{
			path: '/jiarushenqing',
			name: '加入申请',
			component: jiarushenqing
		}
		,{
			path: '/yuyueyisheng',
			name: '预约医生',
			component: yuyueyisheng
		}
		,{
			path: '/fudaoyuan',
			name: '辅导员',
			component: fudaoyuan
		}
		,{
			path: '/config',
			name: '轮播图',
			component: config
		}
		, {
			path: '/exampaperlist',
			name: '考试列表',
			component: exampaperlist
		}, {
			path: '/examrecord',
			name: '考试记录',
			component: examrecord
		}, {
			path: '/examfailrecord',
			name: '错题本',
			component: examfailrecord
		}
		]
	},
	{
		path: '/xinliyishengRegister',
		name: '心理医生注册',
		component: xinliyishengRegister
	},
	{
		path: '/fudaoyuanRegister',
		name: '辅导员注册',
		component: fudaoyuanRegister
	},
	{
		path: '/examination',
		name: '考试',
		component: examination
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
