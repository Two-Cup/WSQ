const base = {
    get() {
        return {
            url : "http://localhost:8080/springbootxsghfl9h/",
            name: "springbootxsghfl9h",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springbootxsghfl9h/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "小学生身体素质测评管理系统"
        } 
    }
}
export default base
