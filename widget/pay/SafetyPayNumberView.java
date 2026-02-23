package com.xunmeng.pinduoduo.widget.pay;

import android.content.Context;
import android.support.v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SafetyPayNumberView extends AppCompatTextView {
    public SafetyPayNumberView(Context context) {
        this(context, null);
    }

    protected void e(Context context, AttributeSet attributeSet) {
        a.g(this, a.f26222a);
    }

    public void f(boolean z) {
        Logger.logI("SafetyPayNumberView", "[showSafetyNumberFont] show: " + z, "0");
        a.b(this, z);
    }

    public SafetyPayNumberView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e(context, attributeSet);
    }

    public SafetyPayNumberView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        e(context, attributeSet);
    }
}
