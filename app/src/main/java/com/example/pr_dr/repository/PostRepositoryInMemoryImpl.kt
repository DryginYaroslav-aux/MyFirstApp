package com.example.pr_dr.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.pr_dr.dto.Post

class PostRepositoryInMemoryImpl : PostRepository {
    private var posts = listOf(
        Post(
            id = 1,
            author = "Flower Studio | Цветочный дизайн",
            content = "Розы — это классика, которая никогда не выходит из моды. Нежные оттенки blush и пыльной розы идеально подходят для романтического букета. Добавьте эвкалипт для свежести и текстуры",
            published = "21 мая в 18:36",
            likedByMe = false,
            likes = 999,
            shares = 25,
            views = 600

        ),
        Post(
            id = 2,
            author = "Ботаника | Интерьерные растения",
            content = "Монстера в интерьере: тренд, который остаётся с нами. Крупные листья создают атмосферу джунглей прямо в вашей гостиной. Уход: полив раз в неделю, опрыскивание листьев, яркий рассеянный свет",
            published = "22 мая в 10:15",
            likedByMe = false,
            likes = 342,
            shares = 89,
            views = 800
        ),
        Post(
            id = 3,
            author = "Цветочная мастерская",
            content = "Пионы сезона! Эти воздушные облака радуют нас всего несколько недель в году. Не упустите момент создать букет из нежно-розовых и белых пионов с веточками гипсофилы",
            published = "23 мая в 09:42",
            likedByMe = true,
            likes = 1250,
            shares = 420,
            views = 8900
        ),
        Post(
            id = 4,
            author = "Лавандовый сад",
            content = "Лаванда — цветок спокойствия и уюта. Идеально подходит для оформления спальни или зоны отдыха. Сухие букеты сохраняют аромат до года \uD83D\uDC9C",
            published = "20 мая в 20:00",
            likedByMe = false,
            likes = 5678,
            shares = 1234,
            views = 45000
        )
    )

    private val _data = MutableLiveData(posts)

    override fun getAll(): LiveData<List<Post>> = _data

    override fun likeById(id: Long) {
        posts = posts.map { post ->
            if (post.id == id) {
                post.copy(
                    likedByMe = !post.likedByMe,
                    likes = if (post.likedByMe) post.likes - 1 else post.likes + 1
                )
            } else {
                post
            }
        }
        _data.value = posts
    }

    override fun shareById(id: Long) {
        posts = posts.map { post ->
            if (post.id == id) {
                post.copy(shares = post.shares +     1)
            } else {
                post
            }
        }
        _data.value = posts
    }

    override fun increaseViews(id: Long) {
        posts = posts.map { post ->
            if (post.id == id) {
                post.copy(views = post.views + 1)
            } else {
                post
            }
        }
        _data.value = posts
    }
}
