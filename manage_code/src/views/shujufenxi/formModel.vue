<template>
	<div>
		<el-dialog v-model="formVisible" :title="formTitle" width="80%" destroy-on-close :fullscreen='false'>
			<el-form class="formModel_form" ref="formRef" :model="form" label-width="$template2.back.add.form.base.labelWidth" :rules="rules">
				<el-row>
					<el-col :span="24">
						<el-form-item label="测试类型" prop="ceshileixing">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.ceshileixing?true:false"
								v-model="form.ceshileixing" 
								placeholder="请选择测试类型"
								>
								<el-option v-for="(item,index) in ceshileixingLists" :label="item"
									:value="item"
									>
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="24">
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
					<el-col :span="24">
						<el-form-item label="分数段1" prop="fenshuduan1">
							<el-input class="list_inp" v-model="form.fenshuduan1" placeholder="分数段1"
								 type="text" 								:readonly="!isAdd||disabledForm.fenshuduan1?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="症状1" prop="zhengzhuang1">
							<el-input class="list_inp" v-model="form.zhengzhuang1" placeholder="症状1"
								 type="text" 								:readonly="!isAdd||disabledForm.zhengzhuang1?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="分数段2" prop="fenshuduan2">
							<el-input class="list_inp" v-model="form.fenshuduan2" placeholder="分数段2"
								 type="text" 								:readonly="!isAdd||disabledForm.fenshuduan2?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="症状2" prop="zhengzhuang2">
							<el-input class="list_inp" v-model="form.zhengzhuang2" placeholder="症状2"
								 type="text" 								:readonly="!isAdd||disabledForm.zhengzhuang2?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="分数段3" prop="fenshuduan3">
							<el-input class="list_inp" v-model="form.fenshuduan3" placeholder="分数段3"
								 type="text" 								:readonly="!isAdd||disabledForm.fenshuduan3?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="症状3" prop="zhengzhuang3">
							<el-input class="list_inp" v-model="form.zhengzhuang3" placeholder="症状3"
								 type="text" 								:readonly="!isAdd||disabledForm.zhengzhuang3?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="分数段4" prop="fenshuduan4">
							<el-input class="list_inp" v-model="form.fenshuduan4" placeholder="分数段4"
								 type="text" 								:readonly="!isAdd||disabledForm.fenshuduan4?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="症状4" prop="zhengzhuang4">
							<el-input class="list_inp" v-model="form.zhengzhuang4" placeholder="症状4"
								 type="text" 								:readonly="!isAdd||disabledForm.zhengzhuang4?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="分数段5" prop="fenshuduan5">
							<el-input class="list_inp" v-model="form.fenshuduan5" placeholder="分数段5"
								 type="text" 								:readonly="!isAdd||disabledForm.fenshuduan5?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="症状5" prop="zhengzhuang5">
							<el-input class="list_inp" v-model="form.zhengzhuang5" placeholder="症状5"
								 type="text" 								:readonly="!isAdd||disabledForm.zhengzhuang5?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="分数段6" prop="fenshuduan6">
							<el-input class="list_inp" v-model="form.fenshuduan6" placeholder="分数段6"
								 type="text" 								:readonly="!isAdd||disabledForm.fenshuduan6?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="症状6" prop="zhengzhuang6">
							<el-input class="list_inp" v-model="form.zhengzhuang6" placeholder="症状6"
								 type="text" 								:readonly="!isAdd||disabledForm.zhengzhuang6?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="分数段7" prop="fenshuduan7">
							<el-input class="list_inp" v-model="form.fenshuduan7" placeholder="分数段7"
								 type="text" 								:readonly="!isAdd||disabledForm.fenshuduan7?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="症状7" prop="zhengzhuang7">
							<el-input class="list_inp" v-model="form.zhengzhuang7" placeholder="症状7"
								 type="text" 								:readonly="!isAdd||disabledForm.zhengzhuang7?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="分数段8" prop="fenshuduan8">
							<el-input class="list_inp" v-model="form.fenshuduan8" placeholder="分数段8"
								 type="text" 								:readonly="!isAdd||disabledForm.fenshuduan8?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="症状8" prop="zhengzhuang8">
							<el-input class="list_inp" v-model="form.zhengzhuang8" placeholder="症状8"
								 type="text" 								:readonly="!isAdd||disabledForm.zhengzhuang8?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="分数段9" prop="fenshuduan9">
							<el-input class="list_inp" v-model="form.fenshuduan9" placeholder="分数段9"
								 type="text" 								:readonly="!isAdd||disabledForm.fenshuduan9?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="症状9" prop="zhengzhuang9">
							<el-input class="list_inp" v-model="form.zhengzhuang9" placeholder="症状9"
								 type="text" 								:readonly="!isAdd||disabledForm.zhengzhuang9?true:false" />
						</el-form-item>
					</el-col>

				</el-row>
			</el-form>
			<template #footer v-if="isAdd||type=='logistics'||type=='reply'">
				<span class="formModel_btn_box">
					<el-button class="formModel_cancel" @click="closeClick">取消</el-button>
					<el-button class="formModel_confirm" type="primary" @click="save"
						>
						提交
					</el-button>
				</span>
			</template>
		</el-dialog>
	</div>
</template>
<script setup>
	import {
		reactive,
		ref,
		getCurrentInstance,
		nextTick,
		computed,
		defineEmits
	} from 'vue'
	const context = getCurrentInstance()?.appContext.config.globalProperties;	
	const emit = defineEmits(['formModelChange'])
	//基础信息
	const tableName = 'shujufenxi'
	const formName = '数据分析'
	//基础信息
	//form表单
	const form = ref({})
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
	const formVisible = ref(false)
	const isAdd = ref(false)
	const formTitle = ref('')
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
	//表单验证
	
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')
	//测试类型列表
	const ceshileixingLists = ref([])
	//封面上传回调
	const fengmianUploadSuccess=(e)=>{
		form.value.fengmian = e
	}
	//methods

	//获取唯一标识
	const getUUID =()=> {
      return new Date().getTime();
    }
	//重置
	const resetForm = () => {
		form.value = {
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
		}
	}
	//获取info
	const getInfo = ()=>{
		context?.$http({
			url: `${tableName}/info/${id.value}`,
			method: 'get'
		}).then(res => {
			let reg=new RegExp('../../../file','g')
			form.value = res.data.data
			formVisible.value = true
		})
	}
	const crossRow = ref('')
	const crossTable = ref('')
	const crossTips = ref('')
	const crossColumnName = ref('')
	const crossColumnValue = ref('')
	//初始化
	const init=(formId=null,formType='add',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null)=>{
		resetForm()
		if(formId){
			id.value = formId
			type.value = formType
		}
		if(formType == 'add'){
			isAdd.value = true
			formTitle.value = '新增' + formName
			formVisible.value = true
		}else if(formType == 'info'){
			isAdd.value = false
			formTitle.value = '查看' + formName
			getInfo()
		}else if(formType == 'edit'){
			isAdd.value = true
			formTitle.value = '修改' + formName
			getInfo()
		}
		else if(formType == 'cross'){
			isAdd.value = true
			formTitle.value = formNames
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
			formVisible.value = true
		}

		context?.$http({
			url: `${context?.$toolUtil.storageGet('sessionTable')}/session`,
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
	//声明父级调用
	defineExpose({
		init
	})
	//关闭
	const closeClick = () => {
		formVisible.value = false
	}
	//富文本
	const editorChange = (e,name) =>{
		form.value[name] = e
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
									formVisible.value = false
									emit('formModelChange')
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
							formVisible.value = false
							emit('formModelChange')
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
</script>
<style lang="scss" scoped>
	// 表单
	.formModel_form{
		border-radius: 6px;
		padding: 30px;
		// form item
		:deep(.el-form-item) {
			margin: 0 0 20px 0;
			display: flex;
			//label
			.el-form-item__label {
			 color: #9E9E9E;
			 display: block;
			 width: 90px;
			 text-align: center;
			}
			// 内容盒子
			.el-form-item__content {
				display: flex;
				width: calc(100% - 90px);
				justify-content: flex-start;
				align-items: center;
				flex-wrap: wrap;
				// 输入框
				.list_inp {
					border: 2px solid #5FB7FF;
					border-radius: 20px;
					padding: 0 10px;
					background: #fff;
					width: 100%;
					line-height: 36px;
					box-sizing: border-box;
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
					border: 2px solid #5FB7FF;
					border-radius: 20px;
					padding: 0 10px;
					background: #fff;
					width: 100%;
					line-height: 36px;
					box-sizing: border-box;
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
						display: none;
						font-size: 12px;
						justify-content: flex-start;
						align-items: center;
					}
					//外部盒子
					.el-upload--picture-card {
						border: 2px solid #5FB7FF;
						cursor: pointer;
						background-color: #fff;
						border-radius: 20px;
						width: 90px;
						line-height: 100px;
						text-align: center;
						height: 90px;
						//图标
						.el-icon{
							color: #9E9E9E;
							font-size: 32px;
						}
					}
					.el-upload-list__item {
						border: 2px solid #5FB7FF;
						cursor: pointer;
						background-color: #fff;
						border-radius: 20px;
						width: 90px;
						line-height: 100px;
						text-align: center;
						height: 90px;
					}
				}
			}
		}
	}
	// 按钮盒子
	.formModel_btn_box {
		display: flex;
		width: 100%;
		justify-content: center;
		align-items: center;
		.formModel_cancel {
			border: 0;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 24px;
			margin: 0 10px 0 0;
			outline: none;
			color: #B8B8B8;
			background: #CDE9FF;
			width: auto;
			font-size: 14px;
			height: 40px;
		}
		.formModel_cancel:hover {
			color: #333;
			background: rgba(205, 233, 255, 0.5);
			font-size: 16px;
		}
		
		.formModel_confirm {
			border: 0;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 24px;
			box-shadow: inset 0px 4px 10px 0px rgba(147,147,147,0.302);
			outline: 4px solid #EAF5FF;
			margin: 0 20px;
			color: #2C2C2C;
			background: #96C6EE;
			width: auto;
			font-size: 14px;
			height: 40px;
		}
		.formModel_confirm:hover {
			background: rgba(150, 198, 238, 0.5);
			font-size: 16px;
		}
	}
</style>