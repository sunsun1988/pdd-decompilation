package com.xunmeng.pinduoduo.express.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class DefensiveAccessibilityServicesTextView extends TextView {
    @Override // android.widget.TextView, android.view.View
    public void findViewsWithText(ArrayList<View> arrayList, CharSequence charSequence, int i) {
        super.findViewsWithText(arrayList, charSequence, i);
        if (com.xunmeng.pinduoduo.express.util.a.q() && arrayList != null) {
            arrayList.remove(this);
            HashMap hashMap = new HashMap();
            if (charSequence != null) {
                l.K(hashMap, "searched", charSequence.toString());
            }
            ITracker.error().e(30001).d(5).f("expressFindViewsWithText").g(hashMap).l();
        }
    }

    public DefensiveAccessibilityServicesTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DefensiveAccessibilityServicesTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
