package com.entity.vo;

import com.entity.TicexiangmuEntity;

import com.baomidou.mybatisplus.annotations.TableName;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;


/**
 * 体测项目
 *
 * @author
 * @email
 * @date 2030-03-21 14:55:01
 */
public class TicexiangmuVO implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 项目类型
     */

    private String xiangmuleixing;

    /**
     * 项目简介
     */

    private String xiangmujianjie;

    /**
     * 项目图片
     */

    private String xiangmutupian;

    /**
     * 评分标准
     */

    private String pingfenbiaozhun;

    /**
     * 发布日期
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date faburiqi;


    /**
     * 设置：项目类型
     */

    public void setXiangmuleixing(String xiangmuleixing) {
        this.xiangmuleixing = xiangmuleixing;
    }

    /**
     * 获取：项目类型
     */
    public String getXiangmuleixing() {
        return xiangmuleixing;
    }


    /**
     * 设置：项目简介
     */

    public void setXiangmujianjie(String xiangmujianjie) {
        this.xiangmujianjie = xiangmujianjie;
    }

    /**
     * 获取：项目简介
     */
    public String getXiangmujianjie() {
        return xiangmujianjie;
    }


    /**
     * 设置：项目图片
     */

    public void setXiangmutupian(String xiangmutupian) {
        this.xiangmutupian = xiangmutupian;
    }

    /**
     * 获取：项目图片
     */
    public String getXiangmutupian() {
        return xiangmutupian;
    }


    /**
     * 设置：评分标准
     */

    public void setPingfenbiaozhun(String pingfenbiaozhun) {
        this.pingfenbiaozhun = pingfenbiaozhun;
    }

    /**
     * 获取：评分标准
     */
    public String getPingfenbiaozhun() {
        return pingfenbiaozhun;
    }


    /**
     * 设置：发布日期
     */

    public void setFaburiqi(Date faburiqi) {
        this.faburiqi = faburiqi;
    }

    /**
     * 获取：发布日期
     */
    public Date getFaburiqi() {
        return faburiqi;
    }

}
