package com.example.thread

import java.util.*
import kotlin.concurrent.thread

class ProducerConsumer(private val maxSize: Int = 5) {

    private val queue = LinkedList<Int>()
    private val lock = Object() // Создаем объект для синхронизации
    private var isRunning = true

    fun start() {
        val producer = createProducer()
        val consumer = createConsumer()

        thread {
            Thread.sleep(10000)
            stop()
        }

        producer.join()
        consumer.join()
    }

    fun stop() {
        synchronized(lock) {
            isRunning = false
            lock.notifyAll()
        }
    }

    private fun createProducer(): Thread {
        return thread {
            var count = 0
            while (isRunning && count < 20) {
                try {
                    produce(++count)
                    Thread.sleep(500)
                } catch (e: InterruptedException) {
                    break
                }
            }
            println("Producer завершил работу")
        }
    }

    private fun createConsumer(): Thread {
        return thread {
            while (isRunning || queue.isNotEmpty()) {
                try {
                    consume()
                    Thread.sleep(1000)
                } catch (e: InterruptedException) {
                    break
                }
            }
            println("Consumer завершил работу")
        }
    }

    private fun produce(item: Int) {
        synchronized(lock) {
            while (queue.size >= maxSize && isRunning) {
                println("Producer: Очередь полная, жду...")
                lock.wait()
            }

            if (!isRunning) return

            queue.add(item)
            println("Producer → $item [очередь: ${queue.size}]")
            lock.notifyAll()
        }
    }

    private fun consume() {
        synchronized(lock) {
            while (queue.isEmpty() && isRunning) {
                println("Consumer: Очередь пустая, жду...")
                lock.wait()
            }

            if (!isRunning && queue.isEmpty()) return

            val item = queue.removeFirst()
            println("Consumer ← $item [очередь: ${queue.size}]")
            lock.notifyAll()
        }
    }
}

fun main() {
    println("=== Producer-Consumer ===")
    ProducerConsumer(5).start()
}