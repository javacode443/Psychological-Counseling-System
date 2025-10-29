
<template>
	<div class="app-contain" :style='{"minHeight":"100vh","padding":"0","margin":"20px auto 60px","borderRadius":"0px","background":"#fff","width":"76%","position":"relative","height":"100%"}'>
		<div class="bread_view">
			<el-breadcrumb separator=">" class="breadcrumb">
				<el-breadcrumb-item class="first_breadcrumb" :to="{ path: '/' }">首页</el-breadcrumb-item>
				<el-breadcrumb-item class="second_breadcrumb" v-for="(item,index) in breadList" :key="index">{{item.name}}</el-breadcrumb-item>
			</el-breadcrumb>
		</div>
		<el-form ref="formRef" :model="form" class="add_form" label-width="120px" :rules="rules">
			<el-row>
				<el-col :span="8">
					<el-form-item label="测试类型" prop="ceshileixing">
						<el-select
							class="list_sel"
							:disabled="!isAdd||disabledForm.ceshileixing?true:false"
							v-model="form.ceshileixing" 
							placeholder="请选择测试类型"
							style="width:100%;"
							>
							<el-option v-for="(item,index) in ceshileixingLists" :label="item"
								:value="item"
								>
							</el-option>
						</el-select>
					</el-form-item>
				</el-col>
				<el-col :span="12">
					<el-form-item label="封面" prop="fengmian">
						<uploads
							:disabled="!isAdd||disabledForm.fengmian?true:false"
							action="file/upload" 
							tip="请上传封面" 
							:limit="3" 
							style="width: 100%;text-align: left;"
							:fileUrls="form.fengmian?form.fengmian:''" 
							@change="fengmianUploadSuccess">
						</uploads>
					</el-form-item>
				</el-col>
				<el-col :span="8">
					<el-form-item label="分数段1" prop="fenshuduan1">
						<el-input class="list_inp" v-model="form.fenshuduan1" placeholder="分数段1"
							 type="text" 							:readonly="!isAdd||disabledForm.fenshuduan1?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="症状1" prop="zhengzhuang1">
						<el-input class="list_inp" v-model="form.zhengzhuang1" placeholder="症状1"
							 type="text" 							:readonly="!isAdd||disabledForm.zhengzhuang1?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="分数段2" prop="fenshuduan2">
						<el-input class="list_inp" v-model="form.fenshuduan2" placeholder="分数段2"
							 type="text" 							:readonly="!isAdd||disabledForm.fenshuduan2?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="症状2" prop="zhengzhuang2">
						<el-input class="list_inp" v-model="form.zhengzhuang2" placeholder="症状2"
							 type="text" 							:readonly="!isAdd||disabledForm.zhengzhuang2?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="分数段3" prop="fenshuduan3">
						<el-input class="list_inp" v-model="form.fenshuduan3" placeholder="分数段3"
							 type="text" 							:readonly="!isAdd||disabledForm.fenshuduan3?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="症状3" prop="zhengzhuang3">
						<el-input class="list_inp" v-model="form.zhengzhuang3" placeholder="症状3"
							 type="text" 							:readonly="!isAdd||disabledForm.zhengzhuang3?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="分数段4" prop="fenshuduan4">
						<el-input class="list_inp" v-model="form.fenshuduan4" placeholder="分数段4"
							 type="text" 							:readonly="!isAdd||disabledForm.fenshuduan4?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="症状4" prop="zhengzhuang4">
						<el-input class="list_inp" v-model="form.zhengzhuang4" placeholder="症状4"
							 type="text" 							:readonly="!isAdd||disabledForm.zhengzhuang4?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="分数段5" prop="fenshuduan5">
						<el-input class="list_inp" v-model="form.fenshuduan5" placeholder="分数段5"
							 type="text" 							:readonly="!isAdd||disabledForm.fenshuduan5?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="症状5" prop="zhengzhuang5">
						<el-input class="list_inp" v-model="form.zhengzhuang5" placeholder="症状5"
							 type="text" 							:readonly="!isAdd||disabledForm.zhengzhuang5?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="分数段6" prop="fenshuduan6">
						<el-input class="list_inp" v-model="form.fenshuduan6" placeholder="分数段6"
							 type="text" 							:readonly="!isAdd||disabledForm.fenshuduan6?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="症状6" prop="zhengzhuang6">
						<el-input class="list_inp" v-model="form.zhengzhuang6" placeholder="症状6"
							 type="text" 							:readonly="!isAdd||disabledForm.zhengzhuang6?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="分数段7" prop="fenshuduan7">
						<el-input class="list_inp" v-model="form.fenshuduan7" placeholder="分数段7"
							 type="text" 							:readonly="!isAdd||disabledForm.fenshuduan7?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="症状7" prop="zhengzhuang7">
						<el-input class="list_inp" v-model="form.zhengzhuang7" placeholder="症状7"
							 type="text" 							:readonly="!isAdd||disabledForm.zhengzhuang7?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="分数段8" prop="fenshuduan8">
						<el-input class="list_inp" v-model="form.fenshuduan8" placeholder="分数段8"
							 type="text" 							:readonly="!isAdd||disabledForm.fenshuduan8?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="症状8" prop="zhengzhuang8">
						<el-input class="list_inp" v-model="form.zhengzhuang8" placeholder="症状8"
							 type="text" 							:readonly="!isAdd||disabledForm.zhengzhuang8?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="分数段9" prop="fenshuduan9">
						<el-input class="list_inp" v-model="form.fenshuduan9" placeholder="分数段9"
							 type="text" 							:readonly="!isAdd||disabledForm.fenshuduan9?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="8">
					<el-form-item label="症状9" prop="zhengzhuang9">
						<el-input class="list_inp" v-model="form.zhengzhuang9" placeholder="症状9"
							 type="text" 							:readonly="!isAdd||disabledForm.zhengzhuang9?true:false" />
					</el-form-item>
				</el-col>

			</el-row>
			<div class="formModel_btn_box">
				<el-button class="formModel_cancel" @click="backClick">取消</el-button>
				<el-button class="formModel_confirm" @click="save"
					type="success"
					>
					保存
				</el-button>
			</div>
		</el-form>
	</div>
</template>
<script setup>
	import {
		ref,
		getCurrentInstance,
		watch,
		onUnmounted,
		onMounted,
		nextTick,
		computed
	} from 'vue';
	import {
		useRoute,
		useRouter
	} from 'vue-router';
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const route = useRoute()
	const router = useRouter()
	//基础信息
	const tableName = 'shujufenxi'
	const formName = '数据分析'
	//基础信息
	const breadList = ref([{
		name: formName
	}])
	//获取唯一标识
	const getUUID =()=> {
      return new Date().getTime();
    }
	//form表单
	const form = ref({
		ceshileixing: '',
		fengmian: '',
		fenshuduan1: '',
		zhengzhuang1: '',
		fenshuduan2: '',
		zhengzhuang2: '',
		fenshuduan3: '',
		zhengzhuang3: '',
		fenshuduan4: '',
		zhengzhuang4: '',
		fenshuduan5: '',
		zhengzhuang5: '',
		fenshuduan6: '',
		zhengzhuang6: '',
		fenshuduan7: '',
		zhengzhuang7: '',
		fenshuduan8: '',
		zhengzhuang8: '',
		fenshuduan9: '',
		zhengzhuang9: '',
	})
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')
	const disabledForm = ref({
		ceshileixing : false,
		fengmian : false,
		fenshuduan1 : false,
		zhengzhuang1 : false,
		fenshuduan2 : false,
		zhengzhuang2 : false,
		fenshuduan3 : false,
		zhengzhuang3 : false,
		fenshuduan4 : false,
		zhengzhuang4 : false,
		fenshuduan5 : false,
		zhengzhuang5 : false,
		fenshuduan6 : false,
		zhengzhuang6 : false,
		fenshuduan7 : false,
		zhengzhuang7 : false,
		fenshuduan8 : false,
		zhengzhuang8 : false,
		fenshuduan9 : false,
		zhengzhuang9 : false,
	})
	const isAdd = ref(false)
	//表单验证
	//匹配整数
	const validateIntNumber = (rule, value, callback) => {
		if (!value) {
			callback();
		} else if (!context?.$toolUtil.isIntNumer(value)) {
			callback(new Error("请输入整数"));
		} else {
			callback();
		}
	}
	//匹配数字
	const validateNumber = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isNumber(value)) {
			callback(new Error("请输入数字"));
		} else {
			callback();
		}
	}
	//匹配手机号码
	const validateMobile = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isMobile(value)) {
			callback(new Error("请输入正确的手机号码"));
		} else {
			callback();
		}
	}
	//匹配电话号码
	const validatePhone = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isPhone(value)) {
			callback(new Error("请输入正确的电话号码"));
		} else {
			callback();
		}
	}
	//匹配邮箱
	const validateEmail = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isEmail(value)) {
			callback(new Error("请输入正确的邮箱地址"));
		} else {
			callback();
		}
	}
	//匹配身份证
	const validateIdCard = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.checkIdCard(value)) {
			callback(new Error("请输入正确的身份证号码"));
		} else {
			callback();
		}
	}
	//匹配网站地址
	const validateUrl = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isURL(value)) {
			callback(new Error("请输入正确的URL地址"));
		} else {
			callback();
		}
	}
	const rules = ref({
		ceshileixing: [
		],
		fengmian: [
		],
		fenshuduan1: [
		],
		zhengzhuang1: [
		],
		fenshuduan2: [
		],
		zhengzhuang2: [
		],
		fenshuduan3: [
		],
		zhengzhuang3: [
		],
		fenshuduan4: [
		],
		zhengzhuang4: [
		],
		fenshuduan5: [
		],
		zhengzhuang5: [
		],
		fenshuduan6: [
		],
		zhengzhuang6: [
		],
		fenshuduan7: [
		],
		zhengzhuang7: [
		],
		fenshuduan8: [
		],
		zhengzhuang8: [
		],
		fenshuduan9: [
		],
		zhengzhuang9: [
		],
	})
	//测试类型列表
	const ceshileixingLists = ref([])
	//封面上传回调
	const fengmianUploadSuccess=(e)=>{
		form.value.fengmian = e
	}
	//methods

	//methods
	//获取info
	const getInfo = ()=>{
		context?.$http({
			url: `${tableName}/info/${id.value}`,
			method: 'get'
		}).then(res => {
			let reg=new RegExp('../../../file','g')
			form.value = res.data.data
		})
	}
	const crossRow = ref('')
	const crossTable = ref('')
	const crossTips = ref('')
	const crossColumnName = ref('')
	const crossColumnValue = ref('')
	//初始化
	const init = (formId=null,formType='add',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null) => {
		if(formId){
			id.value = formId
			type.value = formType
		}
		if(formType == 'add'){
			isAdd.value = true
		}else if(formType == 'info'){
			isAdd.value = false
			getInfo()
		}else if(formType == 'edit'){
			isAdd.value = true
			getInfo()
		}
		else if(formType == 'cross'){
			isAdd.value = true
			// getInfo()
			for(let x in row){
				if(x=='ceshileixing'){
					form.value.ceshileixing = row[x];
					disabledForm.value.ceshileixing = true;
					continue;
				}
				if(x=='fengmian'){
					form.value.fengmian = row[x];
					disabledForm.value.fengmian = true;
					continue;
				}
				if(x=='fenshuduan1'){
					form.value.fenshuduan1 = row[x];
					disabledForm.value.fenshuduan1 = true;
					continue;
				}
				if(x=='zhengzhuang1'){
					form.value.zhengzhuang1 = row[x];
					disabledForm.value.zhengzhuang1 = true;
					continue;
				}
				if(x=='fenshuduan2'){
					form.value.fenshuduan2 = row[x];
					disabledForm.value.fenshuduan2 = true;
					continue;
				}
				if(x=='zhengzhuang2'){
					form.value.zhengzhuang2 = row[x];
					disabledForm.value.zhengzhuang2 = true;
					continue;
				}
				if(x=='fenshuduan3'){
					form.value.fenshuduan3 = row[x];
					disabledForm.value.fenshuduan3 = true;
					continue;
				}
				if(x=='zhengzhuang3'){
					form.value.zhengzhuang3 = row[x];
					disabledForm.value.zhengzhuang3 = true;
					continue;
				}
				if(x=='fenshuduan4'){
					form.value.fenshuduan4 = row[x];
					disabledForm.value.fenshuduan4 = true;
					continue;
				}
				if(x=='zhengzhuang4'){
					form.value.zhengzhuang4 = row[x];
					disabledForm.value.zhengzhuang4 = true;
					continue;
				}
				if(x=='fenshuduan5'){
					form.value.fenshuduan5 = row[x];
					disabledForm.value.fenshuduan5 = true;
					continue;
				}
				if(x=='zhengzhuang5'){
					form.value.zhengzhuang5 = row[x];
					disabledForm.value.zhengzhuang5 = true;
					continue;
				}
				if(x=='fenshuduan6'){
					form.value.fenshuduan6 = row[x];
					disabledForm.value.fenshuduan6 = true;
					continue;
				}
				if(x=='zhengzhuang6'){
					form.value.zhengzhuang6 = row[x];
					disabledForm.value.zhengzhuang6 = true;
					continue;
				}
				if(x=='fenshuduan7'){
					form.value.fenshuduan7 = row[x];
					disabledForm.value.fenshuduan7 = true;
					continue;
				}
				if(x=='zhengzhuang7'){
					form.value.zhengzhuang7 = row[x];
					disabledForm.value.zhengzhuang7 = true;
					continue;
				}
				if(x=='fenshuduan8'){
					form.value.fenshuduan8 = row[x];
					disabledForm.value.fenshuduan8 = true;
					continue;
				}
				if(x=='zhengzhuang8'){
					form.value.zhengzhuang8 = row[x];
					disabledForm.value.zhengzhuang8 = true;
					continue;
				}
				if(x=='fenshuduan9'){
					form.value.fenshuduan9 = row[x];
					disabledForm.value.fenshuduan9 = true;
					continue;
				}
				if(x=='zhengzhuang9'){
					form.value.zhengzhuang9 = row[x];
					disabledForm.value.zhengzhuang9 = true;
					continue;
				}
			}
			if(row){
				crossRow.value = row
			}
			if(table){
				crossTable.value = table
			}
			if(tips){
				crossTips.value = tips
			}
			if(statusColumnName){
				crossColumnName.value = statusColumnName
			}
			if(statusColumnValue){
				crossColumnValue.value = statusColumnValue
			}
		}
		context?.$http({
			url: `${context?.$toolUtil.storageGet('frontSessionTable')}/session`,
			method: 'get'
		}).then(res => {
			var json = res.data.data
		})
		context?.$http({
			url: `option/ceshileixing/ceshileixing`,
			method: 'get'
		}).then(res=>{
			ceshileixingLists.value = res.data.data
		})
	}
	//初始化
	//取消
	const backClick = () => {
		history.back()
	}
	//提交
	const save=()=>{
		if(form.value.fengmian!=null) {
			form.value.fengmian = form.value.fengmian.replace(new RegExp(context?.$config.url,"g"),"");
		}
		var table = crossTable.value
		var objcross = JSON.parse(JSON.stringify(crossRow.value))
		let crossUserId = ''
		let crossRefId = ''
		let crossOptNum = ''
		if(type.value == 'cross'){
			if(crossColumnName.value!=''){
				if(!crossColumnName.value.startsWith('[')){
					for(let o in objcross){
						if(o == crossColumnName.value){
							objcross[o] = crossColumnValue.value
						}
					}
					//修改跨表数据
					changeCrossData(objcross)
				}else{
					crossUserId = context?.$toolUtil.storageGet('userid')
					crossRefId = objcross['id']
					crossOptNum = crossColumnName.value.replace(/\[/,"").replace(/\]/,"")
				}
			}
		}
		formRef.value.validate((valid)=>{
			if(valid){
				if(crossUserId&&crossRefId){
					form.value.crossuserid = crossUserId
					form.value.crossrefid = crossRefId
					let params = {
						page: 1,
						limit: 1000, 
						crossuserid:form.value.crossuserid,
						crossrefid:form.value.crossrefid,
					}
					context?.$http({
						url: `${tableName}/page`,
						method: 'get', 
						params: params 
					}).then(res=>{
						if(res.data.data.total>=crossOptNum){
							context?.$toolUtil.message(`${crossTips.value}`,'error')
							return false
						}else{
							context?.$http({
								url: `${tableName}/${!form.value.id ? "save" : "update"}`,
								method: 'post', 
								data: form.value 
							}).then(res=>{
								context?.$toolUtil.message(`操作成功`,'success',()=>{
									history.back()
								})
							})
						}
					})
				}else{
					context?.$http({
						url: `${tableName}/${!form.value.id ? "save" : "update"}`,
						method: 'post', 
						data: form.value 
					}).then(res=>{
						context?.$toolUtil.message(`操作成功`,'success',()=>{
							history.back()
						})
					})
				}
			}
		})
	}
	//修改跨表数据
	const changeCrossData=(row)=>{
		context?.$http({
			url: `${crossTable.value}/update`,
			method: 'post',
			data: row
		}).then(res=>{})
	}
	onMounted(()=>{
		type.value = route.query.type?route.query.type:'add'
		let row = null
		let table = null
		let statusColumnName = null
		let tips = null
		let statusColumnValue = null
		if(type.value == 'cross'){
			row = context?.$toolUtil.storageGet('crossObj')?JSON.parse(context?.$toolUtil.storageGet('crossObj')):{}
			table = context?.$toolUtil.storageGet('crossTable')
			statusColumnName = context?.$toolUtil.storageGet('crossStatusColumnName')
			tips = context?.$toolUtil.storageGet('crossTips')
			statusColumnValue = context?.$toolUtil.storageGet('crossStatusColumnValue')
		}
		init(route.query.id?route.query.id:null, type.value,'', row, table, statusColumnName, tips, statusColumnValue)
	})
	
</script>
<style lang="scss" scoped>
	// 面包屑盒子
	.bread_view {
		border-radius: 0px;
		padding: 12px 0px;
		margin: 0px auto;
		background: none;
		width: 100%;
		border-color: #eee;
		border-width: 0 0 0px;
		position: relative;
		border-style: solid;
		:deep(.breadcrumb) {
			font-size: 14px;
			line-height: 1;
			.el-breadcrumb__separator {
				margin: 0 9px;
				color: #999;
				font-weight: 500;
			}
			.first_breadcrumb {
				.el-breadcrumb__inner {
					color: #333;
					display: inline-block;
				}
			}
			.second_breadcrumb {
				.el-breadcrumb__inner {
					color: #999;
					display: inline-block;
				}
			}
		}
	}
	// 表单
	.add_form{
		border: 1px solid #ddd;
		border-radius: 0px;
		padding: 40px 7% 50px;
		background: #fff;
		// form item
		:deep(.el-form-item) {
			border: 0px solid #eee;
			padding: 6px 0;
			margin: 0 0 20px 0;
			background: none;
			display: flex;
			//label
			.el-form-item__label {
			 background: none;
			 display: block;
			 width: auto;
			 min-width: 150px;
			 text-align: right;
			}
			// 内容盒子
			.el-form-item__content {
				display: flex;
				width: calc(100% - 150px);
				justify-content: flex-start;
				align-items: center;
				flex-wrap: wrap;
				// 输入框
				.list_inp {
					padding: 0 10px;
					background: #fff;
					width: auto;
					border-color: #ccc;
					border-width: 1px;
					line-height: 36px;
					box-sizing: border-box;
					border-style: solid;
					min-width: 100%;
					height: 36px;
					//去掉默认样式
					.el-input__wrapper{
						border: none;
						box-shadow: none;
						background: none;
						border-radius: 0;
						height: 100%;
						padding: 0;
					}
					.is-focus {
						box-shadow: none !important;
					}
				}
				// 下拉框
				.list_sel {
					border-radius: 0px;
					padding: 0 10px;
					background: #fff;
					width: auto;
					border-color: #ccc;
					border-width: 1px;
					line-height: 36px;
					box-sizing: border-box;
					border-style: solid;
					min-width: 100%;
					//去掉默认样式
					.select-trigger{
						height: 100%;
						.el-input{
							height: 100%;
							.el-input__wrapper{
								border: none;
								box-shadow: none;
								background: none;
								border-radius: 0;
								height: 100%;
								padding: 0;
							}
							.is-focus {
								box-shadow: none !important;
							}
						}
					}
				}
				//图片上传样式
				.el-upload-list  {
					//提示语
					.el-upload__tip {
						margin: 7px 0 0;
						color: #999;
						display: flex;
						font-size: 14px;
						justify-content: flex-start;
						align-items: center;
					}
					//外部盒子
					.el-upload--picture-card {
						border: 1px solid #ccc;
						cursor: pointer;
						border-radius: 0px;
						background: #fff;
						width: 150px;
						line-height: 90px;
						text-align: center;
						height: 80px;
						//图标
						.el-icon{
							color: #999;
							font-weight: 600;
							font-size: 24px;
						}
					}
					.el-upload-list__item {
						border: 1px solid #ccc;
						cursor: pointer;
						border-radius: 0px;
						background: #fff;
						width: 150px;
						line-height: 90px;
						text-align: center;
						height: 80px;
					}
				}
			}
		}
	}
	// 按钮盒子
	.formModel_btn_box {
		padding: 0 150px;
		display: flex;
		width: 100%;
		justify-content: center;
		align-items: center;
		.formModel_cancel {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 0px;
			padding: 0 40px;
			margin: 0 20px 0 0;
			color: #fff;
			background: rgb(45, 152, 243);
			width: auto;
			font-size: 14px;
			line-height: 40px;
			transition: all 0.3s;
			height: 40px;
		}
		.formModel_cancel:hover {
		}
		
		.formModel_confirm {
			border: 0px solid #11396190;
			cursor: pointer;
			border-radius: 0px;
			padding: 0 40px;
			margin: 0 20px 0 0;
			color: #fff;
			background: #f03d36;
			width: auto;
			font-size: 14px;
			line-height: 40px;
			transition: all 0.3s;
			height: 40px;
		}
		.formModel_confirm:hover {
		}
	}
</style>