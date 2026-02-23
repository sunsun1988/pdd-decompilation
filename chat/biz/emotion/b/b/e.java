package com.xunmeng.pinduoduo.chat.biz.emotion.b.b;

import com.xunmeng.pinduoduo.deprecated.chat.entity.GifPack;
import java.util.Collection;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements com.xunmeng.pinduoduo.chat.api.foundation.b {
    static final com.xunmeng.pinduoduo.chat.api.foundation.b b = new e();

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.b
    public Collection a(Object obj) {
        return ((GifPack) obj).getGroup();
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public /* synthetic */ Object apply(Object obj) {
        return a(obj);
    }

    private e() {
    }
}
