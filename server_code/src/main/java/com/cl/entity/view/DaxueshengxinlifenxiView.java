package com.cl.entity.view;

import com.cl.entity.DaxueshengxinlifenxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

/**
 * 大学生心理分析
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
@TableName("daxueshengxinlifenxi")
public class DaxueshengxinlifenxiView  extends DaxueshengxinlifenxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DaxueshengxinlifenxiView(){
	}
 
 	public DaxueshengxinlifenxiView(DaxueshengxinlifenxiEntity daxueshengxinlifenxiEntity){
 	try {
			BeanUtils.copyProperties(this, daxueshengxinlifenxiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
