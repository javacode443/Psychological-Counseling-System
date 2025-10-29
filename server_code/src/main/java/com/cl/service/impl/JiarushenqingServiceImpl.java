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


import com.cl.dao.JiarushenqingDao;
import com.cl.entity.JiarushenqingEntity;
import com.cl.service.JiarushenqingService;
import com.cl.entity.view.JiarushenqingView;

@Service("jiarushenqingService")
public class JiarushenqingServiceImpl extends ServiceImpl<JiarushenqingDao, JiarushenqingEntity> implements JiarushenqingService {
	
	@Override
	public PageUtils queryPageGroupBy(Map<String, Object> params, Wrapper<JiarushenqingEntity> wrapper) {
		Page<JiarushenqingView> page =new Query<JiarushenqingView>(params).getPage();
        page.setRecords(baseMapper.selectGroupBy(page,wrapper));
    	PageUtils pageUtil = new PageUtils(page);
    	return pageUtil;
	}
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiarushenqingEntity> page = this.selectPage(
                new Query<JiarushenqingEntity>(params).getPage(),
                new EntityWrapper<JiarushenqingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JiarushenqingEntity> wrapper) {
		  Page<JiarushenqingView> page =new Query<JiarushenqingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<JiarushenqingView> selectListView(Wrapper<JiarushenqingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiarushenqingView selectView(Wrapper<JiarushenqingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
