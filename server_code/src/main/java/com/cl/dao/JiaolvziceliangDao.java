package com.cl.dao;

import com.cl.entity.JiaolvziceliangEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JiaolvziceliangView;


/**
 * 焦虑自测量
 * 
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface JiaolvziceliangDao extends BaseMapper<JiaolvziceliangEntity> {
	
	List<JiaolvziceliangView> selectListView(@Param("ew") Wrapper<JiaolvziceliangEntity> wrapper);

	List<JiaolvziceliangView> selectListView(Pagination page,@Param("ew") Wrapper<JiaolvziceliangEntity> wrapper);
	
	JiaolvziceliangView selectView(@Param("ew") Wrapper<JiaolvziceliangEntity> wrapper);
	
	List<JiaolvziceliangView> selectGroupBy(Pagination page,@Param("ew") Wrapper<JiaolvziceliangEntity> wrapper);

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JiaolvziceliangEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JiaolvziceliangEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JiaolvziceliangEntity> wrapper);



}
