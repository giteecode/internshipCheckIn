package com.cl.dao;

import com.cl.entity.QiandaodakaEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.QiandaodakaView;


/**
 * 签到打卡
 * 
 * @author 
 * @email 
 * @date 2024-05-14 14:59:46
 */
public interface QiandaodakaDao extends BaseMapper<QiandaodakaEntity> {
	
	List<QiandaodakaView> selectListView(@Param("ew") Wrapper<QiandaodakaEntity> wrapper);

	List<QiandaodakaView> selectListView(Pagination page,@Param("ew") Wrapper<QiandaodakaEntity> wrapper);
	
	QiandaodakaView selectView(@Param("ew") Wrapper<QiandaodakaEntity> wrapper);
	

}
