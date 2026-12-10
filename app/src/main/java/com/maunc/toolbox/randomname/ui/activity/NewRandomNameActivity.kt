package com.maunc.toolbox.randomname.ui.activity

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
import com.maunc.base.utils.KeyBroadUtils
import com.maunc.toolbox.databinding.ActivityNewRandomNameBinding
import com.maunc.toolbox.randomname.constant.GROUP_NAME_EXTRA
import com.maunc.toolbox.randomname.constant.RESULT_SOURCE_FROM_NEW_NAME_WITH_GROUP_PAGE
import com.maunc.toolbox.randomname.constant.WHETHER_DATA_HAS_CHANGE
import com.maunc.toolbox.randomname.viewmodel.NewRandomNameViewModel

/**
 * 新建分组下名称页面
 */
class NewRandomNameActivity :
    BaseActivity<NewRandomNameViewModel, ActivityNewRandomNameBinding>() {

    private var mGroupName: String? = null

    override fun initView(savedInstanceState: Bundle?) {
        enterActivityAnim(com.maunc.base.R.anim.enter_new_data_page_anim)
        mGroupName = intent?.extras?.getString(GROUP_NAME_EXTRA)
        mDatabind.newNameWithGroupViewModel = mViewModel
        mViewModel.newRandomNameToGroup.value = mGroupName
        mDatabind.newNameWithGroupEdit.isFocusable = true
        mDatabind.newNameWithGroupEdit.isFocusableInTouchMode = true
        mDatabind.newNameWithGroupEdit.requestFocus()
        showSoftInputKeyBoard(mDatabind.newNameWithGroupEdit)
        KeyBroadUtils.registerKeyBoardHeightListener(this) { keyBoardHeight ->
            mViewModel.updateNewGroupLayout(keyBoardHeight, mDatabind.newNameWithGroupMain)
        }
        mDatabind.newNameWithGroupCancelButton.setOnClickListener {
            baseFinishCurrentActivity()
        }
        mDatabind.newNameWithGroupDeleteIv.setOnClickListener {
            mViewModel.clearEditText(mDatabind.newNameWithGroupEdit)
        }
        mDatabind.newNameWithGroupCreateButton.clickNoRepeat {
            mViewModel.initiateCreateNewNameWithGroupEvent()
        }
        mDatabind.newNameWithGroupEdit.spaceProhibitedInput {
            mViewModel.inputTips.value = getString(com.maunc.base.R.string.new_group_edit_no_space_tips_text)
            mViewModel.showInputTips.value = true
        }
        mDatabind.newNameWithGroupEdit.addEditTextListener(afterTextChanged = { editStr ->
            mViewModel.showDeleteEditIcon.value = editStr.isNotEmpty()
            mViewModel.inputTips.value =
                getString(com.maunc.base.R.string.new_name_with_group_edit_max_tips_text)
            mViewModel.showInputTips.value = editStr.length >= mViewModel.newNameEditMaxNum
            mViewModel.handleTipsTextColor(editStr.length < mViewModel.newNameEditMaxNum)
            mViewModel.newRandomName.value = editStr
        })
    }

    override fun createObserver() {
        mViewModel.newRandomNameSuccess.observe(this) {
            if (it) mViewModel.clearEditText(mDatabind.newNameWithGroupEdit)
        }
    }

    override fun onBackPressCallBack() {
        baseFinishCurrentActivity()
    }

    private fun baseFinishCurrentActivity() {
        finishCurrentResultToActivity(
            resultCode = RESULT_SOURCE_FROM_NEW_NAME_WITH_GROUP_PAGE,
            intent = obtainIntentPutData(mutableMapOf<String, Any>().apply {
                put(WHETHER_DATA_HAS_CHANGE, mViewModel.whetherDataHasChange.value!!)
            }),
            exitAnim = com.maunc.base.R.anim.exit_new_data_page_anim
        )
    }

    override fun onDestroy() {
        KeyBroadUtils.unRegisterKeyBoardHeightListener(this)
        super.onDestroy()
    }
}