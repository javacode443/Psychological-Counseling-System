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


import com.cl.dao.ShetuanzhaoxinDao;
import com.cl.entity.ShetuanzhaoxinEntity;
import com.cl.service.ShetuanzhaoxinService;
import com.cl.entity.view.ShetuanzhaoxinView;

@Service("shetuanzhaoxinService")
public class ShetuanzhaoxinServiceImpl extends ServiceImpl<ShetuanzhaoxinDao, ShetuanzhaoxinEntity> implements ShetuanzhaoxinService {
	
	@Override
	public PageUtils queryPageGroupBy(Map<String, Object> params, Wrapper<ShetuanzhaoxinEntity> wrapper) {
		Page<ShetuanzhaoxinView> page =new Query<ShetuanzhaoxinView>(params).getPage();
        page.setRecords(baseMapper.selectGroupBy(page,wrapper));
    	PageUtils pageUtil = new PageUtils(page);
    	return pageUtil;
	}
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShetuanzhaoxinEntity> page = this.selectPage(
                new Query<ShetuanzhaoxinEntity>(params).getPage(),
                new EntityWrapper<ShetuanzhaoxinEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ShetuanzhaoxinEntity> wrapper) {
		  Page<ShetuanzhaoxinView> page =new Query<ShetuanzhaoxinView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ShetuanzhaoxinView> selectListView(Wrapper<ShetuanzhaoxinEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShetuanzhaoxinView selectView(Wrapper<ShetuanzhaoxinEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
