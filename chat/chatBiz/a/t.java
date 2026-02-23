package com.xunmeng.pinduoduo.chat.chatBiz.a;

import android.content.Context;
import android.content.Intent;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.deprecated.chat.dialog.g;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class t implements com.xunmeng.pinduoduo.chat.api.foundation.h<com.xunmeng.pinduoduo.chat.foundation.utils.i> {
    private Context e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(String str) {
        com.xunmeng.pinduoduo.clipboard.f.g(str, "com.xunmeng.pinduoduo.chat.chatBiz.helper.TelPhoneConsumer");
        ToastUtil.showCustomToast("复制成功");
    }

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.h
    /* renamed from: b */
    public boolean a(com.xunmeng.pinduoduo.chat.foundation.utils.i iVar, Map<String, Object> map) {
        final String replace = iVar.f11378a.replace("tel:", com.pushsdk.a.d);
        com.xunmeng.pinduoduo.deprecated.chat.dialog.g gVar = new com.xunmeng.pinduoduo.deprecated.chat.dialog.g(this.e);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.deprecated.chat.dialog.FloatMenuDialog");
        gVar.a("呼叫", new g.a(this, replace) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.a.u
            private final t b;
            private final String c;

            @Override // com.xunmeng.pinduoduo.deprecated.chat.dialog.g.a
            public void a() {
                this.b.d(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = replace;
            }
        });
        gVar.a("复制", new g.a(replace) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.a.v
            private final String b;

            @Override // com.xunmeng.pinduoduo.deprecated.chat.dialog.g.a
            public void a() {
                t.c(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = replace;
            }
        });
        gVar.show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(String str) {
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(com.xunmeng.pinduoduo.aop_defensor.r.a("tel:" + str));
        try {
            com.xunmeng.pinduoduo.sa.aop.b.a(this.e, intent, "com.xunmeng.pinduoduo.chat.chatBiz.helper.TelPhoneConsumer#lambda$consumer$0$TelPhoneConsumer");
        } catch (Exception e) {
            PLog.logE("TelPhoneConsumer", "consumer " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
    }

    public t(Context context) {
        this.e = context;
    }
}
