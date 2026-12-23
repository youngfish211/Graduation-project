<template>
  <footer class="app-footer">
    <div class="container inner">
      <div class="col brand-col">
        <div class="brand">
          <span class="seal">文</span>
          <b>传统文化传承平台</b>
        </div>
        <p class="desc">
          以数字技术守护城市文脉，让传统文化可看、可学、可参与、可传承。
          汇聚文化目录、非遗技艺、数字展馆、专家智慧与文创好物。
        </p>
        <div class="socials">
          <span v-for="s in socials" :key="s" class="social">{{ s }}</span>
        </div>
      </div>

      <div class="col">
        <h4>文化探索</h4>
        <router-link to="/culture">文化目录</router-link>
        <router-link to="/intangible">非遗展示</router-link>
        <router-link to="/map">文化地图</router-link>
        <router-link to="/museum">数字文化展馆</router-link>
      </div>

      <div class="col">
        <h4>互动参与</h4>
        <router-link to="/expert">专家交流</router-link>
        <router-link to="/expert/ai">AI 问答</router-link>
        <router-link to="/community">文化社区</router-link>
        <router-link to="/event">文化活动</router-link>
      </div>

      <div class="col">
        <h4>文创与个人</h4>
        <router-link to="/mall">文创商城</router-link>
        <router-link to="/expert/apply">申请入驻</router-link>
        <router-link to="/user/profile">个人中心</router-link>
        <router-link to="/user/favorites">我的收藏</router-link>
      </div>
    </div>

    <div class="bottom">
      <div class="container bottom-inner">
        <span>© {{ year }} 传统文化传承平台 · 数字文化传承实验项目</span>
        <span class="muted">本平台内容仅供学习研究与文化传播使用</span>
      </div>
    </div>
  </footer>
</template>

<script setup>
const year = new Date().getFullYear()
const socials = ['微信公众号', '小程序', '视频号', '百科词条']
</script>

<style scoped>
.app-footer {
  margin-top: 72px;
  background: linear-gradient(180deg, rgba(36, 31, 26, 0.02), rgba(36, 31, 26, 0.06));
  border-top: 1px solid var(--line);
}
.inner {
  display: grid;
  grid-template-columns: 1.6fr repeat(3, 1fr);
  gap: 40px;
  padding-top: 52px;
  padding-bottom: 40px;
}
.brand {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 16px;
}
.brand b {
  font-family: var(--font-serif);
  font-size: 18px;
  letter-spacing: 0.06em;
}
.seal {
  width: 36px;
  height: 36px;
  border-radius: 9px;
  display: grid;
  place-items: center;
  font-family: var(--font-serif);
  font-size: 20px;
  font-weight: 700;
  color: #fff8ef;
  background: linear-gradient(140deg, var(--cinnabar), #7d2019);
}
.desc {
  color: var(--ink-mute);
  font-size: 13.5px;
  line-height: 1.9;
  max-width: 420px;
}
.socials {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-top: 18px;
}
.social {
  font-size: 12.5px;
  padding: 4px 12px;
  border-radius: 999px;
  background: var(--paper-2);
  border: 1px solid var(--line);
  color: var(--ink-soft);
}
.col h4 {
  font-size: 15.5px;
  margin-bottom: 16px;
}
.col a {
  display: block;
  color: var(--ink-mute);
  font-size: 13.5px;
  padding: 5px 0;
  transition: color 0.2s, padding-left 0.2s;
}
.col a:hover {
  color: var(--cinnabar);
  padding-left: 5px;
}
.bottom {
  border-top: 1px solid var(--line);
  padding: 18px 0;
}
.bottom-inner {
  display: flex;
  align-items: center;
  justify-content: space-between;
  flex-wrap: wrap;
  gap: 10px;
  font-size: 12.5px;
  color: var(--ink-mute);
}
@media (max-width: 900px) {
  .inner { grid-template-columns: 1fr 1fr; gap: 28px; }
}
</style>
