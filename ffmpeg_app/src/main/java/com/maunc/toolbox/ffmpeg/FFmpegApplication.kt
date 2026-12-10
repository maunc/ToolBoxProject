package com.maunc.toolbox.ffmpeg

import com.alibaba.android.arouter.launcher.ARouter
import com.maunc.base.BaseApp

class FFmpegApplication : BaseApp() {
    override fun onCreate() {
        super.onCreate()
        ARouter.init(this)
    }
}
