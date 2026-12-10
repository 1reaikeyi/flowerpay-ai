import { fileURLToPath, URL } from 'node:url'

import { defineConfig, loadEnv } from 'vite'
import vue from '@vitejs/plugin-vue'
import vueDevTools from 'vite-plugin-vue-devtools'


export default defineConfig(({ mode }) => {
  // https://vite.dev/config/
  // 读取 .env.development / .env.production 中的代理目标
  const env = loadEnv(mode, import.meta.dirname, '')

  return {
    plugins: [
      vue(),
      vueDevTools(),
    ],
    resolve: {
      alias: {
        '@': fileURLToPath(new URL('./src', import.meta.url))
      },
    },

    // 全局注入 SCSS 变量（使用 @use 替代已弃用的 @import）
    // _theme.scss 集中了系统色板 + 主题色 + iOS 设计令牌，全局共享
    css: {
      preprocessorOptions: {
        scss: {
          additionalData: `@use "@/assets/styles/_theme" as *;`,
          quietDeps: true
        }
      }
    },
    server: {
      proxy: {
        '/ai': {
          target: env.VITE_AI_TARGET,
          changeOrigin: true,
          rewrite: (path) => path.replace(/^\/ai/, '')
        },
        '/api': {
          target: env.VITE_API_TARGET,
          changeOrigin: true,
          rewrite: (path) => path.replace(/^\/api/, '')
        },
        '/image': {
          target: env.VITE_IMAGE_TARGET,
          changeOrigin: true,
          rewrite: (path) => path.replace(/^\/image/, '')
        }
      }
    }
  }
})
