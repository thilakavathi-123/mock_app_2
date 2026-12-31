package com.discard.app.di

import com.discard.app.data.DiscardRepository
import com.discard.app.data.InMemoryDiscardRepository

/**
 * Manual dependency injection container for DISCARD.
 */
class AppContainer {
    val discardRepository: DiscardRepository by lazy {
        InMemoryDiscardRepository()
    }
}
