package com.xunmeng.pinduoduo.chat.foundation.utils;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.multimedia.MomentsChatVideoInfoEntity;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ac {
    public static MomentsChatVideoInfoEntity a(Message message) {
        final LstMessage lstMessage;
        if (message == null || (lstMessage = (LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.a(message.getMessageBody(), LstMessage.class)) == null || lstMessage.getInfo() == null) {
            return null;
        }
        if (!lstMessage.getInfo().has("localPath") || TextUtils.isEmpty(lstMessage.getInfo().get("localPath").getAsString())) {
            m.b.a(com.xunmeng.pinduoduo.aop_defensor.l.h(message.getExt(), "msgVideoLocalPath")).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(lstMessage) { // from class: com.xunmeng.pinduoduo.chat.foundation.utils.ad

                /* renamed from: a  reason: collision with root package name */
                private final LstMessage f11353a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ac.c(this.f11353a, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11353a = lstMessage;
                }
            });
        }
        return (MomentsChatVideoInfoEntity) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.chat.api.foundation.f.e(lstMessage.getInfo()), MomentsChatVideoInfoEntity.class);
    }

    public static int b(long j) {
        long j2;
        if (j < 1000) {
            j2 = 1;
        } else {
            j2 = (j + 500) / 1000;
        }
        return (int) j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(LstMessage lstMessage, Object obj) {
        if (obj instanceof String) {
            String str = (String) obj;
            if (!TextUtils.isEmpty(str)) {
                lstMessage.getInfo().addProperty("localPath", str);
            }
        }
    }
}
