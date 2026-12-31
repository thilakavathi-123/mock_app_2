package com.discard.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.discard.app.data.DiscardRepository
import com.discard.app.model.DiscardCategory
import com.discard.app.model.DiscardDecision
import com.discard.app.model.DiscardItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import androidx.lifecycle.viewModelScope

data class DiscardUiState(
    val pendingItems: List<DiscardItem> = emptyList(),
    val resolvedItems: List<DiscardItem> = emptyList(),
    val selectedCategory: DiscardCategory? = null
) {
    val totalDiscardedCount: Int
        get() = resolvedItems.count { it.decision != DiscardDecision.KEPT }
}

class DiscardViewModel(
    private val repository: DiscardRepository
) : ViewModel() {

    private val _selectedCategory = MutableStateFlow<DiscardCategory?>(null)
    val selectedCategory: StateFlow<DiscardCategory?> = _selectedCategory.asStateFlow()

    private val _bookmarkedGuideIds = MutableStateFlow<Set<String>>(emptySet())
    val bookmarkedGuideIds: StateFlow<Set<String>> = _bookmarkedGuideIds.asStateFlow()

    private val _recentlyViewedGuideIds = MutableStateFlow<List<String>>(emptyList())
    val recentlyViewedGuideIds: StateFlow<List<String>> = _recentlyViewedGuideIds.asStateFlow()

    private val _flashcardsReviewedCount = MutableStateFlow(0)
    val flashcardsReviewedCount: StateFlow<Int> = _flashcardsReviewedCount.asStateFlow()

    val uiState: StateFlow<DiscardUiState> = combine(
        repository.items,
        _selectedCategory
    ) { items, category ->
        val filtered = if (category == null) items else items.filter { it.category == category }
        DiscardUiState(
            pendingItems = filtered.filter { it.decision == DiscardDecision.PENDING },
            resolvedItems = filtered.filter { it.decision != DiscardDecision.PENDING },
            selectedCategory = category
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DiscardUiState()
    )

    fun selectCategory(category: DiscardCategory?) {
        _selectedCategory.value = category
    }

    fun addItem(title: String, note: String, category: DiscardCategory) {
        repository.addItem(title, note, category)
    }

    fun markDecision(itemId: String, decision: DiscardDecision) {
        repository.updateDecision(itemId, decision)
    }

    fun deleteItem(itemId: String) {
        repository.deleteItem(itemId)
    }

    fun clearResolved() {
        repository.clearResolved()
    }

    fun toggleBookmark(guideId: String) {
        val current = _bookmarkedGuideIds.value
        _bookmarkedGuideIds.value = if (guideId in current) {
            current - guideId
        } else {
            current + guideId
        }
    }

    fun recordGuideViewed(guideId: String) {
        val updated = listOf(guideId) + _recentlyViewedGuideIds.value.filterNot { it == guideId }
        _recentlyViewedGuideIds.value = updated.take(5)
    }

    fun incrementFlashcardsReviewed() {
        _flashcardsReviewedCount.value += 1
    }

    companion object {
        fun factory(repository: DiscardRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    if (modelClass.isAssignableFrom(DiscardViewModel::class.java)) {
                        return DiscardViewModel(repository) as T
                    }
                    throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
                }
            }
    }
}
