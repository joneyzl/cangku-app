import { createStore } from 'vuex'

export default createStore({
  state: {
    user: null,
    token: localStorage.getItem('token') || '',
    menus: []
  },
  mutations: {
    setUser(state, user) {
      state.user = user
    },
    setToken(state, token) {
      state.token = token
      localStorage.setItem('token', token)
    },
    setMenus(state, menus) {
      state.menus = menus
    },
    logout(state) {
      state.user = null
      state.token = ''
      state.menus = []
      localStorage.removeItem('token')
    }
  },
  actions: {
    login({ commit }, userInfo) {
      // 模拟登录
      commit('setUser', userInfo)
      commit('setToken', 'mock-token')
    },
    logout({ commit }) {
      commit('logout')
    }
  },
  getters: {
    isLoggedIn: state => !!state.token,
    currentUser: state => state.user,
    menus: state => state.menus
  }
})