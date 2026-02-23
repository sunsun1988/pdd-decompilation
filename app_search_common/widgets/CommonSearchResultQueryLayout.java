package com.xunmeng.pinduoduo.app_search_common.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class CommonSearchResultQueryLayout extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    protected Context f7843a;
    protected TextView b;
    protected IconSVGView c;

    public void setQuery(String str) {
        TextView textView = this.b;
        if (textView != null) {
            l.O(textView, str);
        }
    }

    public CommonSearchResultQueryLayout(Context context) {
        super(context);
        this.f7843a = context;
        d(context);
    }

    public CommonSearchResultQueryLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7843a = context;
        d(context);
    }

    public CommonSearchResultQueryLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f7843a = context;
        d(context);
    }

    protected void d(Context context) {
        LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0464, (ViewGroup) this, true);
        this.b = (TextView) findViewById(R.id.pdd_res_0x7f0900ef);
        this.c = (IconSVGView) findViewById(R.id.pdd_res_0x7f0905a8);
        setBackgroundResource(R.drawable.pdd_res_0x7f0703b6);
    }

    public IconSVGView getDeleteView() {
        return this.c;
    }

    public TextView getQueryTextView() {
        return this.b;
    }
}
