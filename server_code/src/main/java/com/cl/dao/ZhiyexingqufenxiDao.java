package com.cl.dao;

import com.cl.entity.ZhiyexingqufenxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhiyexingqufenxiView;


/**
 * 职业兴趣分析
 * 
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface ZhiyexingqufenxiDao extends BaseMapper<ZhiyexingqufenxiEntity> {
	
	List<ZhiyexingqufenxiView> selectListView(@Param("ew") Wrapper<ZhiyexingqufenxiEntity> wrapper);

	List<ZhiyexingqufenxiView> selectListView(Pagination page,@Param("ew") Wrapper<ZhiyexingqufenxiEntity> wrapper);
	
	ZhiyexingqufenxiView selectView(@Param("ew") Wrapper<ZhiyexingqufenxiEntity> wrapper);
	
	List<ZhiyexingqufenxiView> selectGroupBy(Pagination page,@Param("ew") Wrapper<ZhiyexingqufenxiEntity> wrapper);

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ZhiyexingqufenxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ZhiyexingqufenxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ZhiyexingqufenxiEntity> wrapper);



}
