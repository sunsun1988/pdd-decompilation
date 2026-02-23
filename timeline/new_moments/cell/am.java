package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class am<T extends com.xunmeng.pinduoduo.social.new_moments.a.ab> extends com.xunmeng.pinduoduo.timeline.new_moments.base.c<T> {
    protected ImageView Q;
    protected FlexibleConstraintLayout R;
    protected TextView S;
    protected Moment T;

    public void V(Moment.RedEnvelopeInfo redEnvelopeInfo) {
        com.xunmeng.pinduoduo.timeline.redenvelope.c.f.a(this.R, redEnvelopeInfo);
        com.xunmeng.pinduoduo.timeline.redenvelope.c.f.b(this.S, redEnvelopeInfo);
        com.xunmeng.pinduoduo.timeline.redenvelope.c.f.c(this.Q, redEnvelopeInfo);
    }

    public am(View view) {
        super(view);
        U(view);
    }

    protected void U(View view) {
    }
}
