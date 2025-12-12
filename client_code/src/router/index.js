import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import login from '../views/pages/login.vue'
import newsList from '@/views/pages/news/list'
import xueshengList from '@/views/pages/xuesheng/list'
import xueshengDetail from '@/views/pages/xuesheng/formModel'
import xueshengAdd from '@/views/pages/xuesheng/formAdd'
import xueshengRegister from '@/views/pages/xuesheng/register'
import xueshengCenter from '@/views/pages/xuesheng/center'
import qingjiashenqingList from '@/views/pages/qingjiashenqing/list'
import qingjiashenqingDetail from '@/views/pages/qingjiashenqing/formModel'
import qingjiashenqingAdd from '@/views/pages/qingjiashenqing/formAdd'
import qiandaodakaList from '@/views/pages/qiandaodaka/list'
import qiandaodakaDetail from '@/views/pages/qiandaodaka/formModel'
import qiandaodakaAdd from '@/views/pages/qiandaodaka/formAdd'
import shenqingshixiList from '@/views/pages/shenqingshixi/list'
import shenqingshixiDetail from '@/views/pages/shenqingshixi/formModel'
import shenqingshixiAdd from '@/views/pages/shenqingshixi/formAdd'
import gonggaoxinxiList from '@/views/pages/gonggaoxinxi/list'
import gonggaoxinxiDetail from '@/views/pages/gonggaoxinxi/formModel'
import gonggaoxinxiAdd from '@/views/pages/gonggaoxinxi/formAdd'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'newsList',
			component: newsList
		}
		, {
			path: 'xueshengList',
			component: xueshengList
		}, {
			path: 'xueshengDetail',
			component: xueshengDetail
		}, {
			path: 'xueshengAdd',
			component: xueshengAdd
		}
		, {
			path: 'xueshengCenter',
			component: xueshengCenter
		}
		, {
			path: 'qingjiashenqingList',
			component: qingjiashenqingList
		}, {
			path: 'qingjiashenqingDetail',
			component: qingjiashenqingDetail
		}, {
			path: 'qingjiashenqingAdd',
			component: qingjiashenqingAdd
		}
		, {
			path: 'qiandaodakaList',
			component: qiandaodakaList
		}, {
			path: 'qiandaodakaDetail',
			component: qiandaodakaDetail
		}, {
			path: 'qiandaodakaAdd',
			component: qiandaodakaAdd
		}
		, {
			path: 'shenqingshixiList',
			component: shenqingshixiList
		}, {
			path: 'shenqingshixiDetail',
			component: shenqingshixiDetail
		}, {
			path: 'shenqingshixiAdd',
			component: shenqingshixiAdd
		}
		, {
			path: 'gonggaoxinxiList',
			component: gonggaoxinxiList
		}, {
			path: 'gonggaoxinxiDetail',
			component: gonggaoxinxiDetail
		}, {
			path: 'gonggaoxinxiAdd',
			component: gonggaoxinxiAdd
		}
		]
	},
	{
		path: '/login',
		component: login
	}
	,{
		path: '/xueshengRegister',
		component: xueshengRegister
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})

export default router
