package com.maunc.base.ui.dialog

import android.os.Bundle
import android.view.KeyEvent
import com.maunc.base.ui.BaseDialog
import com.maunc.base.R
import com.maunc.base.ui.dialog.viewmodel.CommonLoadingDialogViewModel
import com.maunc.base.databinding.DialogCommonLoadingBinding

class CommonLoadingDialog : BaseDialog<CommonLoadingDialogViewModel, DialogCommonLoadingBinding>() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setStyle(STYLE_NORMAL, R.style.Dialog_Transparent)
    }

    override fun initView(savedInstanceState: Bundle?) {
        // 拦截返回键
        dialog?.setOnKeyListener { dialog, keyCode, event ->
            return@setOnKeyListener keyCode == KeyEvent.KEYCODE_BACK
        }
    }

    override fun lazyLoadData() {

    }

    override fun createObserver() {

    }

    override fun dismissAllowingStateLoss() {
        // 未 show 过时 dialog 为 null：dialog?.isShowing == false 在 Kotlin 中为 false，不能用来提前 return
        if (!isAdded) return
        if (dialog?.isShowing == false) return
        super.dismissAllowingStateLoss()
    }

    override fun dismiss() {
        if (!isAdded) return
        if (dialog?.isShowing == false) return
        super.dismiss()
    }
}