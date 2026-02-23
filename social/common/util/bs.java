package com.xunmeng.pinduoduo.social.common.util;

import android.content.Context;
import android.view.View;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bs {
    public static void a(final Context context, View view) {
        if (!com.xunmeng.pinduoduo.util.a.c(context) && view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
            view.setOnClickListener(new View.OnClickListener(context) { // from class: com.xunmeng.pinduoduo.social.common.util.bt

                /* renamed from: a  reason: collision with root package name */
                private final Context f22138a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    bs.b(this.f22138a, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22138a = context;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(Context context, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.aa aaVar = new com.xunmeng.pinduoduo.social.common.view.aa(context, ImString.getString((int) R.string.app_social_common_rec_tip_title), ImString.getString((int) R.string.app_social_common_rec_tip_tip1), ImString.getString((int) R.string.app_social_common_rec_tip_tip2), ImString.getString((int) R.string.app_social_common_rec_tip_tip3));
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.social.common.view.b_0");
        aaVar.show();
    }
}
