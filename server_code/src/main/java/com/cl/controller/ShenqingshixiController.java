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

import com.cl.entity.ShenqingshixiEntity;
import com.cl.entity.view.ShenqingshixiView;

import com.cl.service.ShenqingshixiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 申请实习
 * 后端接口
 * @author 
 * @email 
 * @date 2024-05-14 14:59:46
 */
@RestController
@RequestMapping("/shenqingshixi")
public class ShenqingshixiController {
    @Autowired
    private ShenqingshixiService shenqingshixiService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ShenqingshixiEntity shenqingshixi,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("xuesheng")) {
			shenqingshixi.setXuehao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<ShenqingshixiEntity> ew = new EntityWrapper<ShenqingshixiEntity>();

		PageUtils page = shenqingshixiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shenqingshixi), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ShenqingshixiEntity shenqingshixi, 
		HttpServletRequest request){
        EntityWrapper<ShenqingshixiEntity> ew = new EntityWrapper<ShenqingshixiEntity>();

		PageUtils page = shenqingshixiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shenqingshixi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ShenqingshixiEntity shenqingshixi){
       	EntityWrapper<ShenqingshixiEntity> ew = new EntityWrapper<ShenqingshixiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shenqingshixi, "shenqingshixi")); 
        return R.ok().put("data", shenqingshixiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShenqingshixiEntity shenqingshixi){
        EntityWrapper< ShenqingshixiEntity> ew = new EntityWrapper< ShenqingshixiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shenqingshixi, "shenqingshixi")); 
		ShenqingshixiView shenqingshixiView =  shenqingshixiService.selectView(ew);
		return R.ok("查询申请实习成功").put("data", shenqingshixiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ShenqingshixiEntity shenqingshixi = shenqingshixiService.selectById(id);
		shenqingshixi = shenqingshixiService.selectView(new EntityWrapper<ShenqingshixiEntity>().eq("id", id));
        return R.ok().put("data", shenqingshixi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ShenqingshixiEntity shenqingshixi = shenqingshixiService.selectById(id);
		shenqingshixi = shenqingshixiService.selectView(new EntityWrapper<ShenqingshixiEntity>().eq("id", id));
        return R.ok().put("data", shenqingshixi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ShenqingshixiEntity shenqingshixi, HttpServletRequest request){
    	shenqingshixi.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(shenqingshixi);
        shenqingshixiService.insert(shenqingshixi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ShenqingshixiEntity shenqingshixi, HttpServletRequest request){
    	shenqingshixi.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(shenqingshixi);
        shenqingshixiService.insert(shenqingshixi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ShenqingshixiEntity shenqingshixi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shenqingshixi);
        shenqingshixiService.updateById(shenqingshixi);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ShenqingshixiEntity> list = new ArrayList<ShenqingshixiEntity>();
        for(Long id : ids) {
            ShenqingshixiEntity shenqingshixi = shenqingshixiService.selectById(id);
            shenqingshixi.setSfsh(sfsh);
            shenqingshixi.setShhf(shhf);
            list.add(shenqingshixi);
        }
        shenqingshixiService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        shenqingshixiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
