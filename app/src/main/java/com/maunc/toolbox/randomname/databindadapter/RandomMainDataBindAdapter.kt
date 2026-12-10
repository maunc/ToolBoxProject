package com.maunc.toolbox.randomname.databindadapter

import android.widget.TextView
import androidx.databinding.BindingAdapter
import com.maunc.toolbox.R
import com.maunc.toolbox.appViewModel
import com.maunc.base.constant.GLOBAL_NONE_STRING
import com.maunc.base.ext.gone
import com.maunc.base.ext.obtainString
import com.maunc.base.ext.visible
import com.maunc.base.ext.visibleOrGone
import com.maunc.toolbox.randomname.constant.RUN_STATUS_NONE
import com.maunc.toolbox.randomname.constant.RUN_STATUS_START
import com.maunc.toolbox.randomname.constant.RUN_STATUS_STOP

object RandomMainDataBindAdapter {

    @BindingAdapter(value = ["handleControlButtonTv"], requireAll = false)
    @JvmStatic
    fun handleControlButtonTv(textView: TextView, runStatus: Int) {
        textView.text = when (runStatus) {
            RUN_STATUS_NONE, RUN_STATUS_STOP -> obtainString(com.maunc.base.R.string.random_start_text)
            RUN_STATUS_START -> obtainString(com.maunc.base.R.string.random_stop_text)
            else -> obtainString(com.maunc.base.R.string.random_start_text)
        }
    }

    @BindingAdapter(value = ["handleEnumCountTv"], requireAll = false)
    @JvmStatic
    fun handleEnumCountTv(textView: TextView, runStatus: Int) {
        if (appViewModel.randomEnumCountEnable.value == false) {
            return
        }
        when (runStatus) {
            RUN_STATUS_STOP -> {
                textView.visible()
            }

            RUN_STATUS_NONE, RUN_STATUS_START -> {
                textView.gone()
            }
        }
    }

    @BindingAdapter(value = ["randomNameText", "runStatus"], requireAll = true)
    @JvmStatic
    fun handleTargetNameTv(textView: TextView, randomName: String, runStatus: Int) {
        textView.text = when (runStatus) {
            RUN_STATUS_NONE -> obtainString(com.maunc.base.R.string.random_none_text)
            RUN_STATUS_START, RUN_STATUS_STOP -> randomName
            else -> obtainString(com.maunc.base.R.string.random_none_text)
        }
    }

    @BindingAdapter(value = ["showRandomTipsText"], requireAll = true)
    @JvmStatic
    fun showRandomTipsText(textView: TextView, randomTip: String) {
        textView.visibleOrGone(randomTip != GLOBAL_NONE_STRING)
        textView.text = randomTip
    }
}