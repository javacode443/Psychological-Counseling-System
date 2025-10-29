package com.cl.dao;

import com.cl.entity.ZhengzhuangziceliangEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhengzhuangziceliangView;


/**
 * 症状自测量
 * 
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface ZhengzhuangziceliangDao extends BaseMapper<ZhengzhuangziceliangEntity> {
	
	List<ZhengzhuangziceliangView> selectListView(@Param("ew") Wrapper<ZhengzhuangziceliangEntity> wrapper);

	List<ZhengzhuangziceliangView> selectListView(Pagination page,@Param("ew") Wrapper<ZhengzhuangziceliangEntity> wrapper);
	
	ZhengzhuangziceliangView selectView(@Param("ew") Wrapper<ZhengzhuangziceliangEntity> wrapper);
	
	List<ZhengzhuangziceliangView> selectGroupBy(Pagination page,@Param("ew") Wrapper<ZhengzhuangziceliangEntity> wrapper);

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ZhengzhuangziceliangEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ZhengzhuangziceliangEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ZhengzhuangziceliangEntity> wrapper);



}
