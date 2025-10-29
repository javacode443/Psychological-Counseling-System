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


import com.cl.dao.CeshileixingDao;
import com.cl.entity.CeshileixingEntity;
import com.cl.service.CeshileixingService;
import com.cl.entity.view.CeshileixingView;

@Service("ceshileixingService")
public class CeshileixingServiceImpl extends ServiceImpl<CeshileixingDao, CeshileixingEntity> implements CeshileixingService {
	
	@Override
	public PageUtils queryPageGroupBy(Map<String, Object> params, Wrapper<CeshileixingEntity> wrapper) {
		Page<CeshileixingView> page =new Query<CeshileixingView>(params).getPage();
        page.setRecords(baseMapper.selectGroupBy(page,wrapper));
    	PageUtils pageUtil = new PageUtils(page);
    	return pageUtil;
	}
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CeshileixingEntity> page = this.selectPage(
                new Query<CeshileixingEntity>(params).getPage(),
                new EntityWrapper<CeshileixingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<CeshileixingEntity> wrapper) {
		  Page<CeshileixingView> page =new Query<CeshileixingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<CeshileixingView> selectListView(Wrapper<CeshileixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CeshileixingView selectView(Wrapper<CeshileixingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
