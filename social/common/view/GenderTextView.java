package com.xunmeng.pinduoduo.social.common.view;

import android.content.Context;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class GenderTextView extends IconView {
    private static final int d = com.xunmeng.pinduoduo.aop_defensor.h.a("#FBB5D4");
    private static final int e = com.xunmeng.pinduoduo.aop_defensor.h.a("#B1D2FF");

    public void setGender(int i) {
        if (i != 1) {
            if (i != 2) {
                setText(com.pushsdk.a.d);
            } else {
                setText("\ue939");
                setTextColor(d);
            }
        } else {
            setText("\ue93a");
            setTextColor(e);
        }
        setBackgroundDrawable(null);
    }

    public GenderTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void c(int i, long j) {
        setGender(i);
    }
}
