import { defineBook } from '../../../shared/config'
import { book } from './book'

export default defineBook(book, new URL('../', import.meta.url))
