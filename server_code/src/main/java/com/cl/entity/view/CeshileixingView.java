package com.cl.entity.view;

import com.cl.entity.CeshileixingEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

/**
 * 测试类型
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
@TableName("ceshileixing")
public class CeshileixingView  extends CeshileixingEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public CeshileixingView(){
	}
 
 	public CeshileixingView(CeshileixingEntity ceshileixingEntity){
 	try {
			BeanUtils.copyProperties(this, ceshileixingEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
