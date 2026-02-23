package com.xunmeng.pinduoduo.favbase.chat.combinePay2;

import android.content.Context;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.basekit.util.v;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends o {
    public a(Context context, int i) {
        super(context, i);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        v.a(getContext(), getCurrentFocus());
        super.dismiss();
    }
}
