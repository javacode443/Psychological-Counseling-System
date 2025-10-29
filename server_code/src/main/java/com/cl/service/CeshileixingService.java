package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.CeshileixingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CeshileixingView;


/**
 * 测试类型
 *
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface CeshileixingService extends IService<CeshileixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CeshileixingView> selectListView(Wrapper<CeshileixingEntity> wrapper);
   	
   	CeshileixingView selectView(@Param("ew") Wrapper<CeshileixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<CeshileixingEntity> wrapper);
   	
   	PageUtils queryPageGroupBy(Map<String, Object> params,Wrapper<CeshileixingEntity> wrapper);

}

