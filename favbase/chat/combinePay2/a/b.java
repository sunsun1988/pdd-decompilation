package com.xunmeng.pinduoduo.favbase.chat.combinePay2.a;

import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.view.View;
import com.xunmeng.pinduoduo.chat.base.widget.a;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static void a(View view, int i, int i2, float f, int i3, int i4, int i5) {
        if (Build.VERSION.SDK_INT >= 21) {
            view.setBackground(new a.C0515a().h(i, i2).j(f).i(i3, i4, i5).l().f9055a);
            return;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (i2 != 0) {
            stateListDrawable.addState(new int[]{16842919}, new a.b().f(i2).h(f).g(i3, i5).i().f9055a);
        }
        stateListDrawable.addState(new int[0], new a.b().f(i).h(f).g(i3, i4).i().f9055a);
        view.setBackgroundDrawable(stateListDrawable);
    }
}
