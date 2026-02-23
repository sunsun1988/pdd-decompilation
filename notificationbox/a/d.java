package com.xunmeng.pinduoduo.notificationbox.a;

import android.content.Context;
import android.content.Intent;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.chat.base.lego.au;
import com.xunmeng.pinduoduo.notificationbox.widget.a;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class d extends com.xunmeng.pinduoduo.chat.base.lego.b {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void F(String str) {
        com.xunmeng.pinduoduo.clipboard.f.g(str, "com.xunmeng.pinduoduo.notificationbox.base.MsgBoxLegoFunctionConfig");
        ToastUtil.showCustomToast("复制成功");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void G(String str, Context context) {
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(r.a("tel:" + str));
        try {
            com.xunmeng.pinduoduo.sa.aop.b.a(context, intent, "com.xunmeng.pinduoduo.notificationbox.base.MsgBoxLegoFunctionConfig#lambda$showPhoneDialog$1$MsgBoxLegoFunctionConfig");
        } catch (Exception e) {
            PLog.e("BaseLegoFunctionConfig", "call phone error, ", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ com.xunmeng.pinduoduo.chat.base.lego.a H(au auVar) {
        return new com.xunmeng.pinduoduo.chat.base.lego.a(I(auVar), null);
    }

    @Override // com.xunmeng.pinduoduo.chat.base.lego.b
    public HashMap<Integer, com.xunmeng.pinduoduo.arch.foundation.a.c<au, com.xunmeng.pinduoduo.chat.base.lego.a>> k() {
        HashMap<Integer, com.xunmeng.pinduoduo.arch.foundation.a.c<au, com.xunmeng.pinduoduo.chat.base.lego.a>> hashMap = new HashMap<>();
        l.K(hashMap, 8096, new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.notificationbox.a.e

            /* renamed from: a  reason: collision with root package name */
            private final d f18376a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f18376a.H((au) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18376a = this;
            }
        });
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object E(List list, final Context context) throws Exception {
        if (!com.xunmeng.pinduoduo.chat.base.c.b.b(list) && context != null) {
            final String obj = list.get(0).toString();
            com.xunmeng.pinduoduo.notificationbox.widget.a aVar = new com.xunmeng.pinduoduo.notificationbox.widget.a(context);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.notificationbox.widget.FloatMenuDialog");
            aVar.a("呼叫", new a.InterfaceC0760a(obj, context) { // from class: com.xunmeng.pinduoduo.notificationbox.a.g
                private final String b;
                private final Context c;

                @Override // com.xunmeng.pinduoduo.notificationbox.widget.a.InterfaceC0760a
                public void a() {
                    d.G(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = obj;
                    this.c = context;
                }
            });
            aVar.a("复制", new a.InterfaceC0760a(obj) { // from class: com.xunmeng.pinduoduo.notificationbox.a.h
                private final String b;

                @Override // com.xunmeng.pinduoduo.notificationbox.widget.a.InterfaceC0760a
                public void a() {
                    d.F(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = obj;
                }
            });
            aVar.show();
            return null;
        }
        return null;
    }

    private com.xunmeng.pinduoduo.lego.service.a I(au auVar) {
        return f.b;
    }
}
