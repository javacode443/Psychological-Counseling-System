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


import com.cl.dao.ZhiyeguihuaDao;
import com.cl.entity.ZhiyeguihuaEntity;
import com.cl.service.ZhiyeguihuaService;
import com.cl.entity.view.ZhiyeguihuaView;

@Service("zhiyeguihuaService")
public class ZhiyeguihuaServiceImpl extends ServiceImpl<ZhiyeguihuaDao, ZhiyeguihuaEntity> implements ZhiyeguihuaService {
	
	@Override
	public PageUtils queryPageGroupBy(Map<String, Object> params, Wrapper<ZhiyeguihuaEntity> wrapper) {
		Page<ZhiyeguihuaView> page =new Query<ZhiyeguihuaView>(params).getPage();
        page.setRecords(baseMapper.selectGroupBy(page,wrapper));
    	PageUtils pageUtil = new PageUtils(page);
    	return pageUtil;
	}
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhiyeguihuaEntity> page = this.selectPage(
                new Query<ZhiyeguihuaEntity>(params).getPage(),
                new EntityWrapper<ZhiyeguihuaEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZhiyeguihuaEntity> wrapper) {
		  Page<ZhiyeguihuaView> page =new Query<ZhiyeguihuaView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ZhiyeguihuaView> selectListView(Wrapper<ZhiyeguihuaEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhiyeguihuaView selectView(Wrapper<ZhiyeguihuaEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
