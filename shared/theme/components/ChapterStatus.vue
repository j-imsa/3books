<script setup lang="ts">
import { useData } from 'vitepress'
const { frontmatter } = useData()
</script>

<template>
  <p v-if="frontmatter.status === 'draft' || frontmatter.optional" class="chapter-status">
    <span v-if="frontmatter.status === 'draft'" class="draft">در دست نگارش</span>
    <span v-if="frontmatter.optional">{{ frontmatter.optional }}</span>
  </p>
</template>

<style scoped>
.chapter-status {
  display: flex;
  gap: 8px;
  margin: 0 0 16px;
  font-size: 13px;
}
.chapter-status span {
  padding: 2px 10px;
  border-radius: 6px;
  background: var(--vp-c-default-soft);
  color: var(--vp-c-text-2);
}
.chapter-status .draft {
  background: var(--vp-c-warning-soft);
  color: var(--vp-c-warning-1);
}
</style>
