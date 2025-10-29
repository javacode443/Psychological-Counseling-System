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


import com.cl.dao.JiaolvziceliangDao;
import com.cl.entity.JiaolvziceliangEntity;
import com.cl.service.JiaolvziceliangService;
import com.cl.entity.view.JiaolvziceliangView;

@Service("jiaolvziceliangService")
public class JiaolvziceliangServiceImpl extends ServiceImpl<JiaolvziceliangDao, JiaolvziceliangEntity> implements JiaolvziceliangService {
	
	@Override
	public PageUtils queryPageGroupBy(Map<String, Object> params, Wrapper<JiaolvziceliangEntity> wrapper) {
		Page<JiaolvziceliangView> page =new Query<JiaolvziceliangView>(params).getPage();
        page.setRecords(baseMapper.selectGroupBy(page,wrapper));
    	PageUtils pageUtil = new PageUtils(page);
    	return pageUtil;
	}
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiaolvziceliangEntity> page = this.selectPage(
                new Query<JiaolvziceliangEntity>(params).getPage(),
                new EntityWrapper<JiaolvziceliangEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JiaolvziceliangEntity> wrapper) {
		  Page<JiaolvziceliangView> page =new Query<JiaolvziceliangView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<JiaolvziceliangView> selectListView(Wrapper<JiaolvziceliangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiaolvziceliangView selectView(Wrapper<JiaolvziceliangEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<JiaolvziceliangEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<JiaolvziceliangEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<JiaolvziceliangEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
