package com.xunmeng.pinduoduo.app_default_home.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ViewFlipper;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BannerViewFlipper extends ViewFlipper {

    /* renamed from: a  reason: collision with root package name */
    private a f7119a;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void b(int i);
    }

    @Override // android.widget.ViewAnimator
    public void setDisplayedChild(int i) {
        super.setDisplayedChild(i);
        a aVar = this.f7119a;
        if (aVar != null) {
            aVar.b(getDisplayedChild());
        }
    }

    public BannerViewFlipper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setOnViewChangedListener(a aVar) {
        this.f7119a = aVar;
    }
}
