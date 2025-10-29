const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
			menuList:[
				{
					name: '考试管理',
					icon: 'icon-common44',
					child:[
						{
							name:'试卷列表',
							url:'/index/exampaperList'
						},
					]
				},
				{
					name: '内容推荐',
					icon: '${frontMenu.fontClass}',
					child:[
						{
							name:'内容推荐',
							url:'/index/newsList'
						},
					]
				},
				{
					name: '社团招新管理',
					icon: '${frontMenu.fontClass}',
					child:[
						{
							name:'社团招新',
							url:'/index/shetuanzhaoxinList'
						},
					]
				},
				{
					name: '心理医生管理',
					icon: '${frontMenu.fontClass}',
					child:[
						{
							name:'心理医生',
							url:'/index/xinliyishengList'
						},
					]
				},
				{
					name: '数据分析',
					icon: '${frontMenu.fontClass}',
					child:[
						{
							name:'数据分析',
							url:'/index/shujufenxiList'
						},
					]
				},
			]
        }
    },
    getProjectName(){
        return {
            projectName: "心理咨询系统"
        } 
    }
}
export default config
