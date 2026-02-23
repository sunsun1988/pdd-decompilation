package com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel;

import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;

/* loaded from: classes4.dex */
public final /* synthetic */ class cx implements com.xunmeng.pinduoduo.chat.api.foundation.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.chat.api.foundation.c f11627a = new cx();

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
    public void accept(Object obj) {
        ((PDDFragment) obj).showLoading(com.pushsdk.a.d, LoadingType.BLACK);
    }

    private cx() {
    }
}
