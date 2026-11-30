/// <reference types="vitest" />
import { defineConfig, loadEnv } from 'vite';
import vue from '@vitejs/plugin-vue';

// 开发态后端地址：读 .env.development 的 GROMA_BACKEND（本机 18282，避开 orpl-backend 占用的 8080）；
// 命令行环境变量 GROMA_BACKEND 优先于 env 文件
export default defineConfig(({ mode }) => {
  const env = loadEnv(mode, process.cwd(), '');
  const backendOrigin = env.GROMA_BACKEND || 'http://127.0.0.1:18282';

  return {
    plugins: [vue()],
    server: {
      proxy: {
        // REST 同源前缀（runtimeEnv.ts），后端控制器直接挂在根路径，无需 rewrite
        '/api': { target: backendOrigin, changeOrigin: true },
        // WebSocket：/ws/debug/{sessionId}、/ws/groma/{model}/{scene}/{session}
        '/ws': { target: backendOrigin, ws: true, changeOrigin: true }
      }
    },
    build: {
      target: 'es2022',
      sourcemap: false,
      rollupOptions: {
        output: {
          manualChunks: {
            'vendor-vue': ['vue', 'pinia'],
            'vendor-ui': ['element-plus'],
            'vendor-graph': ['@antv/x6'],
            'vendor-3d': ['three', 'pixi.js']
          }
        }
      }
    },
    test: {
      environment: 'jsdom'
    }
  };
});
