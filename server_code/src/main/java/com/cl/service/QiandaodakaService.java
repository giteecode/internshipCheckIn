package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.QiandaodakaEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.QiandaodakaView;


/**
 * 签到打卡
 *
 * @author 
 * @email 
 * @date 2024-05-14 14:59:46
 */
public interface QiandaodakaService extends IService<QiandaodakaEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<QiandaodakaView> selectListView(Wrapper<QiandaodakaEntity> wrapper);
   	
   	QiandaodakaView selectView(@Param("ew") Wrapper<QiandaodakaEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<QiandaodakaEntity> wrapper);
   	

}

