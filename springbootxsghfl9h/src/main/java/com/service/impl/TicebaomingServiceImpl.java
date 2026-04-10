package com.service.impl;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.TicebaomingDao;
import com.entity.TicebaomingEntity;
import com.service.TicebaomingService;
import com.entity.vo.TicebaomingVO;
import com.entity.view.TicebaomingView;

@Service("ticebaomingService")
public class TicebaomingServiceImpl extends ServiceImpl<TicebaomingDao, TicebaomingEntity> implements TicebaomingService {


    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<TicebaomingEntity> page = this.selectPage(
                new Query<TicebaomingEntity>(params).getPage(),
                new EntityWrapper<TicebaomingEntity>()
        );
        return new PageUtils(page);
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params, Wrapper<TicebaomingEntity> wrapper) {
        Page<TicebaomingView> page = new Query<TicebaomingView>(params).getPage();
        page.setRecords(baseMapper.selectListView(page, wrapper));
        PageUtils pageUtil = new PageUtils(page);
        return pageUtil;
    }


    @Override
    public List<TicebaomingVO> selectListVO(Wrapper<TicebaomingEntity> wrapper) {
        return baseMapper.selectListVO(wrapper);
    }

    @Override
    public TicebaomingVO selectVO(Wrapper<TicebaomingEntity> wrapper) {
        return baseMapper.selectVO(wrapper);
    }

    @Override
    public List<TicebaomingView> selectListView(Wrapper<TicebaomingEntity> wrapper) {
        return baseMapper.selectListView(wrapper);
    }

    @Override
    public TicebaomingView selectView(Wrapper<TicebaomingEntity> wrapper) {
        return baseMapper.selectView(wrapper);
    }


}
