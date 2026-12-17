import { readdirSync, readFileSync } from 'node:fs'
import type { MarkdownRenderer } from 'vitepress'

const curriculum = new URL('../CURRICULUM.md', import.meta.url)
const topics = new URL('../companion-book/docs/topics/', import.meta.url)
const courses: Record<string, string> = {
  OOP: 'شی‌گرایی با جاوا',
  DS: 'ساختمان داده‌ها',
  ALG: 'طراحی الگوریتم‌ها'
}

interface Skill {
  title: string
  path: string
  week: string
}

function readWeeks() {
  const rows = readFileSync(curriculum, 'utf8').matchAll(/^\| `([A-Z]\d+)` \| .+ \| `([A-Z]+)-(\d+)` \|$/gm)
  return new Map(
    Array.from(rows, ([, code, course, week]) => [
      code,
      `${courses[course]}، هفته‌ی ${Number(week).toLocaleString('fa-IR')}`
    ])
  )
}

function readSkills() {
  const weeks = readWeeks()
  const skills = new Map<string, Skill>()
  for (const file of readdirSync(topics)) {
    const path = `topics/${file.replace(/\.md$/, '')}`
    const headings = readFileSync(new URL(file, topics), 'utf8').matchAll(/^## (.+) \{#([a-z]\d+)\}$/gm)
    for (const [, title, id] of headings) {
      const code = id.toUpperCase()
      const week = weeks.get(code)
      if (!week) throw new Error(`${file}: مهارت ${code} در CURRICULUM.md نیست`)
      skills.set(code, { title, path: `${path}#${id}`, week })
    }
  }
  for (const code of weeks.keys()) {
    if (!skills.has(code)) throw new Error(`مهارت ${code} در کتاب همراه بخشی ندارد`)
  }
  return skills
}

export function skillLinks(md: MarkdownRenderer, companion: string) {
  const skills = readSkills()

  md.core.ruler.push('skill_links', (state) => {
    for (let i = state.tokens.length - 1; i >= 0; i--) {
      const token = state.tokens[i]
      const taught = token.type === 'heading_open' && skills.get(token.attrGet('id')?.toUpperCase() ?? '')
      if (taught) {
        const note = new state.Token('html_block', '', 0)
        note.content = `<p class="skill-week">${taught.week}</p>\n`
        state.tokens.splice(i + 3, 0, note)
      }

      const children = token.children ?? []
      for (let j = children.length - 1; j >= 0; j--) {
        const href = children[j].type === 'link_open' && children[j].attrGet('href')
        if (!href || !href.startsWith('skill:')) continue
        const code = href.slice('skill:'.length)
        const skill = skills.get(code)
        if (!skill) throw new Error(`${state.env.relativePath}: مهارت ${code} وجود ندارد`)
        children[j].attrSet('href', `${companion}${skill.path}`)
        children[j].attrSet('target', '_blank')
        if (children[j + 1].type === 'link_close') {
          children.splice(j + 1, 0, ...md.parseInline(skill.title, {})[0].children!)
        }
      }
    }
  })
}
