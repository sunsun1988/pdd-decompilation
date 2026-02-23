package com.xunmeng.pinduoduo.app_base_ui_impl;

import android.content.Context;
import com.pushsdk.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_login.entity.a;
import com.xunmeng.pinduoduo.api_login.interfaces.f;
import com.xunmeng.pinduoduo.app_base_ui.widget.IInvalidLogErrorViewConsumer;
import com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class InvalidLogErrorViewConsumer implements IInvalidLogErrorViewConsumer {
    private final f loginResultCallback = new f() { // from class: com.xunmeng.pinduoduo.app_base_ui_impl.InvalidLogErrorViewConsumer.1
        @Override // com.xunmeng.pinduoduo.api_login.interfaces.f
        public void a() {
            if (InvalidLogErrorViewConsumer.this.mOnRetryListener != null) {
                Logger.logI(a.d, "\u0005\u0007205", "0");
                InvalidLogErrorViewConsumer.this.mOnRetryListener.onRetry();
            }
        }

        @Override // com.xunmeng.pinduoduo.api_login.interfaces.f
        public void b() {
            Logger.logI(a.d, "\u0005\u0007206", "0");
        }
    };
    public OnRetryListener mOnRetryListener;

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.IInvalidLogErrorViewConsumer
    public void login(Context context, OnRetryListener onRetryListener) {
        this.mOnRetryListener = onRetryListener;
        com.xunmeng.pinduoduo.api_login.b.a.a().b().t(context, new a.C0352a().i("35").l(this.loginResultCallback).m());
    }
}
