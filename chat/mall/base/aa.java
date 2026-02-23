package com.xunmeng.pinduoduo.chat.mall.base;

import android.os.Bundle;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.io.Serializable;

/* loaded from: classes4.dex */
public final /* synthetic */ class aa implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f11471a = new aa();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Serializable serializable;
        serializable = ((Bundle) obj).getSerializable(BaseFragment.EXTRA_KEY_PROPS);
        return serializable;
    }

    private aa() {
    }
}
