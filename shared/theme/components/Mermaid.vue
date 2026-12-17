<script setup lang="ts">
import { onMounted, ref, useId, watch } from 'vue'
import { useData } from 'vitepress'

const props = defineProps<{ code: string }>()
const { isDark } = useData()
const id = `mermaid-${useId()}`.replace(/[^\w-]/g, '')
const svg = ref('')
const error = ref('')

async function render() {
  try {
    const { default: mermaid } = await import('mermaid')
    await document.fonts.ready
    mermaid.initialize({
      startOnLoad: false,
      theme: isDark.value ? 'dark' : 'neutral',
      fontFamily: getComputedStyle(document.body).fontFamily
    })
    svg.value = (await mermaid.render(id, decodeURIComponent(props.code))).svg
    error.value = ''
  } catch (e) {
    error.value = String(e)
  }
}

onMounted(render)
watch([isDark, () => props.code], render)
</script>

<template>
  <pre v-if="error" class="mermaid-error" dir="ltr">{{ error }}</pre>
  <div v-else class="mermaid-diagram" dir="ltr" v-html="svg" />
</template>

<style scoped>
.mermaid-diagram {
  margin: 24px 0;
  overflow-x: auto;
}
.mermaid-diagram :deep(svg) {
  margin-inline: auto;
}
.mermaid-diagram :deep(p) {
  line-height: inherit;
  unicode-bidi: plaintext;
}
.mermaid-error {
  color: var(--vp-c-danger-1);
  white-space: pre-wrap;
}
</style>
