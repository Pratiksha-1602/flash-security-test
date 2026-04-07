package com.example.flash.job

import org.apache.logging.log4j.LogManager

private val logger = LogManager.getLogger("FlashJobRunner")

fun main() {
    logger.info("Starting Flash Job Server...")
    println("Flash Job Server is running.")

    // Simple loop to keep the job server alive
    while (true) {
        logger.info("Job server heartbeat")
        Thread.sleep(60000)
    }
}
