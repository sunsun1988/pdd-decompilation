package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.view.View;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class gx extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.u> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24044a;
    private Moment h;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.u uVar) {
        if (com.android.efix.d.c(new Object[]{uVar}, this, f24044a, false, 23724).f1422a) {
            return;
        }
        this.h = uVar.f22316a;
        if (G()) {
            z(false);
        } else {
            z(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        if (this.x != null) {
            this.x.j();
            Moment moment = this.h;
            if (moment != null) {
                com.xunmeng.pinduoduo.timeline.b.ar.c(view, moment);
            }
        }
    }

    public gx(View view) {
        super(view);
        FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f09170f);
        if (flexibleTextView != null) {
            flexibleTextView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.gy

                /* renamed from: a  reason: collision with root package name */
                private final gx f24045a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f24045a.g(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24045a = this;
                }
            });
        }
    }
}
