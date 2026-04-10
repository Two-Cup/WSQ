package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.TicebaomingEntity;

import java.util.List;
import java.util.Map;

import com.entity.vo.TicebaomingVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.TicebaomingView;


/**
 * 体测报名
 *
 * @author
 * @email
 * @date 2030-03-21 14:55:01
 */
public interface TicebaomingService extends IService<TicebaomingEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<TicebaomingVO> selectListVO(Wrapper<TicebaomingEntity> wrapper);

    TicebaomingVO selectVO(@Param("ew") Wrapper<TicebaomingEntity> wrapper);

    List<TicebaomingView> selectListView(Wrapper<TicebaomingEntity> wrapper);

    TicebaomingView selectView(@Param("ew") Wrapper<TicebaomingEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<TicebaomingEntity> wrapper);


}

