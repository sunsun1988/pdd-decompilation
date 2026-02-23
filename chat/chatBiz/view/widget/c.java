package com.xunmeng.pinduoduo.chat.chatBiz.view.widget;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c extends com.xunmeng.pinduoduo.aop_defensor.o {
    public c(Context context, View view) {
        super(context, R.style.pdd_res_0x7f110214);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        setContentView(view);
    }

    public static void a(c cVar) {
        Window window = cVar.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = -1;
            window.setAttributes(attributes);
            window.setWindowAnimations(R.style.pdd_res_0x7f110229);
        }
        cVar.show();
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        super.show();
    }
}
