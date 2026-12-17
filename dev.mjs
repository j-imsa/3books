import { spawn } from 'node:child_process'
import { connect } from 'node:net'
import { resolve } from 'node:path'
import { setTimeout as sleep } from 'node:timers/promises'
import { createServer } from 'vite'

const books = ['java-oop-book', 'data-structures-book', 'algorithm-design-book', 'companion-book']
const host = '127.0.0.1'
const firstPort = 51730
const vitepress = resolve('node_modules/vitepress/bin/vitepress.js')

function isOpen(port) {
  return new Promise((done) => {
    const socket = connect(port, host)
    socket.once('connect', () => done(true)).once('error', () => done(false))
    socket.once('connect', () => socket.destroy())
  })
}

const proxy = {}
const servers = []
process.on('exit', () => servers.forEach((server) => server.kill()))
process.on('SIGINT', () => process.exit())
process.on('SIGTERM', () => process.exit())

for (const [i, book] of books.entries()) {
  const port = firstPort + i
  if (await isOpen(port)) {
    console.error(`پورت ${port} اشغال است؛ احتمالاً bun run dev در ترمینال دیگری باز است.`)
    process.exit(1)
  }
  const args = [vitepress, 'dev', `${book}/docs`, '--host', host, '--port', port, '--strictPort']
  const server = spawn(process.execPath, args, { stdio: ['ignore', 'ignore', 'inherit'] })
  server.on('exit', (code) => {
    console.error(`سرور ${book} متوقف شد.`)
    process.exit(code ?? 1)
  })
  servers.push(server)
  proxy[`/${book}`] = { target: `http://${host}:${port}`, ws: true }
}

for (const i of books.keys()) {
  while (!(await isOpen(firstPort + i))) await sleep(200)
}

const site = await createServer({ root: 'site', configFile: false, appType: 'mpa', server: { proxy } })
await site.listen()
site.printUrls()
