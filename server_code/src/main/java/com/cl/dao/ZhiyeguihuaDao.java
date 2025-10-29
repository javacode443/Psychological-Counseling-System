package com.cl.dao;

import com.cl.entity.ZhiyeguihuaEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhiyeguihuaView;


/**
 * 职业规划
 * 
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface ZhiyeguihuaDao extends BaseMapper<ZhiyeguihuaEntity> {
	
	List<ZhiyeguihuaView> selectListView(@Param("ew") Wrapper<ZhiyeguihuaEntity> wrapper);

	List<ZhiyeguihuaView> selectListView(Pagination page,@Param("ew") Wrapper<ZhiyeguihuaEntity> wrapper);
	
	ZhiyeguihuaView selectView(@Param("ew") Wrapper<ZhiyeguihuaEntity> wrapper);
	
	List<ZhiyeguihuaView> selectGroupBy(Pagination page,@Param("ew") Wrapper<ZhiyeguihuaEntity> wrapper);

}
