package com.example.djUpdate.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.djUpdate.R

data class Tip(
    @StringRes val day: Int,
    @StringRes val title: Int,
    @StringRes val description: Int,
    @DrawableRes val image: Int
)

object TipsData {
    val tipList = listOf<Tip>(
        Tip(R.string.day_1,  R.string.title_1,  R.string.text_1,  R.drawable.react19),
        Tip(R.string.day_2,  R.string.title_2,  R.string.text_2,  R.drawable.react18),
        Tip(R.string.day_3,  R.string.title_3,  R.string.text_3,  R.drawable.react1),
        Tip(R.string.day_4,  R.string.title_4,  R.string.text_4,  R.drawable.react4),
        Tip(R.string.day_5,  R.string.title_5,  R.string.text_5,  R.drawable.react16),
        Tip(R.string.day_6,  R.string.title_6,  R.string.text_6,  R.drawable.react20),
        Tip(R.string.day_7,  R.string.title_7,  R.string.text_7,  R.drawable.react17),
        Tip(R.string.day_8,  R.string.title_8,  R.string.text_8,  R.drawable.react21),
        Tip(R.string.day_9,  R.string.title_9,  R.string.text_9,  R.drawable.react9),
        Tip(R.string.day_10, R.string.title_10, R.string.text_10, R.drawable.react22),
        Tip(R.string.day_11, R.string.title_11, R.string.text_11, R.drawable.react11),
        Tip(R.string.day_12, R.string.title_12, R.string.text_12, R.drawable.react12),
        Tip(R.string.day_13, R.string.title_13, R.string.text_13, R.drawable.react13),
        Tip(R.string.day_14, R.string.title_14, R.string.text_14, R.drawable.react14),
        Tip(R.string.day_15, R.string.title_15, R.string.text_15, R.drawable.react15),
    )


}
