package com.xunmeng.pinduoduo.favbase.chat.combinePay2.payment;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static void a(ViewGroup viewGroup, List<String> list) {
        viewGroup.removeAllViews();
        if (list != null) {
            for (int i = 0; i < l.u(list); i++) {
                e((String) l.y(list, i), viewGroup, viewGroup.getContext());
            }
        }
    }

    public static void b(ViewGroup viewGroup, List<String> list, int i) {
        viewGroup.removeAllViews();
        float f = 0.0f;
        for (int i2 = 0; i2 < l.u(list); i2++) {
            f += h((String) l.y(list, i2), viewGroup, R.layout.pdd_res_0x7f0c015a) + (i2 == 0 ? 0.0f : i);
            if (f <= viewGroup.getWidth()) {
                e((String) l.y(list, i2), viewGroup, viewGroup.getContext());
            } else {
                return;
            }
        }
    }

    public static void c(ViewGroup viewGroup, List<String> list) {
        viewGroup.removeAllViews();
        if (list != null) {
            for (int i = 0; i < l.u(list); i++) {
                String str = (String) l.y(list, i);
                boolean z = true;
                if (i == l.u(list) - 1) {
                    z = false;
                }
                f(str, viewGroup, z);
            }
        }
    }

    public static void d(ViewGroup viewGroup, List<String> list, int i) {
        float f;
        boolean z;
        viewGroup.removeAllViews();
        float f2 = 0.0f;
        for (int i2 = 0; i2 < l.u(list); i2++) {
            float h = h((String) l.y(list, i2), viewGroup, R.layout.pdd_res_0x7f0c015b);
            if (i2 == 0) {
                f = 0.0f;
            } else {
                f = i * 2;
            }
            f2 += h + f;
            if (f2 <= viewGroup.getWidth()) {
                String str = (String) l.y(list, i2);
                if (i2 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                g(str, viewGroup, z);
            } else {
                return;
            }
        }
    }

    private static void e(String str, ViewGroup viewGroup, Context context) {
        TextView textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c015a, viewGroup, false);
        if (textView != null && !TextUtils.isEmpty(str)) {
            l.O(textView, str);
            viewGroup.addView(textView);
        }
    }

    private static void f(String str, ViewGroup viewGroup, boolean z) {
        TextView textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c015b, viewGroup, false);
        l.O(textView, str);
        viewGroup.addView(textView);
        if (z) {
            viewGroup.addView(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0159, viewGroup, false));
        }
    }

    private static void g(String str, ViewGroup viewGroup, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (z) {
            viewGroup.addView(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0159, viewGroup, false));
        }
        TextView textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c015b, viewGroup, false);
        l.O(textView, str);
        viewGroup.addView(textView);
    }

    private static float h(String str, ViewGroup viewGroup, int i) {
        TextView textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false);
        if (textView != null && !TextUtils.isEmpty(str)) {
            return textView.getPaint().measureText(str);
        }
        return 0.0f;
    }
}
