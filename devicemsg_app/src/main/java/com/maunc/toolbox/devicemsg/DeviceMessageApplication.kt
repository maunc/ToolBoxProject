package com.maunc.toolbox.devicemsg

import com.alibaba.android.arouter.launcher.ARouter
import com.maunc.base.BaseApp

class DeviceMessageApplication : BaseApp() {
    override fun onCreate() {
        super.onCreate()
        ARouter.init(this)
    }
}
