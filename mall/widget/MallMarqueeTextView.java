package com.xunmeng.pinduoduo.mall.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.xunmeng.android_ui.MarqueeTextView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallMarqueeTextView extends MarqueeTextView {
    public static com.android.efix.a s;

    public void t() {
        if (!com.android.efix.d.c(new Object[0], this, s, false, 9833).f1422a && this.k != null) {
            this.l = this.k.getFontMetrics();
        }
    }

    public MallMarqueeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public MallMarqueeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
