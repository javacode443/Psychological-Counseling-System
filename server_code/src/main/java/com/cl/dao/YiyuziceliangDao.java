package com.cl.dao;

import com.cl.entity.YiyuziceliangEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YiyuziceliangView;


/**
 * 抑郁自测量
 * 
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface YiyuziceliangDao extends BaseMapper<YiyuziceliangEntity> {
	
	List<YiyuziceliangView> selectListView(@Param("ew") Wrapper<YiyuziceliangEntity> wrapper);

	List<YiyuziceliangView> selectListView(Pagination page,@Param("ew") Wrapper<YiyuziceliangEntity> wrapper);
	
	YiyuziceliangView selectView(@Param("ew") Wrapper<YiyuziceliangEntity> wrapper);
	
	List<YiyuziceliangView> selectGroupBy(Pagination page,@Param("ew") Wrapper<YiyuziceliangEntity> wrapper);

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YiyuziceliangEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YiyuziceliangEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YiyuziceliangEntity> wrapper);



}
