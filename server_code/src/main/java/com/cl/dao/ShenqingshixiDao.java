package com.cl.dao;

import com.cl.entity.ShenqingshixiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ShenqingshixiView;


/**
 * 申请实习
 * 
 * @author 
 * @email 
 * @date 2024-05-14 14:59:46
 */
public interface ShenqingshixiDao extends BaseMapper<ShenqingshixiEntity> {
	
	List<ShenqingshixiView> selectListView(@Param("ew") Wrapper<ShenqingshixiEntity> wrapper);

	List<ShenqingshixiView> selectListView(Pagination page,@Param("ew") Wrapper<ShenqingshixiEntity> wrapper);
	
	ShenqingshixiView selectView(@Param("ew") Wrapper<ShenqingshixiEntity> wrapper);
	

}
