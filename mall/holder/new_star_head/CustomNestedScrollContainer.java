package com.xunmeng.pinduoduo.mall.holder.new_star_head;

import android.content.Context;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.widget.nested.NestedScrollContainer;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CustomNestedScrollContainer extends NestedScrollContainer {
    private com.aimi.android.common.callback.a<Boolean> J;
    private Runnable K;

    @Override // com.xunmeng.pinduoduo.widget.nested.NestedScrollContainer
    public boolean c() {
        com.aimi.android.common.callback.a<Boolean> aVar = this.J;
        if (aVar != null && !p.g(aVar.a())) {
            return false;
        }
        return super.c();
    }

    public CustomNestedScrollContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.J = null;
        this.K = null;
    }

    public CustomNestedScrollContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.J = null;
        this.K = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.nested.NestedScrollContainer
    public void b() {
        super.b();
        Runnable runnable = this.K;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.nested.NestedScrollContainer
    public void a(int i) {
        super.a(i);
    }

    public void d(com.aimi.android.common.callback.a<Boolean> aVar) {
        this.J = aVar;
    }

    public void setEndDragCallback(Runnable runnable) {
        this.K = runnable;
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.NestedScrollContainer, android.view.View
    public void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
    }
}
