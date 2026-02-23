package com.xunmeng.pinduoduo.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MyLeadingMarginSpan2 implements LeadingMarginSpan.LeadingMarginSpan2 {
    private static List<String> c;

    /* renamed from: a  reason: collision with root package name */
    private int f26192a;
    private int b;

    static {
        ArrayList arrayList = new ArrayList(0);
        c = arrayList;
        arrayList.add("HUAWEI MT7-TL10");
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        if (z) {
            return this.f26192a;
        }
        return 0;
    }

    public MyLeadingMarginSpan2(int i, int i2) {
        this.f26192a = i2;
        if (c.contains(Build.MODEL)) {
            this.f26192a += ScreenUtil.dip2px(4.0f);
        }
        this.b = i;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }

    @Override // android.text.style.LeadingMarginSpan.LeadingMarginSpan2
    public int getLeadingMarginLineCount() {
        return this.b;
    }
}
