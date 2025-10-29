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


import com.cl.dao.DaxueshengxinlifenxiDao;
import com.cl.entity.DaxueshengxinlifenxiEntity;
import com.cl.service.DaxueshengxinlifenxiService;
import com.cl.entity.view.DaxueshengxinlifenxiView;

@Service("daxueshengxinlifenxiService")
public class DaxueshengxinlifenxiServiceImpl extends ServiceImpl<DaxueshengxinlifenxiDao, DaxueshengxinlifenxiEntity> implements DaxueshengxinlifenxiService {
	
	@Override
	public PageUtils queryPageGroupBy(Map<String, Object> params, Wrapper<DaxueshengxinlifenxiEntity> wrapper) {
		Page<DaxueshengxinlifenxiView> page =new Query<DaxueshengxinlifenxiView>(params).getPage();
        page.setRecords(baseMapper.selectGroupBy(page,wrapper));
    	PageUtils pageUtil = new PageUtils(page);
    	return pageUtil;
	}
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DaxueshengxinlifenxiEntity> page = this.selectPage(
                new Query<DaxueshengxinlifenxiEntity>(params).getPage(),
                new EntityWrapper<DaxueshengxinlifenxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DaxueshengxinlifenxiEntity> wrapper) {
		  Page<DaxueshengxinlifenxiView> page =new Query<DaxueshengxinlifenxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<DaxueshengxinlifenxiView> selectListView(Wrapper<DaxueshengxinlifenxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DaxueshengxinlifenxiView selectView(Wrapper<DaxueshengxinlifenxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<DaxueshengxinlifenxiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<DaxueshengxinlifenxiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<DaxueshengxinlifenxiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
