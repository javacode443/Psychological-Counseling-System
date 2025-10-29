package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ZhengzhuangziceliangEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhengzhuangziceliangView;


/**
 * 症状自测量
 *
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface ZhengzhuangziceliangService extends IService<ZhengzhuangziceliangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhengzhuangziceliangView> selectListView(Wrapper<ZhengzhuangziceliangEntity> wrapper);
   	
   	ZhengzhuangziceliangView selectView(@Param("ew") Wrapper<ZhengzhuangziceliangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZhengzhuangziceliangEntity> wrapper);
   	
   	PageUtils queryPageGroupBy(Map<String, Object> params,Wrapper<ZhengzhuangziceliangEntity> wrapper);

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<ZhengzhuangziceliangEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<ZhengzhuangziceliangEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<ZhengzhuangziceliangEntity> wrapper);



}

