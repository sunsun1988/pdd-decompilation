package com.xunmeng.pinduoduo.social.common.view;

import android.view.View;
import com.xunmeng.pinduoduo.social.common.view.RecommendFriendItemLayout;

/* loaded from: classes5.dex */
public final /* synthetic */ class x implements q {
    private final RecommendFriendItemLayout.a c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q b(RecommendFriendItemLayout.a aVar) {
        return new x(aVar);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(View view) {
        this.c.f(view);
    }

    private x(RecommendFriendItemLayout.a aVar) {
        this.c = aVar;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        return r.b(this);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        r.a(this, view);
    }
}
