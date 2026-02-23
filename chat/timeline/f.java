package com.xunmeng.pinduoduo.chat.timeline;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.social.common.entity.GoodsEntity;

/* loaded from: classes4.dex */
public final /* synthetic */ class f implements com.xunmeng.pinduoduo.arch.foundation.a.d {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.d f12937a = new f();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
    public boolean test(Object obj) {
        boolean isEmpty;
        isEmpty = TextUtils.isEmpty(((GoodsEntity) obj).getMallId());
        return isEmpty;
    }

    private f() {
    }
}
