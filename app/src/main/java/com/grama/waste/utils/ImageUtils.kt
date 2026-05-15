package com.grama.waste.utils

import android.content.Context
import android.widget.ImageView
import com.bumptech.glide.Glide
import com.grama.waste.R

object ImageUtils {

    fun loadImage(context: Context, imageView: ImageView, imageUrl: String) {
        Glide.with(context)
            .load(imageUrl)
            .placeholder(R.drawable.ic_placeholder)
            .error(R.drawable.ic_error)
            .centerCrop()
            .into(imageView)
    }

    fun loadCircularImage(context: Context, imageView: ImageView, imageUrl: String) {
        Glide.with(context)
            .load(imageUrl)
            .placeholder(R.drawable.ic_placeholder)
            .error(R.drawable.ic_error)
            .circleCrop()
            .into(imageView)
    }

    fun clearImageCache(context: Context) {
        Glide.get(context).clearMemory()
        Thread {
            Glide.get(context).clearDiskCache()
        }.start()
    }
}
