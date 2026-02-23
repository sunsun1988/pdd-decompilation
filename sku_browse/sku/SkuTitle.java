package com.xunmeng.pinduoduo.sku_browse.sku;

import android.content.Context;
import android.support.v7.widget.AppCompatTextView;
import android.widget.LinearLayout;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SkuTitle extends AppCompatTextView {
    private a d;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(int i, String str);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        int f21026a;
        int b;
        int c;
        int d;

        public int e() {
            return this.c - this.f21026a;
        }

        public int f() {
            return this.f21026a + (e() / 2);
        }
    }

    public SkuTitle(Context context) {
        super(context, null);
        e();
    }

    public void a(int i) {
        setTextColor(-1);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(ScreenUtil.dip2px(56.0f), ScreenUtil.dip2px(5.0f), ScreenUtil.dip2px(36.0f), 0);
        setLayoutParams(layoutParams);
        this.d.a(i, getText().toString());
    }

    private void e() {
        setGravity(16);
        setMaxLines(3);
        setMaxWidth(ScreenUtil.dip2px(156.0f));
        if (com.xunmeng.pinduoduo.sku_browse.a.a.d()) {
            setTextSize(1, 13.0f);
        }
    }

    public void b() {
        setTextColor(getResources().getColor(R.color.pdd_res_0x7f06019a));
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getLayoutParams();
        layoutParams.setMargins(ScreenUtil.dip2px(20.0f), ScreenUtil.dip2px(5.0f), ScreenUtil.dip2px(20.0f), 0);
        setLayoutParams(layoutParams);
    }

    public void setOnSelectedCallback(a aVar) {
        this.d = aVar;
    }
}
