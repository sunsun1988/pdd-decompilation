package com.xunmeng.pinduoduo.chat.datasdk.sync.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sync.conversation.httpcall.bean.ConvSyncBean;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements com.xunmeng.pinduoduo.chat.sync.messagesynchandler.serviceinterface.a {
    private String c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean b(int i, ConvSyncBean convSyncBean) {
        if (convSyncBean != null && i == convSyncBean.chat_type_id) {
            return true;
        }
        return false;
    }

    public a(String str) {
        this.c = str;
    }

    public void a(int i, String str, int i2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("IConvSyncListenerDistribute", "IConvSyncListenerDistribute, data is null");
            return;
        }
        List g = com.xunmeng.pinduoduo.chat.api.foundation.f.g(str, ConvSyncBean.class);
        final int chatTypeId = com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.c).f().getChatTypeId(this.c);
        List<ConvSyncBean> k = m.b.i(g).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(chatTypeId) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sync.a.b

            /* renamed from: a  reason: collision with root package name */
            private final int f11007a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return a.b(this.f11007a, (ConvSyncBean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11007a = chatTypeId;
            }
        }).k();
        if (l.u(k) > 0) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("IConvSyncListenerDistribute", "IConvSyncListenerDistribute  identifier %s list %s ", this.c, k.toString());
            com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.c).b().x(k);
        }
    }
}
