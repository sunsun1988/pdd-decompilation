package com.xunmeng.pinduoduo.chat.biz.multiMedia;

import android.support.v7.widget.RecyclerView;
import com.xunmeng.pinduoduo.deprecated.commonChat.common.widget.ViewUtils;

/* loaded from: classes3.dex */
public final /* synthetic */ class br implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f9647a = new br();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Integer.valueOf(ViewUtils.getCenterXChildPosition((RecyclerView) obj));
    }

    private br() {
    }
}
