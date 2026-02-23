package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class aa extends e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(String str, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, View view) {
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(com.xunmeng.pinduoduo.aop_defensor.r.a("tel:" + str));
        try {
            aVar.f9893a.startActivity(intent);
        } catch (Exception e) {
            PLog.logE("CallLogisticsClickAction", "internalexecute " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
    }

    private boolean k(final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar, Message message) {
        if (TextUtils.isEmpty(getValue("logistics_num"))) {
            return true;
        }
        final String value = getValue("logistics_num");
        String value2 = getValue("call_logistics_text");
        String value3 = getValue("work_end_time");
        String value4 = getValue("work_start_time");
        String value5 = getValue("unavailable_text");
        String currentTime = DateUtil.getCurrentTime(BotDateUtil.FORMAT_TIME);
        if (!TextUtils.isEmpty(value4) && !TextUtils.isEmpty(value3) && (com.xunmeng.pinduoduo.chat.foundation.utils.p.a(currentTime, value4) <= 0 || com.xunmeng.pinduoduo.chat.foundation.utils.p.a(currentTime, value3) >= 0)) {
            if (TextUtils.isEmpty(value5)) {
                value5 = com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.getString((int) R.string.app_chat_out_of_work_time_note), value4, value3);
            }
            AlertDialogHelper.build(aVar.f()).content(value5).cancel(ImString.getString((int) R.string.app_chat_i_see)).showCloseBtn(true).show();
            return true;
        }
        AlertDialogHelper.Builder build = AlertDialogHelper.build(aVar.f());
        build.title(value2 + ": " + value).cancel(ImString.getString((int) R.string.app_chat_cancel)).confirm(ImString.getString((int) R.string.app_chat_call)).onConfirm(new View.OnClickListener(value, aVar) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.ab

            /* renamed from: a  reason: collision with root package name */
            private final String f9901a;
            private final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                aa.j(this.f9901a, this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9901a = value;
                this.b = aVar;
            }
        }).showCloseBtn(true).show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean g(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d dVar, Message message) {
        return k(dVar, message);
    }
}
