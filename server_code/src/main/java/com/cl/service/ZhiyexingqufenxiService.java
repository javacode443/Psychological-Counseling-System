package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ZhiyexingqufenxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhiyexingqufenxiView;


/**
 * 职业兴趣分析
 *
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
public interface ZhiyexingqufenxiService extends IService<ZhiyexingqufenxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhiyexingqufenxiView> selectListView(Wrapper<ZhiyexingqufenxiEntity> wrapper);
   	
   	ZhiyexingqufenxiView selectView(@Param("ew") Wrapper<ZhiyexingqufenxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZhiyexingqufenxiEntity> wrapper);
   	
   	PageUtils queryPageGroupBy(Map<String, Object> params,Wrapper<ZhiyexingqufenxiEntity> wrapper);

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<ZhiyexingqufenxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<ZhiyexingqufenxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<ZhiyexingqufenxiEntity> wrapper);



}

