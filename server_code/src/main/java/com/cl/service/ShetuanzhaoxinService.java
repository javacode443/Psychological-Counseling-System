package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ShetuanzhaoxinEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ShetuanzhaoxinView;


/**
 * 社团招新
 *
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface ShetuanzhaoxinService extends IService<ShetuanzhaoxinEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShetuanzhaoxinView> selectListView(Wrapper<ShetuanzhaoxinEntity> wrapper);
   	
   	ShetuanzhaoxinView selectView(@Param("ew") Wrapper<ShetuanzhaoxinEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShetuanzhaoxinEntity> wrapper);
   	
   	PageUtils queryPageGroupBy(Map<String, Object> params,Wrapper<ShetuanzhaoxinEntity> wrapper);

}

