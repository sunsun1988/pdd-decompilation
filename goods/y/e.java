package com.xunmeng.pinduoduo.goods.y;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ViewSwitcher;
import com.xunmeng.pinduoduo.app_bubble.k;
import com.xunmeng.pinduoduo.app_bubble.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e extends k {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_bubble.k, com.xunmeng.pinduoduo.app_bubble.ab
    public void f(l lVar) {
        this.t.removeMessages(3);
        if (lVar == null) {
            w();
            return;
        }
        View nextView = this.r.getNextView();
        int i = 0;
        if (nextView.getVisibility() == 8) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(nextView, 0);
        }
        g(nextView, lVar);
        ViewSwitcher viewSwitcher = this.r;
        if (this.r.getDisplayedChild() == 0) {
            i = 1;
        }
        viewSwitcher.setDisplayedChild(i);
        v();
    }

    public e(com.xunmeng.pinduoduo.base.lifecycle.b bVar, FrameLayout frameLayout, ViewSwitcher viewSwitcher, int i, com.xunmeng.pinduoduo.app_bubble.g gVar) {
        super(bVar, frameLayout, viewSwitcher, i, gVar);
    }
}
