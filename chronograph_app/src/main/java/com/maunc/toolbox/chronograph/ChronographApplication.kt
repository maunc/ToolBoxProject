package com.maunc.toolbox.chronograph

import com.alibaba.android.arouter.launcher.ARouter
import com.maunc.base.BaseApp

class ChronographApplication : BaseApp() {
    override fun onCreate() {
        super.onCreate()
        ARouter.init(this)
    }
}
