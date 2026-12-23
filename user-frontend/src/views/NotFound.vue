<template>
  <div class="nf">
    <div class="nf-inner">
      <div class="nf-code">404</div>
      <h2>这一页，尚未载入文脉</h2>
      <p class="muted">你访问的页面不存在或已被移动，不妨换个方向继续探索。</p>
      <div class="nf-acts">
        <router-link to="/" class="btn btn-primary">返回首页</router-link>
        <router-link to="/culture" class="btn btn-ghost">浏览文化目录</router-link>
      </div>
    </div>
  </div>
</template>

<script setup></script>

<style scoped>
.nf {
  min-height: calc(100vh - var(--header-h) - 260px);
  display: grid;
  place-items: center;
  padding: 80px 20px;
}
.nf-inner { text-align: center; max-width: 480px; }
.nf-code {
  font-family: var(--font-serif);
  font-size: 132px;
  font-weight: 700;
  line-height: 1;
  background: linear-gradient(140deg, var(--cinnabar), var(--gold));
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
  letter-spacing: 0.06em;
}
.nf h2 { margin-top: 12px; font-size: 26px; letter-spacing: 0.08em; }
.nf p { margin-top: 14px; font-size: 14.5px; }
.nf-acts { margin-top: 30px; display: flex; gap: 14px; justify-content: center; }
</style>
