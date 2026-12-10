package com.maunc.toolbox.ffmpeg.ui

import android.os.Bundle
import com.alibaba.android.arouter.facade.annotation.Route
import com.maunc.router.RoutePaths
import androidx.annotation.StringRes
import com.maunc.base.ext.clickScale
import com.maunc.base.ext.finishCurrentActivity
import com.maunc.base.ext.linearLayoutManager
import com.maunc.base.ext.obtainString
import com.maunc.base.ext.toast
import com.maunc.base.ui.BaseActivity
import com.maunc.toolbox.ffmpeg.R
import com.maunc.base.constant.COMMON_LOADING_DIALOG
import com.maunc.base.constant.COMMON_NOTICE_DIALOG
import com.maunc.base.ui.dialog.CommonLoadingDialog
import com.maunc.base.ui.dialog.CommonNoticeDialog
import com.maunc.toolbox.ffmpeg.databinding.ActivityFfmpegM3u8ToMp4Binding
import com.maunc.toolbox.ffmpeg.adapter.FFmpegM3u8ToMp4Adapter
import com.maunc.toolbox.ffmpeg.constant.FFMPEG_ERROR
import com.maunc.toolbox.ffmpeg.constant.FFMPEG_START
import com.maunc.toolbox.ffmpeg.constant.FFMPEG_SUCCESS
import com.maunc.toolbox.ffmpeg.data.FFmpegM3u8ResultData
import com.maunc.toolbox.ffmpeg.viewmodel.FFmpegM3u8ToMp4ViewModel

@Route(path = RoutePaths.FFMPEG_M3U8_TO_MP4)
class FFmpegM3u8ToMp4Activity :
    BaseActivity<FFmpegM3u8ToMp4ViewModel, ActivityFfmpegM3u8ToMp4Binding>() {

    private val m3u8ResultAdapter by lazy {
        FFmpegM3u8ToMp4Adapter().apply {
            setOnM3u8ItemClickListener(object : FFmpegM3u8ToMp4Adapter.OnM3u8ItemClickListener {
                override fun convertItemClick(m3u8Data: FFmpegM3u8ResultData, pos: Int) {
                    mViewModel.startTransformation(m3u8Data)
                }

                override fun viewDetailsItemClick(m3u8Data: FFmpegM3u8ResultData, pos: Int) {

                }
            })
        }
    }

    private val tipsDialog by lazy {
        CommonNoticeDialog().setTitle(obtainString(com.maunc.base.R.string.common_tips_title_tv))
            .setContentText(obtainString(com.maunc.base.R.string.ffmpeg_m3u8_to_mp4_tips_content_tv))
    }

    private val loadingDialog by lazy {
        CommonLoadingDialog()
    }

    override fun initView(savedInstanceState: Bundle?) {
        mDatabind.ffmpegM3u8ToMp4ViewModel = mViewModel
        mDatabind.commonToolBar.commonToolBarTitleTv.text =
            obtainString(com.maunc.base.R.string.ffmpeg_main_item_two)
        mDatabind.commonToolBar.commonToolBarCompatButton.setImageResource(com.maunc.base.R.drawable.icon_explanation)
        mDatabind.commonToolBar.commonToolBarCompatButton.clickScale {
            tipsDialog.show(supportFragmentManager, COMMON_NOTICE_DIALOG)
        }
        mDatabind.commonToolBar.commonToolBarBackButton.clickScale {
            finishCurrentActivity()
        }
        mDatabind.ffmpegM3u8ToMp4Recycler.layoutManager = linearLayoutManager()
        mDatabind.ffmpegM3u8ToMp4Recycler.adapter = m3u8ResultAdapter
        mViewModel.initM3u8FileList()
    }

    override fun createObserver() {
        mViewModel.m3u8ResultList.observe(this) {
            mViewModel.isExistM3u8File.value = it.isNotEmpty()
            if (it.isNullOrEmpty()) return@observe
            m3u8ResultAdapter.setList(it)
        }
        mViewModel.transStatus.observe(this) {
            when (it) {
                FFMPEG_START -> loadingDialog.show(
                    supportFragmentManager, COMMON_LOADING_DIALOG
                )

                FFMPEG_SUCCESS -> taskEndCallback(com.maunc.base.R.string.ffmpeg_success_tv)

                FFMPEG_ERROR -> taskEndCallback(com.maunc.base.R.string.ffmpeg_error_tv)
            }
        }
    }

    private fun taskEndCallback(@StringRes toastMsgResId: Int) {
        loadingDialog.dismissAllowingStateLoss()
        toast(obtainString(toastMsgResId))
    }
}