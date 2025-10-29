package com.cl.dao;

import com.cl.entity.DaxueshengxinlifenxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DaxueshengxinlifenxiView;


/**
 * 大学生心理分析
 * 
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface DaxueshengxinlifenxiDao extends BaseMapper<DaxueshengxinlifenxiEntity> {
	
	List<DaxueshengxinlifenxiView> selectListView(@Param("ew") Wrapper<DaxueshengxinlifenxiEntity> wrapper);

	List<DaxueshengxinlifenxiView> selectListView(Pagination page,@Param("ew") Wrapper<DaxueshengxinlifenxiEntity> wrapper);
	
	DaxueshengxinlifenxiView selectView(@Param("ew") Wrapper<DaxueshengxinlifenxiEntity> wrapper);
	
	List<DaxueshengxinlifenxiView> selectGroupBy(Pagination page,@Param("ew") Wrapper<DaxueshengxinlifenxiEntity> wrapper);

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DaxueshengxinlifenxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DaxueshengxinlifenxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DaxueshengxinlifenxiEntity> wrapper);



}
