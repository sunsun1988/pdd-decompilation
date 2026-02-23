package com.xunmeng.pinduoduo.social.common.view.template;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class DynamicTagsView extends LinearLayout {
    private LinearLayout b;
    private TextView c;
    private LinearLayout d;
    private SpannableStringBuilder e;
    private int f;

    public DynamicTagsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c8, code lost:
        if (r8 > 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ca, code lost:
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d9, code lost:
        if (r8 > 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00de, code lost:
        if (r8 > 0) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.xunmeng.pinduoduo.social.common.entity.template.ComplexElementDef r22, int r23, boolean r24, int r25) {
        /*
            Method dump skipped, instructions count: 820
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.social.common.view.template.DynamicTagsView.a(com.xunmeng.pinduoduo.social.common.entity.template.ComplexElementDef, int, boolean, int):void");
    }

    public DynamicTagsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        g(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0571, (ViewGroup) this, true));
    }

    private void g(View view) {
        this.b = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090dc3);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f0916f8);
        this.d = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090dc2);
    }
}
