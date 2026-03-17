package com.example.pr_dr.repository

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.example.pr_dr.dto.Post
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class PostRepositorySharedPrefsImpl(
    private val context: Context
) : PostRepository {

    private val gson = Gson()
    private val prefs = context.getSharedPreferences("posts_repo", Context.MODE_PRIVATE)
    private val type = object : TypeToken<List<Post>>() {}.type
    private val key = "posts"

    private var nextId = 1L
    private val currentUserId = 1L
    private val currentUserName = "Я"

    private var posts = emptyList<Post>()
    private val _data = MutableLiveData(posts)

    init {
        loadData()
    }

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
        saveData()
    }

    override fun shareById(id: Long) {
        posts = posts.map { post ->
            if (post.id == id) {
                post.copy(shares = post.shares + 1)
            } else {
                post
            }
        }
        _data.value = posts
        saveData()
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
        saveData()
    }

    override fun save(post: Post): Post {
        posts = if (post.id == 0L) {
            val newPost = post.copy(
                id = nextId++,
                author = currentUserName,
                authorId = currentUserId,
                published = formatDate(Date()),
                likedByMe = false,
                likes = 0,
                shares = 0,
                views = 0
            )
            listOf(newPost) + posts
        } else {
            posts.map { existingPost ->
                if (existingPost.id == post.id) {
                    existingPost.copy(content = post.content)
                } else {
                    existingPost
                }
            }
        }
        _data.value = posts
        saveData()
        return TODO("Provide the return value")
    }

    override fun removeById(id: Long) {
        posts = posts.filter { it.id != id }
        _data.value = posts
        saveData()
    }

    private fun loadData() {
        val json = prefs.getString(key, null)
        if (json != null) {
            try {
                val loadedPosts: List<Post> = gson.fromJson(json, type)
                if (loadedPosts.isNotEmpty()) {
                    posts = loadedPosts
                    nextId = (posts.maxOfOrNull { it.id } ?: 0) + 1
                    _data.value = posts
                    return
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        createInitialData()
        saveData()
    }

    private fun saveData() {
        prefs.edit().putString(key, gson.toJson(posts)).apply()
    }

    private fun createInitialData() {
        // Аналогично файловой реализации
        posts = listOf(
            Post(
                id = nextId++,
                author = "Лавандовый сад",
                authorId = 2,
                content = "Букет невесты в стиле бохо: полевые цветы, колосья пшеницы, нежные оттенки шампанского и лаванды. Натуральность и лёгкость — главные тренды сезона 👰‍♀️💐",
                published = "21 мая в 18:36",
                likedByMe = false,
                likes = 999,
                shares = 25,
                views = 5700,
                video = null
            ),
                        Post(
                        id = 1,
                author = "Лавандовый сад",
                authorId = 2,
                            content = "Суккуленты для занятых: полив раз в 2-3 недели, минимум ухода, максимум стиля. Создайте свою композицию в террариуме 🌵",
                published = "21 мая в 18:36",
                likedByMe = false,
                likes = 999,
                shares = 25,
                views = 5700,
                video = "https://yandex.ru/video/preview/1592796779089411317"
            ),
            Post(
                id = 2,
                author = "Зелёная гостиная",
                authorId = 3,
                content = "Суккуленты для занятых: полив раз в 2-3 недели, минимум ухода, максимум стиля. Создайте свою композицию в террариуме 🌵",
                published = "вчера в 18:45",
                likedByMe = false,
                likes = 342,
                shares = 89,
                views = 2300,
                video = null
            ),
            Post(
                id = 3,
                author = "Свадебная флористика",
                authorId = 4,
                content = "Букет невесты в стиле бохо: полевые цветы, колосья пшеницы, нежные оттенки шампанского и лаванды. Натуральность и лёгкость — главные тренды сезона 👰‍♀️💐",
                published = "3 дня назад",
                likedByMe = false,
                likes = 1250,
                shares = 420,
                views = 8900,
                video = null
            ),
            Post(
                id = 4,
                author = "Декор растениями",
                authorId = 5,
                content = "Фитодизайн офиса: какие растения очищают воздух и повышают продуктивность? Хлорофитум, сансевиерия и спатифиллум 🌱",
                published = "вчера",
                likedByMe = false,
                likes = 510,
                shares = 11,
                views = 12,
                video = null
            ),

            Post(
                id = 5,
                author = "Розарий мечты",
                authorId = 6,
                content = "Плетистые розы сорта 'Пьер де Ронсар' зацвели на прошлой неделе. Бутоны нежно-кремовые с розовой каймой. Аромат стоит по всему саду! Как ухаживаете за своими розами?",
                published = "сегодня в 11:15",
                likedByMe = false,
                likes = 5678,
                shares = 1234,
                views = 45000,
                video = null
            ),
            Post(
                id = 6,
                author = "Ботанический блогер",
                authorId = 7,
                content = "Орхидея фаленопсис выпустила сразу три цветоноса! Секрет в правильном поливе: погружаю горшок в воду на 20 минут раз в неделю и добавляю калийные удобрения. Делитесь своими красавицами!",
                published = "сегодня в 12:15",
                likedByMe = false,
                likes = 100,
                shares = 11000,
                views = 1232,
                video = null
            ),
            Post(
                id = 7,
                author = "Лавандовый сад",
                authorId = 8,
                content = "Продолжаем тему лаванды! Сегодня собрал первый урожай цветов для саше и лавандового сиропа. Сушить лучше в тени, связав в пучки. Кто пробовал добавлять лаванду в выпечку?",
                published = "вчера в 12:15",
                likedByMe = false,
                likes = 5678,
                shares = 1234,
                views = 45000,
                video = null
            ),
            Post(
                id = 8,
                author = "Гортензиевый рай",
                authorId = 9,
                content = "Гортензии крупнолистные начали менять цвет! В этом году решил подкислить почву — и голубые шапки получились просто невероятными. А у вас гортензии розовые или голубые?",
                published = "четверг в 12:15",
                likedByMe = false,
                likes = 5678,
                shares = 1234,
                views = 45000
            ),
            Post(
                id = 9,
                author = "Сиреневая симфония",

                authorId = 10,
                content = "Сирень в этом году цветёт особенно пышно. Собрала букет из белой и лиловой сирени. Чтобы дольше стояла, советую раздробить кончики веток и менять воду каждый день. Наслаждайтесь весной!",
                published = "позавчера в 10:00",
                likedByMe = false,
                likes = 518,
                shares = 125,
                views = 45
            ),
            Post(
                id = 10,
                author = "Кактусовый рай",

                authorId = 11,
                content = "Мой кактус-эпифиллум (декабрист) решил удивить и зацвёл не по сезону! Огромные малиновые цветы распустились этой ночью. Такое бывает при правильном освещении и прохладной зимовке.",
                published = "позавчера в 10:00",
                likedByMe = false,
                likes = 5128,
                shares = 1225,
                views = 451
            )
            )

            // ... остальные посты

        _data.value = posts
    }

    private fun formatDate(date: Date): String {
        val format = SimpleDateFormat("d MMM в HH:mm", Locale("ru"))
        return format.format(date)
    }
}
