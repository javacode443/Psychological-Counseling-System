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

import com.cl.entity.ShetuanzhaoxinEntity;
import com.cl.entity.view.ShetuanzhaoxinView;

import com.cl.service.ShetuanzhaoxinService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 社团招新
 * 后端接口
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
@RestController
@RequestMapping("/shetuanzhaoxin")
public class ShetuanzhaoxinController {
    @Autowired
    private ShetuanzhaoxinService shetuanzhaoxinService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ShetuanzhaoxinEntity shetuanzhaoxin,
		HttpServletRequest request){
        EntityWrapper<ShetuanzhaoxinEntity> ew = new EntityWrapper<ShetuanzhaoxinEntity>();

		PageUtils page = shetuanzhaoxinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shetuanzhaoxin), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ShetuanzhaoxinEntity shetuanzhaoxin, 
		HttpServletRequest request){
        EntityWrapper<ShetuanzhaoxinEntity> ew = new EntityWrapper<ShetuanzhaoxinEntity>();

		PageUtils page = shetuanzhaoxinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shetuanzhaoxin), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ShetuanzhaoxinEntity shetuanzhaoxin){
       	EntityWrapper<ShetuanzhaoxinEntity> ew = new EntityWrapper<ShetuanzhaoxinEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shetuanzhaoxin, "shetuanzhaoxin")); 
        return R.ok().put("data", shetuanzhaoxinService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShetuanzhaoxinEntity shetuanzhaoxin){
        EntityWrapper< ShetuanzhaoxinEntity> ew = new EntityWrapper< ShetuanzhaoxinEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shetuanzhaoxin, "shetuanzhaoxin")); 
		ShetuanzhaoxinView shetuanzhaoxinView =  shetuanzhaoxinService.selectView(ew);
		return R.ok("查询社团招新成功").put("data", shetuanzhaoxinView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ShetuanzhaoxinEntity shetuanzhaoxin = shetuanzhaoxinService.selectById(id);
		shetuanzhaoxin = shetuanzhaoxinService.selectView(new EntityWrapper<ShetuanzhaoxinEntity>().eq("id", id));
        return R.ok().put("data", shetuanzhaoxin);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ShetuanzhaoxinEntity shetuanzhaoxin = shetuanzhaoxinService.selectById(id);
		shetuanzhaoxin = shetuanzhaoxinService.selectView(new EntityWrapper<ShetuanzhaoxinEntity>().eq("id", id));
        return R.ok().put("data", shetuanzhaoxin);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ShetuanzhaoxinEntity shetuanzhaoxin, HttpServletRequest request){
    	shetuanzhaoxin.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(shetuanzhaoxin);
        shetuanzhaoxinService.insert(shetuanzhaoxin);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ShetuanzhaoxinEntity shetuanzhaoxin, HttpServletRequest request){
    	shetuanzhaoxin.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(shetuanzhaoxin);
        shetuanzhaoxinService.insert(shetuanzhaoxin);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ShetuanzhaoxinEntity shetuanzhaoxin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shetuanzhaoxin);
        shetuanzhaoxinService.updateById(shetuanzhaoxin);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        shetuanzhaoxinService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
