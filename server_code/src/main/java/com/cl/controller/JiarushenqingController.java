package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;

import com.cl.entity.JiarushenqingEntity;
import com.cl.entity.view.JiarushenqingView;

import com.cl.service.JiarushenqingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 加入申请
 * 后端接口
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
@RestController
@RequestMapping("/jiarushenqing")
public class JiarushenqingController {
    @Autowired
    private JiarushenqingService jiarushenqingService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JiarushenqingEntity jiarushenqing,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("xuesheng")) {
			jiarushenqing.setXuehao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<JiarushenqingEntity> ew = new EntityWrapper<JiarushenqingEntity>();

		PageUtils page = jiarushenqingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiarushenqing), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,JiarushenqingEntity jiarushenqing, 
		HttpServletRequest request){
        EntityWrapper<JiarushenqingEntity> ew = new EntityWrapper<JiarushenqingEntity>();

		PageUtils page = jiarushenqingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiarushenqing), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JiarushenqingEntity jiarushenqing){
       	EntityWrapper<JiarushenqingEntity> ew = new EntityWrapper<JiarushenqingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jiarushenqing, "jiarushenqing")); 
        return R.ok().put("data", jiarushenqingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JiarushenqingEntity jiarushenqing){
        EntityWrapper< JiarushenqingEntity> ew = new EntityWrapper< JiarushenqingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jiarushenqing, "jiarushenqing")); 
		JiarushenqingView jiarushenqingView =  jiarushenqingService.selectView(ew);
		return R.ok("查询加入申请成功").put("data", jiarushenqingView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JiarushenqingEntity jiarushenqing = jiarushenqingService.selectById(id);
		jiarushenqing = jiarushenqingService.selectView(new EntityWrapper<JiarushenqingEntity>().eq("id", id));
        return R.ok().put("data", jiarushenqing);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JiarushenqingEntity jiarushenqing = jiarushenqingService.selectById(id);
		jiarushenqing = jiarushenqingService.selectView(new EntityWrapper<JiarushenqingEntity>().eq("id", id));
        return R.ok().put("data", jiarushenqing);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody JiarushenqingEntity jiarushenqing, HttpServletRequest request){
    	jiarushenqing.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(jiarushenqing);
        jiarushenqingService.insert(jiarushenqing);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody JiarushenqingEntity jiarushenqing, HttpServletRequest request){
    	jiarushenqing.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(jiarushenqing);
        jiarushenqingService.insert(jiarushenqing);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody JiarushenqingEntity jiarushenqing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiarushenqing);
        jiarushenqingService.updateById(jiarushenqing);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<JiarushenqingEntity> list = new ArrayList<JiarushenqingEntity>();
        for(Long id : ids) {
            JiarushenqingEntity jiarushenqing = jiarushenqingService.selectById(id);
            jiarushenqing.setSfsh(sfsh);
            jiarushenqing.setShhf(shhf);
            list.add(jiarushenqing);
        }
        jiarushenqingService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        jiarushenqingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
