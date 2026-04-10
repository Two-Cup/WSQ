export default {
	baseUrl: 'http://localhost:8080/springbootxsghfl9h/',
	name: '/springbootxsghfl9h',
	indexNav: [
		{
			name: '体测项目',
			url: '/index/ticexiangmu',
		},
		{
			name: '交流论坛',
			url: '/index/forum'
		}, 
		{
			name: '公告信息',
			url: '/index/news'
		},
		{
			name: '留言反馈',
			url: '/index/messages'
		},
	],
	cateList: [
		{
			name: '交流论坛',
			refTable: 'forumtype',
			refColumn: 'typename',
		},
		{
			name: '公告信息',
			refTable: 'newstype',
			refColumn: 'typename',
		},
	]
}
