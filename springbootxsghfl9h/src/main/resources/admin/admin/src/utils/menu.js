const menu = {
    list() {
        return [{
            "backMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-similar",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "学生",
                    "menuJump": "列表",
                    "tableName": "xuesheng"
                }], "menu": "学生管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-goodsnew",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "教师",
                    "menuJump": "列表",
                    "tableName": "jiaoshi"
                }], "menu": "教师管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "报名"],
                    "appFrontIcon": "cuIcon-taxi",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "体测项目",
                    "menuJump": "列表",
                    "tableName": "ticexiangmu"
                }], "menu": "体测项目管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-shop",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "项目类型",
                    "menuJump": "列表",
                    "tableName": "xiangmuleixing"
                }], "menu": "项目类型管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "成绩录入"],
                    "appFrontIcon": "cuIcon-rank",
                    "buttons": ["查看", "删除", "成绩录入", "审核"],
                    "menu": "体测报名",
                    "menuJump": "列表",
                    "tableName": "ticebaoming"
                }], "menu": "体测报名管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "成绩统计", "首页总数", "首页统计"],
                    "appFrontIcon": "cuIcon-rank",
                    "buttons": ["查看", "删除", "首页总数", "首页统计", "修改"],
                    "menu": "学生成绩",
                    "menuJump": "列表",
                    "tableName": "xueshengchengji"
                }], "menu": "学生成绩管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-group",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "交流论坛",
                    "tableName": "forum"
                }], "menu": "交流论坛"
            }, {
                "child": [{
                    "allButtons": ["查看", "修改", "回复", "删除"],
                    "appFrontIcon": "cuIcon-message",
                    "buttons": ["查看", "回复", "删除"],
                    "menu": "留言反馈",
                    "tableName": "messages"
                }], "menu": "留言反馈"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-addressbook",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "论坛分类",
                    "tableName": "forumtype"
                }], "menu": "论坛分类管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-medal",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "轮播图管理",
                    "tableName": "config"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-news",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "公告信息分类",
                    "tableName": "newstype"
                }, {
                    "allButtons": ["新增", "查看", "修改", "删除"],
                    "appFrontIcon": "cuIcon-news",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "公告信息",
                    "tableName": "news"
                }], "menu": "系统管理"
            }],
            "frontMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "报名"],
                    "appFrontIcon": "cuIcon-form",
                    "buttons": ["查看", "报名"],
                    "menu": "体测项目列表",
                    "menuJump": "列表",
                    "tableName": "ticexiangmu"
                }], "menu": "体测项目模块"
            }],
            "hasBackLogin": "是",
            "hasBackRegister": "否",
            "hasFrontLogin": "否",
            "hasFrontRegister": "否",
            "roleName": "管理员",
            "tableName": "users"
        }, {
            "backMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "成绩录入"],
                    "appFrontIcon": "cuIcon-rank",
                    "buttons": ["查看", "删除"],
                    "menu": "体测报名",
                    "menuJump": "列表",
                    "tableName": "ticebaoming"
                }], "menu": "体测报名管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "成绩统计", "首页总数", "首页统计"],
                    "appFrontIcon": "cuIcon-rank",
                    "buttons": ["查看"],
                    "menu": "学生成绩",
                    "menuJump": "列表",
                    "tableName": "xueshengchengji"
                }], "menu": "学生成绩管理"
            }],
            "frontMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "报名"],
                    "appFrontIcon": "cuIcon-form",
                    "buttons": ["查看", "报名"],
                    "menu": "体测项目列表",
                    "menuJump": "列表",
                    "tableName": "ticexiangmu"
                }], "menu": "体测项目模块"
            }],
            "hasBackLogin": "否",
            "hasBackRegister": "否",
            "hasFrontLogin": "是",
            "hasFrontRegister": "是",
            "roleName": "学生",
            "tableName": "xuesheng"
        }, {
            "backMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "报名"],
                    "appFrontIcon": "cuIcon-taxi",
                    "buttons": ["新增", "查看", "修改", "删除"],
                    "menu": "体测项目",
                    "menuJump": "列表",
                    "tableName": "ticexiangmu"
                }], "menu": "体测项目管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "审核", "成绩录入"],
                    "appFrontIcon": "cuIcon-rank",
                    "buttons": ["查看", "删除", "审核", "成绩录入"],
                    "menu": "体测报名",
                    "menuJump": "列表",
                    "tableName": "ticebaoming"
                }], "menu": "体测报名管理"
            }, {
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "成绩统计", "首页总数", "首页统计"],
                    "appFrontIcon": "cuIcon-rank",
                    "buttons": ["查看", "修改", "删除", "首页总数", "首页统计"],
                    "menu": "学生成绩",
                    "menuJump": "列表",
                    "tableName": "xueshengchengji"
                }], "menu": "学生成绩管理"
            }],
            "frontMenu": [{
                "child": [{
                    "allButtons": ["新增", "查看", "修改", "删除", "报名"],
                    "appFrontIcon": "cuIcon-form",
                    "buttons": ["查看", "报名"],
                    "menu": "体测项目列表",
                    "menuJump": "列表",
                    "tableName": "ticexiangmu"
                }], "menu": "体测项目模块"
            }],
            "hasBackLogin": "是",
            "hasBackRegister": "是",
            "hasFrontLogin": "否",
            "hasFrontRegister": "否",
            "roleName": "教师",
            "tableName": "jiaoshi"
        }]
    }
}
export default menu;
