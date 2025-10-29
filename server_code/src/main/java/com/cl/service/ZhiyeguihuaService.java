package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ZhiyeguihuaEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhiyeguihuaView;


/**
 * 职业规划
 *
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface ZhiyeguihuaService extends IService<ZhiyeguihuaEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhiyeguihuaView> selectListView(Wrapper<ZhiyeguihuaEntity> wrapper);
   	
   	ZhiyeguihuaView selectView(@Param("ew") Wrapper<ZhiyeguihuaEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZhiyeguihuaEntity> wrapper);
   	
   	PageUtils queryPageGroupBy(Map<String, Object> params,Wrapper<ZhiyeguihuaEntity> wrapper);

}

