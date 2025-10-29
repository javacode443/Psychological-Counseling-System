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
 * 职业规划
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
@TableName("zhiyeguihua")
public class ZhiyeguihuaEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ZhiyeguihuaEntity() {
		
	}
	
	public ZhiyeguihuaEntity(T t) {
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
	 * 规划编号
	 */
					
	private String guihuabianhao;
	
	/**
	 * 职业名称
	 */
					
	private String zhiyemingcheng;
	
	/**
	 * 职业类型
	 */
					
	private String zhiyeleixing;
	
	/**
	 * 规划内容
	 */
					
	private String guihuaneirong;
	
	/**
	 * 学号
	 */
					
	private String xuehao;
	
	/**
	 * 学生姓名
	 */
					
	private String xueshengxingming;
	
	/**
	 * 规划时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date guihuashijian;
	
	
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
	 * 设置：规划编号
	 */
	public void setGuihuabianhao(String guihuabianhao) {
		this.guihuabianhao = guihuabianhao;
	}
	/**
	 * 获取：规划编号
	 */
	public String getGuihuabianhao() {
		return guihuabianhao;
	}
	/**
	 * 设置：职业名称
	 */
	public void setZhiyemingcheng(String zhiyemingcheng) {
		this.zhiyemingcheng = zhiyemingcheng;
	}
	/**
	 * 获取：职业名称
	 */
	public String getZhiyemingcheng() {
		return zhiyemingcheng;
	}
	/**
	 * 设置：职业类型
	 */
	public void setZhiyeleixing(String zhiyeleixing) {
		this.zhiyeleixing = zhiyeleixing;
	}
	/**
	 * 获取：职业类型
	 */
	public String getZhiyeleixing() {
		return zhiyeleixing;
	}
	/**
	 * 设置：规划内容
	 */
	public void setGuihuaneirong(String guihuaneirong) {
		this.guihuaneirong = guihuaneirong;
	}
	/**
	 * 获取：规划内容
	 */
	public String getGuihuaneirong() {
		return guihuaneirong;
	}
	/**
	 * 设置：学号
	 */
	public void setXuehao(String xuehao) {
		this.xuehao = xuehao;
	}
	/**
	 * 获取：学号
	 */
	public String getXuehao() {
		return xuehao;
	}
	/**
	 * 设置：学生姓名
	 */
	public void setXueshengxingming(String xueshengxingming) {
		this.xueshengxingming = xueshengxingming;
	}
	/**
	 * 获取：学生姓名
	 */
	public String getXueshengxingming() {
		return xueshengxingming;
	}
	/**
	 * 设置：规划时间
	 */
	public void setGuihuashijian(Date guihuashijian) {
		this.guihuashijian = guihuashijian;
	}
	/**
	 * 获取：规划时间
	 */
	public Date getGuihuashijian() {
		return guihuashijian;
	}

}
