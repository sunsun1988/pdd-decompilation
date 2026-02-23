package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c extends e {
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    protected void b(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message) {
        if (TextUtils.isEmpty(getValue(PayChannel.IconContentVO.TYPE_TEXT))) {
            return;
        }
        String value = getValue("title");
        String value2 = getValue(PayChannel.IconContentVO.TYPE_TEXT);
        String value3 = getValue("ok_label");
        String value4 = getValue("cancel_label");
        if (TextUtils.isEmpty(value3) && TextUtils.isEmpty(value3)) {
            value3 = "确定";
        }
        AlertDialogHelper.showStandardDialog(aVar.e(), true, value, value2, value3, value4, null, null, null, null);
    }
}
