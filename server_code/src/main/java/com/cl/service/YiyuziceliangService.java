package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YiyuziceliangEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YiyuziceliangView;


/**
 * 抑郁自测量
 *
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface YiyuziceliangService extends IService<YiyuziceliangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YiyuziceliangView> selectListView(Wrapper<YiyuziceliangEntity> wrapper);
   	
   	YiyuziceliangView selectView(@Param("ew") Wrapper<YiyuziceliangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YiyuziceliangEntity> wrapper);
   	
   	PageUtils queryPageGroupBy(Map<String, Object> params,Wrapper<YiyuziceliangEntity> wrapper);

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<YiyuziceliangEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<YiyuziceliangEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<YiyuziceliangEntity> wrapper);



}

