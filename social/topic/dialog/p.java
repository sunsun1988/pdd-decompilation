package com.xunmeng.pinduoduo.social.topic.dialog;

import android.content.Context;
import android.view.View;
import com.xunmeng.pinduoduo.timeline.a.h;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class p extends com.xunmeng.pinduoduo.timeline.a.h implements View.OnTouchListener {
    private h.a g;

    public void a(h.a aVar) {
        this.g = aVar;
        this.d = false;
    }

    @Override // com.xunmeng.pinduoduo.timeline.a.h
    protected void b() {
        h.a aVar = this.g;
        if (aVar != null) {
            aVar.d(true);
        }
    }

    public p(Context context, int i) {
        super(context, i);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.timeline.a.c_0");
    }
}
