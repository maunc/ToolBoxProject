package com.maunc.toolbox.randomname.ui.activity

import android.annotation.SuppressLint
import android.os.Bundle
import com.maunc.base.ext.addEditTextListener
import com.maunc.base.ext.clickNoRepeat
import com.maunc.base.ext.enterActivityAnim
import com.maunc.base.ext.finishCurrentResultToActivity
import com.maunc.base.ext.obtainIntentPutData
import com.maunc.base.ext.showSoftInputKeyBoard
import com.maunc.base.ext.spaceProhibitedInput
import com.maunc.base.ui.BaseActivity
import com.maunc.toolbox.R
import com.maunc.base.constant.GLOBAL_NONE_STRING
import com.maunc.base.utils.KeyBroadUtils
import com.maunc.toolbox.databinding.ActivityNewRandomGroupBinding
import com.maunc.toolbox.randomname.constant.RESULT_SOURCE_FROM_NEW_GROUP_PAGE
import com.maunc.toolbox.randomname.constant.WHETHER_DATA_HAS_CHANGE
import com.maunc.toolbox.randomname.viewmodel.NewRandomGroupViewModel

/**
 * 新建分组页面
 */
class NewRandomGroupActivity :
    BaseActivity<NewRandomGroupViewModel, ActivityNewRandomGroupBinding>() {

    @SuppressLint("SetTextI18n")
    override fun initView(savedInstanceState: Bundle?) {
        enterActivityAnim(com.maunc.base.R.anim.enter_new_data_page_anim)
        mDatabind.newGroupViewModel = mViewModel
        mDatabind.newGroupEdit.isFocusable = true
        mDatabind.newGroupEdit.isFocusableInTouchMode = true
        mDatabind.newGroupEdit.requestFocus()
        showSoftInputKeyBoard(mDatabind.newGroupEdit)
        KeyBroadUtils.registerKeyBoardHeightListener(this) { keyBoardHeight ->
            mViewModel.updateNewGroupLayout(keyBoardHeight, mDatabind.newGroupMain)
        }
        mDatabind.newGroupCancelButton.setOnClickListener {
            baseFinishCurrentActivity()
        }
        mDatabind.newGroupDeleteIv.setOnClickListener {
            mDatabind.newGroupEdit.setText(GLOBAL_NONE_STRING)
        }
        mDatabind.newGroupCreateButton.clickNoRepeat {
            mViewModel.initiateCreateNewGroupEvent()
        }
        mDatabind.newGroupEdit.spaceProhibitedInput {
            mViewModel.inputErrorTips.value = getString(com.maunc.base.R.string.new_group_edit_no_space_tips_text)
            mViewModel.showInputErrorTips.value = true
        }
        mDatabind.newGroupEdit.addEditTextListener(afterTextChanged = { editStr ->
            mViewModel.showDeleteEditIcon.value = editStr.isNotEmpty()
            mViewModel.inputErrorTips.value = getString(com.maunc.base.R.string.new_group_edit_max_tips_text)
            mViewModel.showInputErrorTips.value = editStr.length >= mViewModel.newGroupEditMaxNum
            mViewModel.newGroupName.value = editStr
        })
    }

    override fun createObserver() {
        mViewModel.whetherDataHasChange.observe(this) {
            if (it) baseFinishCurrentActivity()
        }
    }

    override fun onBackPressCallBack() {
        baseFinishCurrentActivity()
    }

    private fun baseFinishCurrentActivity(action: () -> Unit = {}) {
        action()
        finishCurrentResultToActivity(
            resultCode = RESULT_SOURCE_FROM_NEW_GROUP_PAGE,
            exitAnim = com.maunc.base.R.anim.exit_new_data_page_anim,
            intent = obtainIntentPutData(mutableMapOf<String, Any>().apply {
                put(WHETHER_DATA_HAS_CHANGE, mViewModel.whetherDataHasChange.value!!)
            })
        )
    }

    override fun onDestroy() {
        KeyBroadUtils.unRegisterKeyBoardHeightListener(this)
        super.onDestroy()
    }
}