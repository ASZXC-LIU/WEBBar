import {fileURLToPath, URL} from 'node:url'

import {defineConfig} from 'vite'
import vue from '@vitejs/plugin-vue'
//import vueDevTools from 'vite-plugin-vue-devtools'

// https://vite.dev/config/
export default defineConfig({
    plugins: [
        vue(),
        //vueDevTools(),
    ],
    resolve: {
        alias: {
            '@': fileURLToPath(new URL('./src', import.meta.url))
        },
    },
    server: { //配置代理
        port: 8083,
        proxy: {
            '/api': {
                target: 'http://localhost:8888', //后端服务器地址
                changeOrigin: true, //是否改变请求域名
                rewrite: (path) => path.replace(/^\/api/, '')//原请求路径中的api替换掉
            }
        }
    }
})
