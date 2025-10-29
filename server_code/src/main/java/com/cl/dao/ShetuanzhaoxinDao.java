package com.cl.dao;

import com.cl.entity.ShetuanzhaoxinEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ShetuanzhaoxinView;


/**
 * 社团招新
 * 
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface ShetuanzhaoxinDao extends BaseMapper<ShetuanzhaoxinEntity> {
	
	List<ShetuanzhaoxinView> selectListView(@Param("ew") Wrapper<ShetuanzhaoxinEntity> wrapper);

	List<ShetuanzhaoxinView> selectListView(Pagination page,@Param("ew") Wrapper<ShetuanzhaoxinEntity> wrapper);
	
	ShetuanzhaoxinView selectView(@Param("ew") Wrapper<ShetuanzhaoxinEntity> wrapper);
	
	List<ShetuanzhaoxinView> selectGroupBy(Pagination page,@Param("ew") Wrapper<ShetuanzhaoxinEntity> wrapper);

}
