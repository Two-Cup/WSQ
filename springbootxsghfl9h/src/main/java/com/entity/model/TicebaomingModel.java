package com.entity.model;

import com.entity.TicebaomingEntity;

import com.baomidou.mybatisplus.annotations.TableName;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;


/**
 * 体测报名
 * 接收传参的实体类
 * （实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了）
 * 取自ModelAndView 的model名称
 *
 * @author
 * @email
 * @date 2030-03-21 14:55:01
 */
public class TicebaomingModel implements Serializable {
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
     * 报名时间
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date baomingshijian;

    /**
     * 学生学号
     */

    private String xueshengxuehao;

    /**
     * 学生姓名
     */

    private String xueshengxingming;

    /**
     * 跨表用户id
     */

    private Long crossuserid;

    /**
     * 跨表主键id
     */

    private Long crossrefid;

    /**
     * 是否审核
     */

    private String sfsh;

    /**
     * 审核回复
     */

    private String shhf;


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
     * 设置：报名时间
     */

    public void setBaomingshijian(Date baomingshijian) {
        this.baomingshijian = baomingshijian;
    }

    /**
     * 获取：报名时间
     */
    public Date getBaomingshijian() {
        return baomingshijian;
    }


    /**
     * 设置：学生学号
     */

    public void setXueshengxuehao(String xueshengxuehao) {
        this.xueshengxuehao = xueshengxuehao;
    }

    /**
     * 获取：学生学号
     */
    public String getXueshengxuehao() {
        return xueshengxuehao;
    }


    /**
     * 设置：学生姓名
     */

    public void setXueshengxingming(String xueshengxingming) {
        this.xueshengxingming = xueshengxingming;
    }

    /**
     * 获取：学生姓名
     */
    public String getXueshengxingming() {
        return xueshengxingming;
    }


    /**
     * 设置：跨表用户id
     */

    public void setCrossuserid(Long crossuserid) {
        this.crossuserid = crossuserid;
    }

    /**
     * 获取：跨表用户id
     */
    public Long getCrossuserid() {
        return crossuserid;
    }


    /**
     * 设置：跨表主键id
     */

    public void setCrossrefid(Long crossrefid) {
        this.crossrefid = crossrefid;
    }

    /**
     * 获取：跨表主键id
     */
    public Long getCrossrefid() {
        return crossrefid;
    }


    /**
     * 设置：是否审核
     */

    public void setSfsh(String sfsh) {
        this.sfsh = sfsh;
    }

    /**
     * 获取：是否审核
     */
    public String getSfsh() {
        return sfsh;
    }


    /**
     * 设置：审核回复
     */

    public void setShhf(String shhf) {
        this.shhf = shhf;
    }

    /**
     * 获取：审核回复
     */
    public String getShhf() {
        return shhf;
    }

}
