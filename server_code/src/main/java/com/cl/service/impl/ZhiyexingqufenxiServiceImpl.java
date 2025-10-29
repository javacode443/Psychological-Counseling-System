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


import com.cl.dao.ZhiyexingqufenxiDao;
import com.cl.entity.ZhiyexingqufenxiEntity;
import com.cl.service.ZhiyexingqufenxiService;
import com.cl.entity.view.ZhiyexingqufenxiView;

@Service("zhiyexingqufenxiService")
public class ZhiyexingqufenxiServiceImpl extends ServiceImpl<ZhiyexingqufenxiDao, ZhiyexingqufenxiEntity> implements ZhiyexingqufenxiService {
	
	@Override
	public PageUtils queryPageGroupBy(Map<String, Object> params, Wrapper<ZhiyexingqufenxiEntity> wrapper) {
		Page<ZhiyexingqufenxiView> page =new Query<ZhiyexingqufenxiView>(params).getPage();
        page.setRecords(baseMapper.selectGroupBy(page,wrapper));
    	PageUtils pageUtil = new PageUtils(page);
    	return pageUtil;
	}
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhiyexingqufenxiEntity> page = this.selectPage(
                new Query<ZhiyexingqufenxiEntity>(params).getPage(),
                new EntityWrapper<ZhiyexingqufenxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZhiyexingqufenxiEntity> wrapper) {
		  Page<ZhiyexingqufenxiView> page =new Query<ZhiyexingqufenxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ZhiyexingqufenxiView> selectListView(Wrapper<ZhiyexingqufenxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhiyexingqufenxiView selectView(Wrapper<ZhiyexingqufenxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<ZhiyexingqufenxiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<ZhiyexingqufenxiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<ZhiyexingqufenxiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
