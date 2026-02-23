package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder;

import com.xunmeng.pinduoduo.chat.biz.emotion.entity.ResourceGif;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.resourceGif.ResourceGifConfig;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.resourceGif.ResourceGifManager;

/* loaded from: classes4.dex */
public final /* synthetic */ class cn implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f14134a = new cn();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        ResourceGifConfig b;
        b = ResourceGifManager.a().b(((ResourceGif) obj).getId());
        return b;
    }

    private cn() {
    }
}
