package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 学生成绩
 * 数据库通用操作实体类（普通增删改查）
 *
 * @author
 * @email
 * @date 2030-03-21 14:55:01
 */
@TableName("xueshengchengji")
public class XueshengchengjiEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;


    public XueshengchengjiEntity() {

    }

    public XueshengchengjiEntity(T t) {
        try {
            BeanUtils.copyProperties(this, t);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    /**
     * 主键id
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 项目名称
     */

    private String xiangmumingcheng;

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


    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date addtime;

    public Date getAddtime() {
        return addtime;
    }

    public void setAddtime(Date addtime) {
        this.addtime = addtime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    /**
     * 设置：项目名称
     */
    public void setXiangmumingcheng(String xiangmumingcheng) {
        this.xiangmumingcheng = xiangmumingcheng;
    }

    /**
     * 获取：项目名称
     */
    public String getXiangmumingcheng() {
        return xiangmumingcheng;
    }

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
