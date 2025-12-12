package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ShenqingshixiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ShenqingshixiView;


/**
 * 申请实习
 *
 * @author 
 * @email 
 * @date 2024-05-14 14:59:46
 */
public interface ShenqingshixiService extends IService<ShenqingshixiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShenqingshixiView> selectListView(Wrapper<ShenqingshixiEntity> wrapper);
   	
   	ShenqingshixiView selectView(@Param("ew") Wrapper<ShenqingshixiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShenqingshixiEntity> wrapper);
   	

}

