package com.maunc.toolbox.commonbase.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseDataBindingHolder
import com.maunc.toolbox.R
import com.maunc.toolbox.commonbase.data.ToolBoxItemData
import com.maunc.toolbox.databinding.ItemToolBoxManagerBinding

class ToolBoxManagerAdapter :
    BaseQuickAdapter<ToolBoxItemData, BaseDataBindingHolder<ItemToolBoxManagerBinding>>(R.layout.item_tool_box_manager) {
    override fun convert(
        holder: BaseDataBindingHolder<ItemToolBoxManagerBinding>,
        item: ToolBoxItemData,
    ) {
        holder.dataBinding?.let { mDataBind ->
            mDataBind.itemToolBoxBackgroundIcon.setImageResource(
                when (item.itemType) {
                    ToolBoxItemData.TOOL_BOX_ITEM_CHRONOGRAPH -> com.maunc.base.R.drawable.icon_tool_box_chronograph
                    ToolBoxItemData.TOOL_BOX_ITEM_RANDOM_NAME -> com.maunc.base.R.drawable.icon_tool_box_random_name
                    ToolBoxItemData.TOOL_BOX_ITEM_CHAT_ROOM -> com.maunc.base.R.drawable.icon_tool_box_chat_room
                    ToolBoxItemData.TOOL_BOX_ITEM_SIGNATURE_CANVAS -> com.maunc.base.R.drawable.icon_tool_box_signature_canvas
                    ToolBoxItemData.TOOL_BOX_ITEM_TURN_TABLE -> com.maunc.base.R.drawable.icon_tool_box_turn_table
                    ToolBoxItemData.TOOL_BOX_ITEM_FFMPEG -> com.maunc.base.R.drawable.icon_tool_box_ffmpeg
                    ToolBoxItemData.TOOL_BOX_ITEM_PUSH_BOX -> com.maunc.base.R.drawable.icon_tool_box_push_box
                    ToolBoxItemData.TOOL_BOX_ITEM_FTP -> com.maunc.base.R.drawable.icon_tool_box_ftp
                    ToolBoxItemData.TOOL_BOX_ITEM_DEVICE_MSG -> com.maunc.base.R.drawable.icon_tool_box_device_info
                    else -> com.maunc.base.R.drawable.ic_launcher
                }
            )
            mDataBind.itemToolBoxTitleTv.text = item.itemTitle
        }
    }
}