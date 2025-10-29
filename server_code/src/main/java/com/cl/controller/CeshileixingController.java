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

import com.cl.entity.CeshileixingEntity;
import com.cl.entity.view.CeshileixingView;

import com.cl.service.CeshileixingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 测试类型
 * 后端接口
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
@RestController
@RequestMapping("/ceshileixing")
public class CeshileixingController {
    @Autowired
    private CeshileixingService ceshileixingService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CeshileixingEntity ceshileixing,
		HttpServletRequest request){
        EntityWrapper<CeshileixingEntity> ew = new EntityWrapper<CeshileixingEntity>();

		PageUtils page = ceshileixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, ceshileixing), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CeshileixingEntity ceshileixing, 
		HttpServletRequest request){
        EntityWrapper<CeshileixingEntity> ew = new EntityWrapper<CeshileixingEntity>();

		PageUtils page = ceshileixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, ceshileixing), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CeshileixingEntity ceshileixing){
       	EntityWrapper<CeshileixingEntity> ew = new EntityWrapper<CeshileixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( ceshileixing, "ceshileixing")); 
        return R.ok().put("data", ceshileixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CeshileixingEntity ceshileixing){
        EntityWrapper< CeshileixingEntity> ew = new EntityWrapper< CeshileixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( ceshileixing, "ceshileixing")); 
		CeshileixingView ceshileixingView =  ceshileixingService.selectView(ew);
		return R.ok("查询测试类型成功").put("data", ceshileixingView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CeshileixingEntity ceshileixing = ceshileixingService.selectById(id);
		ceshileixing = ceshileixingService.selectView(new EntityWrapper<CeshileixingEntity>().eq("id", id));
        return R.ok().put("data", ceshileixing);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CeshileixingEntity ceshileixing = ceshileixingService.selectById(id);
		ceshileixing = ceshileixingService.selectView(new EntityWrapper<CeshileixingEntity>().eq("id", id));
        return R.ok().put("data", ceshileixing);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CeshileixingEntity ceshileixing, HttpServletRequest request){
    	ceshileixing.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(ceshileixing);
        ceshileixingService.insert(ceshileixing);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody CeshileixingEntity ceshileixing, HttpServletRequest request){
    	ceshileixing.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(ceshileixing);
        ceshileixingService.insert(ceshileixing);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody CeshileixingEntity ceshileixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(ceshileixing);
        ceshileixingService.updateById(ceshileixing);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        ceshileixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
