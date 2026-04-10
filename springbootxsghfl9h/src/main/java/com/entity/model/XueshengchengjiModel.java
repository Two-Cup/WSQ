package com.entity.model;

import com.entity.XueshengchengjiEntity;

import com.baomidou.mybatisplus.annotations.TableName;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;


/**
 * 学生成绩
 * 接收传参的实体类
 * （实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了）
 * 取自ModelAndView 的model名称
 *
 * @author
 * @email
 * @date 2030-03-21 14:55:01
 */
public class XueshengchengjiModel implements Serializable {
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
     * 项目成绩
     */

    private Double xiangmuchengji;

    /**
     * 录入时间
     */

    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date lurushijian;

    /**
     * 学生学号
     */

    private String xueshengxuehao;

    /**
     * 学生姓名
     */

    private String xueshengxingming;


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
     * 设置：项目成绩
     */

    public void setXiangmuchengji(Double xiangmuchengji) {
        this.xiangmuchengji = xiangmuchengji;
    }

    /**
     * 获取：项目成绩
     */
    public Double getXiangmuchengji() {
        return xiangmuchengji;
    }


    /**
     * 设置：录入时间
     */

    public void setLurushijian(Date lurushijian) {
        this.lurushijian = lurushijian;
    }

    /**
     * 获取：录入时间
     */
    public Date getLurushijian() {
        return lurushijian;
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

}
