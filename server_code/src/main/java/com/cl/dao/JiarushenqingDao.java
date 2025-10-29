package com.cl.dao;

import com.cl.entity.JiarushenqingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JiarushenqingView;


/**
 * 加入申请
 * 
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface JiarushenqingDao extends BaseMapper<JiarushenqingEntity> {
	
	List<JiarushenqingView> selectListView(@Param("ew") Wrapper<JiarushenqingEntity> wrapper);

	List<JiarushenqingView> selectListView(Pagination page,@Param("ew") Wrapper<JiarushenqingEntity> wrapper);
	
	JiarushenqingView selectView(@Param("ew") Wrapper<JiarushenqingEntity> wrapper);
	
	List<JiarushenqingView> selectGroupBy(Pagination page,@Param("ew") Wrapper<JiarushenqingEntity> wrapper);

}
