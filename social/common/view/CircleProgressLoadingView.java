package com.xunmeng.pinduoduo.social.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CircleProgressLoadingView extends ConstraintLayout {
    private CircularProgressView o;
    private TextView p;
    private TextView q;

    public CircleProgressLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public int getProgress() {
        return this.o.getProgress();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(TypedArray typedArray) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, typedArray.getString(0));
        typedArray.recycle();
    }

    public void setMessage(String str) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, str);
    }

    public void setProgress(int i) {
        this.o.setProgress(i);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, ImString.getString(R.string.app_social_common_progress_loading_text, Integer.valueOf(i)));
    }

    public CircleProgressLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0581, (ViewGroup) this, true);
        this.o = (CircularProgressView) findViewById(R.id.pdd_res_0x7f090450);
        this.p = (TextView) findViewById(R.id.pdd_res_0x7f091a92);
        this.q = (TextView) findViewById(R.id.pdd_res_0x7f091994);
        final TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.aa);
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, obtainStyledAttributes) { // from class: com.xunmeng.pinduoduo.social.common.view.l
            private final CircleProgressLoadingView b;
            private final TypedArray c;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.n(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = obtainStyledAttributes;
            }
        }).c("CircleProgressLoadingView");
    }

    public CircularProgressView getCircularProgressView() {
        return this.o;
    }
}
