import { h } from 'vue'
import type { Theme } from 'vitepress'
import DefaultTheme from 'vitepress/theme-without-fonts'
import '@fontsource-variable/vazirmatn/wght.css'
import '@fontsource-variable/jetbrains-mono/wght.css'
import './style.css'
import ChapterStatus from './components/ChapterStatus.vue'
import Mermaid from './components/Mermaid.vue'

export default {
  extends: DefaultTheme,
  Layout: () => h(DefaultTheme.Layout, null, { 'doc-before': () => h(ChapterStatus) }),
  enhanceApp({ app }) {
    app.component('Mermaid', Mermaid)
  }
} satisfies Theme
