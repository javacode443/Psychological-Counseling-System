package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 数据分析
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
@TableName("shujufenxi")
public class ShujufenxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ShujufenxiEntity() {
		
	}
	
	public ShujufenxiEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId
	private Long id;
	/**
	 * 测试类型
	 */
					
	private String ceshileixing;
	
	/**
	 * 封面
	 */
					
	private String fengmian;
	
	/**
	 * 分数段1
	 */
					
	private String fenshuduan1;
	
	/**
	 * 症状1
	 */
					
	private String zhengzhuang1;
	
	/**
	 * 分数段2
	 */
					
	private String fenshuduan2;
	
	/**
	 * 症状2
	 */
					
	private String zhengzhuang2;
	
	/**
	 * 分数段3
	 */
					
	private String fenshuduan3;
	
	/**
	 * 症状3
	 */
					
	private String zhengzhuang3;
	
	/**
	 * 分数段4
	 */
					
	private String fenshuduan4;
	
	/**
	 * 症状4
	 */
					
	private String zhengzhuang4;
	
	/**
	 * 分数段5
	 */
					
	private String fenshuduan5;
	
	/**
	 * 症状5
	 */
					
	private String zhengzhuang5;
	
	/**
	 * 分数段6
	 */
					
	private String fenshuduan6;
	
	/**
	 * 症状6
	 */
					
	private String zhengzhuang6;
	
	/**
	 * 分数段7
	 */
					
	private String fenshuduan7;
	
	/**
	 * 症状7
	 */
					
	private String zhengzhuang7;
	
	/**
	 * 分数段8
	 */
					
	private String fenshuduan8;
	
	/**
	 * 症状8
	 */
					
	private String zhengzhuang8;
	
	/**
	 * 分数段9
	 */
					
	private String fenshuduan9;
	
	/**
	 * 症状9
	 */
					
	private String zhengzhuang9;
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：测试类型
	 */
	public void setCeshileixing(String ceshileixing) {
		this.ceshileixing = ceshileixing;
	}
	/**
	 * 获取：测试类型
	 */
	public String getCeshileixing() {
		return ceshileixing;
	}
	/**
	 * 设置：封面
	 */
	public void setFengmian(String fengmian) {
		this.fengmian = fengmian;
	}
	/**
	 * 获取：封面
	 */
	public String getFengmian() {
		return fengmian;
	}
	/**
	 * 设置：分数段1
	 */
	public void setFenshuduan1(String fenshuduan1) {
		this.fenshuduan1 = fenshuduan1;
	}
	/**
	 * 获取：分数段1
	 */
	public String getFenshuduan1() {
		return fenshuduan1;
	}
	/**
	 * 设置：症状1
	 */
	public void setZhengzhuang1(String zhengzhuang1) {
		this.zhengzhuang1 = zhengzhuang1;
	}
	/**
	 * 获取：症状1
	 */
	public String getZhengzhuang1() {
		return zhengzhuang1;
	}
	/**
	 * 设置：分数段2
	 */
	public void setFenshuduan2(String fenshuduan2) {
		this.fenshuduan2 = fenshuduan2;
	}
	/**
	 * 获取：分数段2
	 */
	public String getFenshuduan2() {
		return fenshuduan2;
	}
	/**
	 * 设置：症状2
	 */
	public void setZhengzhuang2(String zhengzhuang2) {
		this.zhengzhuang2 = zhengzhuang2;
	}
	/**
	 * 获取：症状2
	 */
	public String getZhengzhuang2() {
		return zhengzhuang2;
	}
	/**
	 * 设置：分数段3
	 */
	public void setFenshuduan3(String fenshuduan3) {
		this.fenshuduan3 = fenshuduan3;
	}
	/**
	 * 获取：分数段3
	 */
	public String getFenshuduan3() {
		return fenshuduan3;
	}
	/**
	 * 设置：症状3
	 */
	public void setZhengzhuang3(String zhengzhuang3) {
		this.zhengzhuang3 = zhengzhuang3;
	}
	/**
	 * 获取：症状3
	 */
	public String getZhengzhuang3() {
		return zhengzhuang3;
	}
	/**
	 * 设置：分数段4
	 */
	public void setFenshuduan4(String fenshuduan4) {
		this.fenshuduan4 = fenshuduan4;
	}
	/**
	 * 获取：分数段4
	 */
	public String getFenshuduan4() {
		return fenshuduan4;
	}
	/**
	 * 设置：症状4
	 */
	public void setZhengzhuang4(String zhengzhuang4) {
		this.zhengzhuang4 = zhengzhuang4;
	}
	/**
	 * 获取：症状4
	 */
	public String getZhengzhuang4() {
		return zhengzhuang4;
	}
	/**
	 * 设置：分数段5
	 */
	public void setFenshuduan5(String fenshuduan5) {
		this.fenshuduan5 = fenshuduan5;
	}
	/**
	 * 获取：分数段5
	 */
	public String getFenshuduan5() {
		return fenshuduan5;
	}
	/**
	 * 设置：症状5
	 */
	public void setZhengzhuang5(String zhengzhuang5) {
		this.zhengzhuang5 = zhengzhuang5;
	}
	/**
	 * 获取：症状5
	 */
	public String getZhengzhuang5() {
		return zhengzhuang5;
	}
	/**
	 * 设置：分数段6
	 */
	public void setFenshuduan6(String fenshuduan6) {
		this.fenshuduan6 = fenshuduan6;
	}
	/**
	 * 获取：分数段6
	 */
	public String getFenshuduan6() {
		return fenshuduan6;
	}
	/**
	 * 设置：症状6
	 */
	public void setZhengzhuang6(String zhengzhuang6) {
		this.zhengzhuang6 = zhengzhuang6;
	}
	/**
	 * 获取：症状6
	 */
	public String getZhengzhuang6() {
		return zhengzhuang6;
	}
	/**
	 * 设置：分数段7
	 */
	public void setFenshuduan7(String fenshuduan7) {
		this.fenshuduan7 = fenshuduan7;
	}
	/**
	 * 获取：分数段7
	 */
	public String getFenshuduan7() {
		return fenshuduan7;
	}
	/**
	 * 设置：症状7
	 */
	public void setZhengzhuang7(String zhengzhuang7) {
		this.zhengzhuang7 = zhengzhuang7;
	}
	/**
	 * 获取：症状7
	 */
	public String getZhengzhuang7() {
		return zhengzhuang7;
	}
	/**
	 * 设置：分数段8
	 */
	public void setFenshuduan8(String fenshuduan8) {
		this.fenshuduan8 = fenshuduan8;
	}
	/**
	 * 获取：分数段8
	 */
	public String getFenshuduan8() {
		return fenshuduan8;
	}
	/**
	 * 设置：症状8
	 */
	public void setZhengzhuang8(String zhengzhuang8) {
		this.zhengzhuang8 = zhengzhuang8;
	}
	/**
	 * 获取：症状8
	 */
	public String getZhengzhuang8() {
		return zhengzhuang8;
	}
	/**
	 * 设置：分数段9
	 */
	public void setFenshuduan9(String fenshuduan9) {
		this.fenshuduan9 = fenshuduan9;
	}
	/**
	 * 获取：分数段9
	 */
	public String getFenshuduan9() {
		return fenshuduan9;
	}
	/**
	 * 设置：症状9
	 */
	public void setZhengzhuang9(String zhengzhuang9) {
		this.zhengzhuang9 = zhengzhuang9;
	}
	/**
	 * 获取：症状9
	 */
	public String getZhengzhuang9() {
		return zhengzhuang9;
	}

}
