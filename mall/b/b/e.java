package com.xunmeng.pinduoduo.mall.b.b;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.util.ak;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17395a;
    public static final int b = View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE);

    public static int c(TextView textView, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView, new Byte(z ? (byte) 1 : (byte) 0)}, null, f17395a, true, 9028);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (textView == null) {
            return 0;
        }
        CharSequence text = textView.getText();
        if (TextUtils.isEmpty(text)) {
            return 0;
        }
        if (z) {
            return (int) textView.getPaint().measureText(text.toString());
        }
        return (int) ak.b(textView, text.toString());
    }
}
