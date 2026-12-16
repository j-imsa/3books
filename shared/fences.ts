import type { MarkdownRenderer } from 'vitepress'

export function fences(md: MarkdownRenderer) {
  const original = md.renderer.rules.fence!

  md.renderer.rules.fence = (tokens, idx, options, env, self) => {
    const { info, content } = tokens[idx]
    const [, lang, rest] = info.trim().match(/^(\S*)\s*(.*)$/)!

    if (lang === 'mermaid') {
      return `<Mermaid code="${encodeURIComponent(content)}" />\n`
    }

    if (lang === 'algo') {
      const inline = (text: string) => md.renderInline(text, { ...env })
      const lines = content.trimEnd().split('\n').map((line) => {
        const text = line.trimStart()
        const depth = (line.length - text.length) / 2
        return `<li><span style="padding-left:${depth * 1.5}em">${inline(text)}</span></li>`
      })
      const title = rest ? `<div class="algo-title">${inline(rest)}</div>` : ''
      return `<div class="algo" dir="ltr" v-pre>${title}<ol>${lines.join('')}</ol></div>\n`
    }

    return original(tokens, idx, options, env, self)
  }
}
