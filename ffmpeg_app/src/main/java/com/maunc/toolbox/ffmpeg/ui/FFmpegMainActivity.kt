package com.maunc.toolbox.ffmpeg.ui

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.Settings
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.alibaba.android.arouter.launcher.ARouter
import com.alibaba.android.arouter.facade.annotation.Route
import com.maunc.router.RoutePaths
import com.maunc.base.ext.clickScale
import com.maunc.base.ext.finishCurrentActivity
import com.maunc.base.ext.linearLayoutManager
import com.maunc.base.ext.obtainString
import com.maunc.base.ui.BaseActivity
import com.maunc.toolbox.ffmpeg.BuildConfig
import com.maunc.toolbox.ffmpeg.R
import com.maunc.toolbox.ffmpeg.databinding.ActivityFfmpegMainBinding
import com.maunc.toolbox.ffmpeg.adapter.FFmpegConfigAdapter
import com.maunc.toolbox.ffmpeg.data.FFmpegConfigData
import com.maunc.toolbox.ffmpeg.viewmodel.FFmpegMainViewModel

@Route(path = RoutePaths.FFMPEG_MAIN)
class FFmpegMainActivity : BaseActivity<FFmpegMainViewModel, ActivityFfmpegMainBinding>() {

    private val permissionLauncher = registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
        if (hasStandaloneAccess()) mViewModel.createFFmpegDir()
    }

    private val settingsLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        if (hasStandaloneAccess()) mViewModel.createFFmpegDir()
    }

    private fun mediaPermissions(): Array<String> = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        arrayOf(Manifest.permission.READ_MEDIA_IMAGES, Manifest.permission.READ_MEDIA_VIDEO, Manifest.permission.READ_MEDIA_AUDIO)
    } else {
        arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE)
    }

    private fun hasStandaloneAccess(): Boolean {
        val filesGranted = Build.VERSION.SDK_INT < Build.VERSION_CODES.R || Environment.isExternalStorageManager()
        return filesGranted && mediaPermissions().all {
            ContextCompat.checkSelfPermission(this, it) == PackageManager.PERMISSION_GRANTED
        }
    }

    private fun requestStandaloneAccess(): Boolean {
        if (!BuildConfig.STANDALONE || hasStandaloneAccess()) return true
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R && !Environment.isExternalStorageManager()) {
            settingsLauncher.launch(Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION, Uri.parse("package:$packageName")))
        } else {
            permissionLauncher.launch(mediaPermissions())
        }
        return false
    }

    private val configAdapter by lazy {
        FFmpegConfigAdapter().apply {
            setOnItemClickListener { adapter, view, pos ->
                if (!requestStandaloneAccess()) return@setOnItemClickListener
                mViewModel.createFFmpegDir()
                when (data[pos].type) {
                    FFmpegConfigData.MP4_TO_MP3_TYPE -> ARouter.getInstance().build(RoutePaths.FFMPEG_MP4_TO_MP3).navigation(this@FFmpegMainActivity)

                    FFmpegConfigData.M3U8_TO_MP4_TYPE -> ARouter.getInstance().build(RoutePaths.FFMPEG_M3U8_TO_MP4).navigation(this@FFmpegMainActivity)

                    FFmpegConfigData.H265_OR_H264_TO_MP4_TYPE -> ARouter.getInstance().build(RoutePaths.FFMPEG_H265_TO_MP4).navigation(this@FFmpegMainActivity)

                    FFmpegConfigData.MERGE_MP4_TYPE -> ARouter.getInstance().build(RoutePaths.FFMPEG_MERGE_MP4).navigation(this@FFmpegMainActivity)

                    FFmpegConfigData.MP4_TO_GIF_TYPE -> ARouter.getInstance().build(RoutePaths.FFMPEG_MP4_TO_GIF).navigation(this@FFmpegMainActivity)
                }
            }
        }
    }

    override fun initView(savedInstanceState: Bundle?) {
        mDatabind.commonToolBar.commonToolBarTitleTv.text =
            obtainString(com.maunc.base.R.string.tool_box_item_ffmpeg_text)
        mDatabind.commonToolBar.commonToolBarBackButton.clickScale {
            finishCurrentActivity()
        }
        mDatabind.ffmpegMainTypeRecycler.layoutManager = linearLayoutManager()
        mDatabind.ffmpegMainTypeRecycler.adapter = configAdapter
        configAdapter.setList(mViewModel.initRecyclerData())
        if (!BuildConfig.STANDALONE || hasStandaloneAccess()) mViewModel.createFFmpegDir()
    }

    override fun createObserver() {}
}