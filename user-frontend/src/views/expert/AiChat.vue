<template>
  <div class="container ai-page">
    <div class="page-hero">
      <h1>AI 文化问答</h1>
      <p class="sub">关于传统文化、非遗与文物，尽管问我</p>
    </div>

    <div class="ai-tip card">
      💡 优先回答传统文化、非遗、文物与地方文化相关问题
    </div>

    <div class="chat card">
      <div ref="bodyRef" class="chat-body">
        <div v-for="(m, i) in messages" :key="i" class="msg" :class="m.role">
          <CoverImage
            v-if="m.role === 'ai'"
            round
            class="msg-avatar"
            seed="AI助手"
            label="AI"
          />
          <div class="bubble">
            <span class="txt">{{ m.content }}</span>
            <router-link v-if="m.link" to="/expert" class="bubble-link">前往专家交流区 →</router-link>
          </div>
        </div>
        <div v-if="thinking" class="msg ai">
          <CoverImage round class="msg-avatar" seed="AI助手" label="AI" />
          <div class="bubble typing">
            <span class="dot"></span><span class="dot"></span><span class="dot"></span>
          </div>
        </div>
      </div>

      <div class="chat-foot">
        <el-input
          v-model="input"
          size="large"
          placeholder="输入你的问题，回车发送"
          @keyup.enter="send"
        />
        <button class="btn btn-primary" :disabled="thinking || !input.trim()" @click="send">发送</button>
      </div>
    </div>

    <div class="ai-actions">
      <button class="btn btn-ghost" @click="clearChat">清空对话</button>
      <router-link to="/expert" class="btn btn-gold">前往专家交流区</router-link>
    </div>
  </div>
</template>

<script setup>
import { ref, nextTick, watch, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import CoverImage from '@/components/CoverImage.vue'

const STORAGE_KEY = 'uc_ai_history'

const WELCOME = {
  role: 'ai',
  content: '你好，我是文化小助手。可以问我关于非物质文化遗产、传统技艺、文物与地方文化的问题。',
  link: false
}

// 本地预设问答对（模拟实现，预留接入真实 AI 服务）
const knowledgeBase = [
  {
    q: ['非物质文化遗产', '非遗', '什么是非遗'],
    a: '非物质文化遗产指各族人民世代相传、并视为其文化遗产组成部分的各种传统文化表现形式，如传统技艺、口头文学、表演艺术、民俗节庆、传统医药等。它与有形的文物不同，强调的是「活态传承」的人与技艺，例如剪纸、皮影戏、昆曲等。'
  },
  {
    q: ['青花瓷', '青花', '瓷器'],
    a: '青花瓷是一种以钴料在瓷胎上绘画、再罩透明釉高温一次烧成的釉下彩瓷。它发色青翠明艳，纹饰以蓝白相间著称，具有不褪色、不剥落的特点。元代景德镇青花技艺成熟，明清时期达到鼎盛，纹样常见缠枝莲、云龙、人物故事等。'
  },
  {
    q: ['二十四节气', '节气'],
    a: '二十四节气是中国古人根据太阳周年运动规律制定的时间知识体系，用来指导农事与生活，每个节气约十五天，如立春、清明、夏至、霜降等。它反映了季节、物候与气候的变化，2016 年被列入联合国教科文组织人类非物质文化遗产代表作名录。'
  },
  {
    q: ['京剧脸谱', '脸谱', '京剧'],
    a: '京剧脸谱用不同的色彩和图案来表现人物的性格与身份。红脸多表示忠勇正直（如关羽），黑脸表示刚直勇猛（如张飞、包拯），白脸多表示奸诈（如曹操），蓝脸、绿脸则常表现勇猛或草莽人物，金银脸多用于神佛。'
  },
  {
    q: ['榫卯', '榫卯结构'],
    a: '榫卯是中国传统木作中不用钉子、以凸凹咬合连接构件的工艺，「榫」为凸出部分，「卯」为凹入部分，二者相互嵌合使结构牢固且富有弹性。它广泛用于古建筑、家具之中，体现了「以柔克刚」的营造智慧，是中式木结构建筑的重要特征。'
  },
  {
    q: ['剪纸', '窗花'],
    a: '剪纸是用剪刀或刻刀在纸上剪刻出图案的传统民间艺术，常用于节庆装饰与民俗活动，如窗花、喜花、门笺等。题材多取吉祥寓意，如花鸟鱼虫、福禄寿喜。它历史悠久、流传广泛，已被列入人类非物质文化遗产代表作名录。'
  },
  {
    q: ['春节', '过年', '年俗'],
    a: '春节是中国最重要的传统节日，由上古岁首祭祀演变而来，习俗包括贴春联、守岁、拜年、放鞭炮、发压岁钱等，讲究阖家团圆。它承载着辞旧迎新、祈福纳祥的文化内涵，是中华民族最具代表性的传统节日。'
  },
  {
    q: ['端午', '屈原', '粽子'],
    a: '端午节在农历五月初五，起源于对龙图腾的崇拜与纪念屈原等说法，习俗有赛龙舟、吃粽子、挂艾草菖蒲、佩香囊等。2009 年，端午节成为中国首个入选联合国教科文组织人类非物质文化遗产代表作名录的节日。'
  },
  {
    q: ['书法', '汉字', '毛笔'],
    a: '中国书法是以毛笔书写汉字的艺术，讲究用笔、结体、章法与气韵，兼有实用与审美价值。主要书体有篆、隶、楷、行、草等，历代名家如王羲之、颜真卿、柳公权等留下了大量经典碑帖。'
  },
  {
    q: ['长城'],
    a: '长城是中国古代为抵御北方游牧民族而修筑的军事防御工程，始建于春秋战国，秦代连缀连接，明代大规模砖石修筑，形成今日所见规模。它不仅有城墙，还包含关隘、烽火台、城堡等体系，被誉为世界建筑史上的奇迹。'
  },
  {
    q: ['丝绸之路', '丝路', '一带一路'],
    a: '丝绸之路是古代连接中国与中亚、西亚乃至欧洲的贸易与文化交流通道，因中国丝绸经此西传而得名。它始于汉代张骞出使西域，促进了东西方的商品、宗教、艺术与科技交流，是文明互鉴的重要见证。'
  },
  {
    q: ['茶文化', '茶道', '喝茶'],
    a: '中国茶文化源远流长，包含种茶、制茶、品茶及茶礼、茶道等丰富内容。唐代陆羽《茶经》是最早的茶学专著，饮茶讲究「和、静、怡、真」。2022 年，「中国传统制茶技艺及其相关习俗」被列入人类非物质文化遗产代表作名录。'
  },
  {
    q: ['中医', '针灸', '中药'],
    a: '中医是中国传统医学体系，以阴阳五行、脏腑经络等理论为基础，通过望闻问切诊断，用中药、针灸、推拿、导引等方法调理身体。针灸以针刺与艾灸刺激穴位来防治疾病，2010 年被列入人类非物质文化遗产代表作名录。'
  },
  {
    q: ['皮影戏', '皮影'],
    a: '皮影戏是用兽皮或纸板雕刻成人物剪影、借灯光在幕布上表演的传统戏剧形式，演员在幕后操纵并配以唱腔和乐器。它集雕刻、绘画、说唱、表演于一体，2011 年被列入人类非物质文化遗产代表作名录。'
  },
  {
    q: ['刺绣', '苏绣', '蜀绣'],
    a: '刺绣是用针线在织物上绣制图案的传统手工艺，中国著名绣种有苏绣、湘绣、粤绣、蜀绣「四大名绣」。其中苏绣以针法细腻、色彩雅致著称，题材多取花鸟山水，是国家级非物质文化遗产。'
  },
  {
    q: ['兵马俑', '秦始皇陵'],
    a: '兵马俑是秦始皇陵的陪葬坑，出土大量陶制将士、战马与战车，规模宏大、阵容严整，被誉为「世界第八大奇迹」。它真实再现了秦代军队的编制与装备，是研究秦代军事、艺术与工艺的重要实物资料。'
  }
]

const FALLBACK = '抱歉，这个问题我暂时无法回答，您可以换个说法，或前往专家交流区向认证专家提问。'

const messages = ref([])
const input = ref('')
const thinking = ref(false)
const bodyRef = ref()

function loadHistory() {
  try {
    const raw = localStorage.getItem(STORAGE_KEY)
    const data = raw ? JSON.parse(raw) : null
    messages.value = Array.isArray(data) && data.length ? data : [{ ...WELCOME }]
  } catch (e) {
    messages.value = [{ ...WELCOME }]
  }
}

function saveHistory() {
  try {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(messages.value))
  } catch (e) {
    // 忽略本地存储异常
  }
}

function matchAnswer(text) {
  const q = String(text || '').toLowerCase()
  let best = null
  let bestScore = 0
  knowledgeBase.forEach((item) => {
    let score = 0
    item.q.forEach((kw) => {
      if (q.includes(String(kw).toLowerCase())) score += 1
    })
    if (score > bestScore) {
      bestScore = score
      best = item
    }
  })
  return best
}

async function scrollToBottom() {
  await nextTick()
  const el = bodyRef.value
  if (el) el.scrollTop = el.scrollHeight
}

function send() {
  const text = input.value.trim()
  if (!text || thinking.value) return
  messages.value.push({ role: 'user', content: text, link: false })
  input.value = ''
  saveHistory()
  scrollToBottom()

  thinking.value = true
  scrollToBottom()
  setTimeout(() => {
    const hit = matchAnswer(text)
    messages.value.push(
      hit
        ? { role: 'ai', content: hit.a, link: false }
        : { role: 'ai', content: FALLBACK, link: true }
    )
    thinking.value = false
    saveHistory()
    scrollToBottom()
  }, 600)
}

function clearChat() {
  ElMessageBox.confirm('确定要清空当前对话记录吗？', '提示', { type: 'warning' })
    .then(() => {
      messages.value = [{ ...WELCOME }]
      saveHistory()
      ElMessage.success('对话已清空')
    })
    .catch(() => {})
}

watch(() => messages.value.length, scrollToBottom)

onMounted(() => {
  loadHistory()
  scrollToBottom()
})
</script>

<style scoped>
.ai-page { padding-bottom: 20px; }
.ai-tip {
  padding: 14px 20px;
  font-size: 13.5px;
  color: var(--ink-soft);
  margin-bottom: 20px;
}
.chat {
  padding: 0;
  overflow: hidden;
}
.chat-body {
  height: 460px;
  overflow-y: auto;
  padding: 24px 26px;
  display: flex;
  flex-direction: column;
  gap: 18px;
  background: var(--paper-3);
}
.msg { display: flex; gap: 12px; align-items: flex-start; }
.msg.user { flex-direction: row-reverse; }
.msg-avatar { width: 40px; height: 40px; flex-shrink: 0; }
.bubble {
  max-width: 72%;
  padding: 12px 16px;
  border-radius: 14px;
  font-size: 14.5px;
  line-height: 1.8;
  background: var(--paper-2);
  border: 1px solid var(--line);
  color: var(--ink-soft);
}
.msg.user .bubble {
  background: linear-gradient(135deg, var(--cinnabar), var(--cinnabar-2));
  color: #fff8ef;
  border-color: transparent;
}
.bubble-link {
  display: inline-block;
  margin-top: 8px;
  color: var(--cinnabar);
  font-size: 13.5px;
}
.typing { display: flex; align-items: center; gap: 5px; }
.typing .dot {
  width: 7px;
  height: 7px;
  border-radius: 50%;
  background: var(--ink-mute);
  animation: blink 1.2s infinite ease-in-out;
}
.typing .dot:nth-child(2) { animation-delay: 0.2s; }
.typing .dot:nth-child(3) { animation-delay: 0.4s; }
@keyframes blink {
  0%, 80%, 100% { opacity: 0.25; }
  40% { opacity: 1; }
}
.chat-foot {
  display: flex;
  gap: 12px;
  padding: 16px 20px;
  border-top: 1px solid var(--line);
  background: var(--paper-2);
}
.chat-foot .btn { padding: 0 30px; }
.ai-actions {
  margin-top: 20px;
  display: flex;
  gap: 14px;
  justify-content: flex-end;
}
</style>
