package com.dao;

import com.entity.TicebaomingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.TicebaomingVO;
import com.entity.view.TicebaomingView;


/**
 * 体测报名
 *
 * @author
 * @email
 * @date 2030-03-21 14:55:01
 */
public interface TicebaomingDao extends BaseMapper<TicebaomingEntity> {

    List<TicebaomingVO> selectListVO(@Param("ew") Wrapper<TicebaomingEntity> wrapper);

    TicebaomingVO selectVO(@Param("ew") Wrapper<TicebaomingEntity> wrapper);

    List<TicebaomingView> selectListView(@Param("ew") Wrapper<TicebaomingEntity> wrapper);

    List<TicebaomingView> selectListView(Pagination page, @Param("ew") Wrapper<TicebaomingEntity> wrapper);


    TicebaomingView selectView(@Param("ew") Wrapper<TicebaomingEntity> wrapper);


}
