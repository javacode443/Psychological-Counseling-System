package com.cl.dao;

import com.cl.entity.CeshileixingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CeshileixingView;


/**
 * 测试类型
 * 
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface CeshileixingDao extends BaseMapper<CeshileixingEntity> {
	
	List<CeshileixingView> selectListView(@Param("ew") Wrapper<CeshileixingEntity> wrapper);

	List<CeshileixingView> selectListView(Pagination page,@Param("ew") Wrapper<CeshileixingEntity> wrapper);
	
	CeshileixingView selectView(@Param("ew") Wrapper<CeshileixingEntity> wrapper);
	
	List<CeshileixingView> selectGroupBy(Pagination page,@Param("ew") Wrapper<CeshileixingEntity> wrapper);

}
