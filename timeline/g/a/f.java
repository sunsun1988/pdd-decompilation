package com.xunmeng.pinduoduo.timeline.g.a;

import android.support.v4.app.Fragment;
import android.view.View;
import com.xunmeng.pinduoduo.timeline.b.ai;
import com.xunmeng.pinduoduo.timeline.g.a.c;
import com.xunmeng.pinduoduo.timeline.service.di;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f extends c {
    public f(View view, Fragment fragment, final c.a aVar) {
        super(view, fragment, new c.a(aVar) { // from class: com.xunmeng.pinduoduo.timeline.g.a.g
            private final c.a b;

            @Override // com.xunmeng.pinduoduo.timeline.g.a.c.a
            public void a(boolean z) {
                f.e(this.b, z);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = aVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(c.a aVar, boolean z) {
        if (z) {
            di.e(true);
        }
        aVar.a(z);
    }

    @Override // com.xunmeng.pinduoduo.timeline.g.a.c
    protected com.xunmeng.pinduoduo.amui.popupwindow.a b(View view) {
        return ai.d(view);
    }
}
