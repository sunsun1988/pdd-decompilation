package com.xunmeng.pinduoduo.app_toast.c;

import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d implements com.xunmeng.pinduoduo.app_toast.c.a.c<TextView> {
    @Override // com.xunmeng.pinduoduo.app_toast.c.a.c
    /* renamed from: g */
    public TextView a(Context context) {
        TextView textView = new TextView(context);
        textView.setId(16908299);
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setTextSize(1, 16.0f);
        int dip2px = ScreenUtil.dip2px(14.0f);
        int dip2px2 = ScreenUtil.dip2px(12.0f);
        if (Build.VERSION.SDK_INT >= 16) {
            textView.setPaddingRelative(dip2px, dip2px2, dip2px, dip2px2);
        } else {
            textView.setPadding(dip2px, dip2px2, dip2px, dip2px2);
        }
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        textView.setBackgroundResource(R.drawable.pdd_res_0x7f070468);
        textView.setMaxLines(h(context));
        return textView;
    }

    @Override // com.xunmeng.pinduoduo.app_toast.c.a.c
    public int b() {
        return com.xunmeng.pinduoduo.app_toast.c.a.d.a(this);
    }

    @Override // com.xunmeng.pinduoduo.app_toast.c.a.c
    public int c() {
        return com.xunmeng.pinduoduo.app_toast.c.a.d.b(this);
    }

    @Override // com.xunmeng.pinduoduo.app_toast.c.a.c
    public int d() {
        return com.xunmeng.pinduoduo.app_toast.c.a.d.c(this);
    }

    @Override // com.xunmeng.pinduoduo.app_toast.c.a.c
    public float e() {
        return com.xunmeng.pinduoduo.app_toast.c.a.d.d(this);
    }

    @Override // com.xunmeng.pinduoduo.app_toast.c.a.c
    public float f() {
        return com.xunmeng.pinduoduo.app_toast.c.a.d.e(this);
    }

    protected int h(Context context) {
        return 5;
    }
}
