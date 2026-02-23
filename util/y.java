package com.xunmeng.pinduoduo.util;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class y {
    private static long b;
    private static WeakReference<Toast> c;

    public static void a(CharSequence charSequence, CharSequence charSequence2) {
        long currentTimeMillis = System.currentTimeMillis() - b;
        if ((0 < currentTimeMillis && currentTimeMillis < 2000) || TextUtils.isEmpty(charSequence)) {
            return;
        }
        Context context = NewBaseApplication.getContext();
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c00b8, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091678);
        TextView textView2 = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091679);
        if (textView != null && textView2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, charSequence);
            if (!TextUtils.isEmpty(charSequence2)) {
                textView2.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, charSequence2);
            }
            Toast toast = new Toast(context);
            c = new WeakReference<>(toast);
            toast.setView(inflate);
            toast.setGravity(17, 0, 0);
            b = System.currentTimeMillis();
            toast.show();
        }
    }
}
