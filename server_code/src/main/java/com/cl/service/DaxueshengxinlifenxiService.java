package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DaxueshengxinlifenxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DaxueshengxinlifenxiView;


/**
 * 大学生心理分析
 *
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface DaxueshengxinlifenxiService extends IService<DaxueshengxinlifenxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DaxueshengxinlifenxiView> selectListView(Wrapper<DaxueshengxinlifenxiEntity> wrapper);
   	
   	DaxueshengxinlifenxiView selectView(@Param("ew") Wrapper<DaxueshengxinlifenxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DaxueshengxinlifenxiEntity> wrapper);
   	
   	PageUtils queryPageGroupBy(Map<String, Object> params,Wrapper<DaxueshengxinlifenxiEntity> wrapper);

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<DaxueshengxinlifenxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<DaxueshengxinlifenxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<DaxueshengxinlifenxiEntity> wrapper);



}

