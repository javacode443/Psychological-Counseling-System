package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.JiaolvziceliangEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JiaolvziceliangView;


/**
 * 焦虑自测量
 *
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface JiaolvziceliangService extends IService<JiaolvziceliangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiaolvziceliangView> selectListView(Wrapper<JiaolvziceliangEntity> wrapper);
   	
   	JiaolvziceliangView selectView(@Param("ew") Wrapper<JiaolvziceliangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiaolvziceliangEntity> wrapper);
   	
   	PageUtils queryPageGroupBy(Map<String, Object> params,Wrapper<JiaolvziceliangEntity> wrapper);

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<JiaolvziceliangEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<JiaolvziceliangEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<JiaolvziceliangEntity> wrapper);



}

