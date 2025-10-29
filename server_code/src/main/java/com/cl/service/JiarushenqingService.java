package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.JiarushenqingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JiarushenqingView;


/**
 * 加入申请
 *
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface JiarushenqingService extends IService<JiarushenqingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiarushenqingView> selectListView(Wrapper<JiarushenqingEntity> wrapper);
   	
   	JiarushenqingView selectView(@Param("ew") Wrapper<JiarushenqingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiarushenqingEntity> wrapper);
   	
   	PageUtils queryPageGroupBy(Map<String, Object> params,Wrapper<JiarushenqingEntity> wrapper);

}

