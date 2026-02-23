package com.xunmeng.pinduoduo.chat.mall.base;

import android.support.v4.app.FragmentActivity;
import com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity;
import java.util.Map;

/* loaded from: classes4.dex */
public final /* synthetic */ class y implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f11683a = new y();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Map referPageContext;
        referPageContext = ((BaseFragmentActivity) ((FragmentActivity) obj)).getReferPageContext();
        return referPageContext;
    }

    private y() {
    }
}
