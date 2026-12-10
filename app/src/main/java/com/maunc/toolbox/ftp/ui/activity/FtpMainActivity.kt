package com.maunc.toolbox.ftp.ui.activity

import android.os.Bundle
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.google.android.material.tabs.TabLayoutMediator
import com.maunc.base.ext.clickScale
import com.maunc.base.ext.finishCurrentActivity
import com.maunc.base.ext.obtainString
import com.maunc.base.ui.BaseActivity
import com.maunc.ftp.ftpConnectManager
import com.maunc.ftp.ftpServerManager
import com.maunc.toolbox.R
import com.maunc.base.constant.COMMON_NOTICE_DIALOG
import com.maunc.base.ui.dialog.CommonNoticeDialog
import com.maunc.toolbox.databinding.ActivityFtpMainBinding
import com.maunc.toolbox.ftp.ui.fragment.FtpConnectFragment
import com.maunc.toolbox.ftp.ui.fragment.FtpServerFragment
import com.maunc.toolbox.ftp.viewmodel.FtpMainViewModel

class FtpMainActivity : BaseActivity<FtpMainViewModel, ActivityFtpMainBinding>() {

    private val tipsDialog by lazy {
        CommonNoticeDialog().setTitle(obtainString(com.maunc.base.R.string.common_tips_title_tv))
            .setContentText(obtainString(com.maunc.base.R.string.ftp_main_tips_content_tv))
    }

    override fun initView(savedInstanceState: Bundle?) {
        mDatabind.commonToolBar.commonToolBarTitleTv.text =
            obtainString(com.maunc.base.R.string.tool_box_item_ftp_text)
        mDatabind.commonToolBar.commonToolBarCompatButton.setImageResource(com.maunc.base.R.drawable.icon_explanation)
        mDatabind.commonToolBar.commonToolBarBackButton.clickScale {
            finishCurrentActivity()
        }
        mDatabind.commonToolBar.commonToolBarCompatButton.clickScale {
            tipsDialog.show(supportFragmentManager, COMMON_NOTICE_DIALOG)
        }
        mDatabind.ftpMainViewPager.adapter = object : FragmentStateAdapter(this) {
            override fun getItemCount() = 2

            override fun createFragment(position: Int) = when (position) {
                0 -> FtpServerFragment.newInstance()
                else -> FtpConnectFragment.newInstance()
            }
        }
        // 禁止左右滑动切换
        mDatabind.ftpMainViewPager.isUserInputEnabled = false
        TabLayoutMediator(
            mDatabind.ftpMainTabLayout,
            mDatabind.ftpMainViewPager,
            true
        ) { tab, pos ->
            tab.text = when (pos) {
                0 -> obtainString(com.maunc.base.R.string.ftp_main_tab_server_text)
                else -> obtainString(com.maunc.base.R.string.ftp_main_tab_connect_text)
            }
        }.attach()
    }

    override fun createObserver() {
    }

    override fun onDestroy() {
        super.onDestroy()
        ftpServerManager.stopFtpServer()
        ftpConnectManager.disconnect()
    }
}