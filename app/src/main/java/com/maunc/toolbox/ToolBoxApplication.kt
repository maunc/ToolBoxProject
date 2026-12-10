package com.maunc.toolbox

import android.util.Log
import com.alibaba.android.arouter.launcher.ARouter
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelStoreOwner
import com.maunc.base.BaseApp
import com.maunc.toolbox.commonbase.utils.AppStatusManager
import com.tencent.mmkv.MMKV

val appViewModel: ToolBoxApplicationViewModel by lazy {
    ToolBoxApplication.applicationViewModel
}

class ToolBoxApplication : BaseApp(), ViewModelStoreOwner {

    override val viewModelStore: ViewModelStore = ViewModelStore()

    private var mViewModelFactory: ViewModelProvider.Factory? = null

    companion object {
        lateinit var applicationViewModel: ToolBoxApplicationViewModel
    }

    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            ARouter.openLog()
            ARouter.openDebug()
        }
        ARouter.init(this)
        val mmkvRootDir = MMKV.initialize(this)
        Log.e("MMKVRootDir", mmkvRootDir)
        applicationViewModel = ViewModelProvider(
            this, getViewModelFactory()
        )[ToolBoxApplicationViewModel::class]
        AppStatusManager.initAppStatusManager(this)
    }

    private fun getViewModelFactory(): ViewModelProvider.Factory {
        if (mViewModelFactory == null) {
            mViewModelFactory = ViewModelProvider.AndroidViewModelFactory.getInstance(this)
        }
        return mViewModelFactory as ViewModelProvider.Factory
    }
}