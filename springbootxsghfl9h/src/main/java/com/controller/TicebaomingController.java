package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;

import com.utils.ValidatorUtils;
import com.utils.DeSensUtil;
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
import com.annotation.IgnoreAuth;

import com.entity.TicebaomingEntity;
import com.entity.view.TicebaomingView;

import com.service.TicebaomingService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;

import java.io.IOException;

/**
 * 体测报名
 * 后端接口
 *
 * @author
 * @email
 * @date 2030-03-21 14:55:01
 */
@RestController
@RequestMapping("/ticebaoming")
public class TicebaomingController {
    @Autowired
    private TicebaomingService ticebaomingService;


    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, TicebaomingEntity ticebaoming,
                  HttpServletRequest request) {
        String tableName = request.getSession().getAttribute("tableName").toString();
        if (tableName.equals("xuesheng")) {
            ticebaoming.setXueshengxuehao((String) request.getSession().getAttribute("username"));
        }
        //设置查询条件
        EntityWrapper<TicebaomingEntity> ew = new EntityWrapper<TicebaomingEntity>();


        //查询结果
        PageUtils page = ticebaomingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, ticebaoming), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }

    /**
     * 前台列表
     */
    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, TicebaomingEntity ticebaoming,
                  HttpServletRequest request) {
        //设置查询条件
        EntityWrapper<TicebaomingEntity> ew = new EntityWrapper<TicebaomingEntity>();

        //查询结果
        PageUtils page = ticebaomingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, ticebaoming), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page, deSens);
        return R.ok().put("data", page);
    }


    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list(TicebaomingEntity ticebaoming) {
        EntityWrapper<TicebaomingEntity> ew = new EntityWrapper<TicebaomingEntity>();
        ew.allEq(MPUtil.allEQMapPre(ticebaoming, "ticebaoming"));
        return R.ok().put("data", ticebaomingService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(TicebaomingEntity ticebaoming) {
        EntityWrapper<TicebaomingEntity> ew = new EntityWrapper<TicebaomingEntity>();
        ew.allEq(MPUtil.allEQMapPre(ticebaoming, "ticebaoming"));
        TicebaomingView ticebaomingView = ticebaomingService.selectView(ew);
        return R.ok("查询体测报名成功").put("data", ticebaomingView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id) {
        TicebaomingEntity ticebaoming = ticebaomingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(ticebaoming, deSens);
        return R.ok().put("data", ticebaoming);
    }

    /**
     * 前台详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id) {
        TicebaomingEntity ticebaoming = ticebaomingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(ticebaoming, deSens);
        return R.ok().put("data", ticebaoming);
    }


    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody TicebaomingEntity ticebaoming, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(ticebaoming);
        ticebaomingService.insert(ticebaoming);
        return R.ok().put("data", ticebaoming.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody TicebaomingEntity ticebaoming, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(ticebaoming);
        ticebaomingService.insert(ticebaoming);
        return R.ok().put("data", ticebaoming.getId());
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody TicebaomingEntity ticebaoming, HttpServletRequest request) {
        //ValidatorUtils.validateEntity(ticebaoming);
        //全部更新
        ticebaomingService.updateById(ticebaoming);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf) {
        List<TicebaomingEntity> list = new ArrayList<TicebaomingEntity>();
        for (Long id : ids) {
            TicebaomingEntity ticebaoming = ticebaomingService.selectById(id);
            ticebaoming.setSfsh(sfsh);
            ticebaoming.setShhf(shhf);
            list.add(ticebaoming);
        }
        ticebaomingService.updateBatchById(list);
        return R.ok();
    }


    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids) {
        ticebaomingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }


}
