package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.YiyuziceliangDao;
import com.cl.entity.YiyuziceliangEntity;
import com.cl.service.YiyuziceliangService;
import com.cl.entity.view.YiyuziceliangView;

@Service("yiyuziceliangService")
public class YiyuziceliangServiceImpl extends ServiceImpl<YiyuziceliangDao, YiyuziceliangEntity> implements YiyuziceliangService {
	
	@Override
	public PageUtils queryPageGroupBy(Map<String, Object> params, Wrapper<YiyuziceliangEntity> wrapper) {
		Page<YiyuziceliangView> page =new Query<YiyuziceliangView>(params).getPage();
        page.setRecords(baseMapper.selectGroupBy(page,wrapper));
    	PageUtils pageUtil = new PageUtils(page);
    	return pageUtil;
	}
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YiyuziceliangEntity> page = this.selectPage(
                new Query<YiyuziceliangEntity>(params).getPage(),
                new EntityWrapper<YiyuziceliangEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YiyuziceliangEntity> wrapper) {
		  Page<YiyuziceliangView> page =new Query<YiyuziceliangView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YiyuziceliangView> selectListView(Wrapper<YiyuziceliangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YiyuziceliangView selectView(Wrapper<YiyuziceliangEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<YiyuziceliangEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<YiyuziceliangEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<YiyuziceliangEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
