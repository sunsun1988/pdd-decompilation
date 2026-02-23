package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class kv extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.am> {
    public kv(final View view) {
        super(view);
        FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
        if (flexibleTextView != null) {
            flexibleTextView.setText(ImString.get(R.string.app_social_common_upgrade_text));
        }
        FlexibleLinearLayout flexibleLinearLayout = (FlexibleLinearLayout) view.findViewById(R.id.pdd_res_0x7f090e7d);
        if (flexibleLinearLayout != null) {
            flexibleLinearLayout.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(view) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.kw
                private final View b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view2) {
                    kv.f(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = view;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public long getFastClickInterval() {
                    return com.xunmeng.pinduoduo.social.common.view.r.b(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                public void onClick(View view2) {
                    com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(View view, View view2) {
        if (view2.getContext() instanceof BaseActivity) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075j8", "0");
            com.xunmeng.pinduoduo.social.common.util.au.b(view.getContext());
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: a */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.am amVar) {
    }
}
