package com.example.lectura

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FakeRepository(private val fail: Boolean = false) : ArticleRepository {
    override fun getArticles(): List<Article> {
        if (fail) throw RuntimeException("Sin conexión")
        return listOf(Article(1, "Kotlin básico"), Article(2, "Pruebas en Android"))
    }
}

class ArticleViewModelTest {
    private fun loaded() = ArticleViewModel(FakeRepository()).apply { loadArticles() }

    @Test
    fun loadArticles_success_fillsList() {
        val vm = loaded()
        assertEquals(2, vm.articles.size)
        assertNull(vm.errorMessage)
    }

    @Test
    fun loadArticles_failure_setsErrorAndEmptyList() {
        val vm = ArticleViewModel(FakeRepository(fail = true))
        vm.loadArticles()
        assertTrue(vm.articles.isEmpty())
        assertNotNull(vm.errorMessage)
    }

    @Test
    fun searchByTitle_ignoresCaseAndSpaces() {
        val result = loaded().searchByTitle("  KOTLIN ")
        assertEquals(1, result.size)
        assertEquals(1, result.first().id)
    }

    @Test
    fun searchByTitle_noMatch_returnsEmpty() {
        assertTrue(loaded().searchByTitle("Swift").isEmpty())
    }
}
