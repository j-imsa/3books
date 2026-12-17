import { execFileSync } from 'node:child_process'
import { cpSync, rmSync } from 'node:fs'
import { resolve } from 'node:path'

const books = ['java-oop-book', 'data-structures-book', 'algorithm-design-book', 'companion-book']
const dist = resolve('dist')
const vitepress = resolve('node_modules/vitepress/bin/vitepress.js')

rmSync(dist, { recursive: true, force: true })
cpSync('site', dist, { recursive: true })
for (const book of books) {
  const args = [vitepress, 'build', `${book}/docs`, '--outDir', `${dist}/${book}`]
  execFileSync(process.execPath, args, { stdio: 'inherit' })
}
