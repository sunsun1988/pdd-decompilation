package com.xunmeng.pinduoduo.image_search.d;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleFrameLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e extends RecyclerView.ViewHolder {
    private final TextView d;

    public void a(String str, boolean z) {
        l.O(this.d, str);
        this.d.setSelected(z);
        c(z);
    }

    public void c(boolean z) {
        int i;
        int i2;
        int i3;
        if (this.itemView instanceof FlexibleFrameLayout) {
            com.xunmeng.pinduoduo.amui.flexibleview.a.a render = ((FlexibleFrameLayout) this.itemView).getRender();
            if (z) {
                i2 = -264972;
            } else {
                i2 = -460552;
            }
            render.T(i2);
            if (z) {
                i3 = -201236;
            } else {
                i3 = -1315861;
            }
            render.V(i3);
        }
        TextView textView = this.d;
        if (textView instanceof FlexibleTextView) {
            com.xunmeng.pinduoduo.amui.flexibleview.a.b render2 = ((FlexibleTextView) textView).getRender();
            int i4 = -10987173;
            if (z) {
                i = -3194831;
            } else {
                i = -10987173;
            }
            render2.aI(i);
            if (z) {
                i4 = -3128780;
            }
            render2.aJ(i4);
            render2.aK(-2085340);
        }
    }

    public e(View view, TextView textView) {
        super(view);
        this.d = textView;
        c(false);
    }

    public TextView b() {
        return this.d;
    }
}
