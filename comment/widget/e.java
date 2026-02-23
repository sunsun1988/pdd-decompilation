package com.xunmeng.pinduoduo.comment.widget;

import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    private final TextView b;
    private final View c;
    private final View d;

    public void a(int i) {
        l.T(this.d, i);
        l.T(this.c, i);
        this.b.setVisibility(i);
    }

    public e(View view, View.OnClickListener onClickListener) {
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091c90);
        this.b = textView;
        this.c = view.findViewById(R.id.pdd_res_0x7f091683);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090dd7);
        this.d = findViewById;
        textView.setOnClickListener(onClickListener);
        findViewById.setOnClickListener(onClickListener);
    }
}
