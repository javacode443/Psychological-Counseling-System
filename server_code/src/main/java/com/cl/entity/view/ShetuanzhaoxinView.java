package com.cl.entity.view;

import com.cl.entity.ShetuanzhaoxinEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

/**
 * 社团招新
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
@TableName("shetuanzhaoxin")
public class ShetuanzhaoxinView  extends ShetuanzhaoxinEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ShetuanzhaoxinView(){
	}
 
 	public ShetuanzhaoxinView(ShetuanzhaoxinEntity shetuanzhaoxinEntity){
 	try {
			BeanUtils.copyProperties(this, shetuanzhaoxinEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
