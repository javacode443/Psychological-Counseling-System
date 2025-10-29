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

import com.cl.entity.ZhiyeguihuaEntity;
import com.cl.entity.view.ZhiyeguihuaView;

import com.cl.service.ZhiyeguihuaService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 职业规划
 * 后端接口
 * @author 
 * @email 
 * @date 2024-03-04 21:54:56
 */
@RestController
@RequestMapping("/zhiyeguihua")
public class ZhiyeguihuaController {
    @Autowired
    private ZhiyeguihuaService zhiyeguihuaService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZhiyeguihuaEntity zhiyeguihua,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("xuesheng")) {
			zhiyeguihua.setXuehao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<ZhiyeguihuaEntity> ew = new EntityWrapper<ZhiyeguihuaEntity>();

		PageUtils page = zhiyeguihuaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhiyeguihua), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ZhiyeguihuaEntity zhiyeguihua, 
		HttpServletRequest request){
        EntityWrapper<ZhiyeguihuaEntity> ew = new EntityWrapper<ZhiyeguihuaEntity>();

		PageUtils page = zhiyeguihuaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhiyeguihua), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZhiyeguihuaEntity zhiyeguihua){
       	EntityWrapper<ZhiyeguihuaEntity> ew = new EntityWrapper<ZhiyeguihuaEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zhiyeguihua, "zhiyeguihua")); 
        return R.ok().put("data", zhiyeguihuaService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZhiyeguihuaEntity zhiyeguihua){
        EntityWrapper< ZhiyeguihuaEntity> ew = new EntityWrapper< ZhiyeguihuaEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zhiyeguihua, "zhiyeguihua")); 
		ZhiyeguihuaView zhiyeguihuaView =  zhiyeguihuaService.selectView(ew);
		return R.ok("查询职业规划成功").put("data", zhiyeguihuaView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZhiyeguihuaEntity zhiyeguihua = zhiyeguihuaService.selectById(id);
		zhiyeguihua = zhiyeguihuaService.selectView(new EntityWrapper<ZhiyeguihuaEntity>().eq("id", id));
        return R.ok().put("data", zhiyeguihua);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZhiyeguihuaEntity zhiyeguihua = zhiyeguihuaService.selectById(id);
		zhiyeguihua = zhiyeguihuaService.selectView(new EntityWrapper<ZhiyeguihuaEntity>().eq("id", id));
        return R.ok().put("data", zhiyeguihua);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ZhiyeguihuaEntity zhiyeguihua, HttpServletRequest request){
    	zhiyeguihua.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(zhiyeguihua);
        zhiyeguihuaService.insert(zhiyeguihua);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ZhiyeguihuaEntity zhiyeguihua, HttpServletRequest request){
    	zhiyeguihua.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(zhiyeguihua);
        zhiyeguihuaService.insert(zhiyeguihua);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ZhiyeguihuaEntity zhiyeguihua, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhiyeguihua);
        zhiyeguihuaService.updateById(zhiyeguihua);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        zhiyeguihuaService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
