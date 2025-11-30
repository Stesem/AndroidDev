package com.example.multythreading

import kotlin.concurrent.thread

class SharedBuffer(private val maxSize: Int) {
    private val queue = mutableListOf<Int>()
    private val lock = Any()

    fun put(item: Int) {
        synchronized(lock) {
            while (queue.size >= maxSize) {
                println("Producer: Очередь полная, жду...")
                (lock as Object).wait()
            }
            queue.add(item)
            println("Producer → $item [очередь: ${queue.size}]")
            (lock as Object).notifyAll()
        }
    }

    fun take(): kotlin.Int? {
        synchronized(lock) {
            while (queue.isEmpty()) {
                return null
            }
            val item = queue.removeFirst()
            println("Consumer ← $item [очередь: ${queue.size}]")
            (lock as Object).notifyAll()
            return item
        }
    }

    fun isEmpty(): Boolean {
        return synchronized(queue) { queue.isEmpty() }
    }

}

abstract class Worker(val name: String) {
    protected abstract fun work()

    fun start(): Thread {
        return thread(name = name) {
            println("$name запущен.")
            work()
            println("$name завершил работу.")
        }
    }
}

class Producer(private val buffer: SharedBuffer, private val itemCount: Int) : Worker("Producer") {
    override fun work() {
        for (i in 1..itemCount) {
            buffer.put(i)
            try {
                Thread.sleep(500)
            } catch (e: InterruptedException) {
                println("$name прерван.")
                break
            }
        }
        println("$name завершил создание чисел.")
    }
}

class Consumer(private val buffer: SharedBuffer, private val producerThread: Thread) : Worker("Consumer") {
    override fun work() {
        while (producerThread.isAlive || !buffer.isEmpty()) {
            val item = buffer.take()
            if (item != null) {
            } else {
                if (producerThread.isAlive) {
                    try {
                        Thread.sleep(100)
                        continue
                    } catch (e: InterruptedException) {
                        println("$name прерван.")
                        break
                    }
                }
            }
            try {
                Thread.sleep(1000)
            } catch (e: InterruptedException) {
                println("$name прерван.")
                break
            }
        }
        println("$name завершил обработку чисел.")
    }
}

class ProducerConsumerApp {
    fun run() {
        println("=== Producer-Consumer ===")

        val buffer = SharedBuffer(5)
        val producer = Producer(buffer, 10)
        val consumer = Consumer(buffer, producer.start())

        val prodThread = producer.start()
        val consThread = consumer.start()

        prodThread.join()
        consThread.join()

        println("Программа завершена. Все числа созданы и обработаны.")
    }
}

fun main() {
    ProducerConsumerApp().run()
}