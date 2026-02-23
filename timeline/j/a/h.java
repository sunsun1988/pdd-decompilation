package com.xunmeng.pinduoduo.timeline.j.a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.p;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.social.common.view.PxqIconSVGView;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class h extends a {
    public boolean g;
    private final com.xunmeng.pinduoduo.timeline.listener.h k;

    public static h h(ViewGroup viewGroup, com.xunmeng.pinduoduo.timeline.listener.h hVar) {
        return new h(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c067f, viewGroup, false), hVar);
    }

    private void l(boolean z) {
        int i;
        int i2;
        if (this.e != null) {
            TextView textView = this.e;
            if (z) {
                i2 = R.string.app_timeline_top_ugc_star_friend_push_enable;
            } else {
                i2 = R.string.app_timeline_top_ugc_star_friend_push_disable;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(i2));
        }
        if (this.f23412a != null) {
            PxqIconSVGView pxqIconSVGView = this.f23412a;
            if (z) {
                i = R.string.app_timeline_new_top_ugc_icon_star_friend_push_enable;
            } else {
                i = R.string.app_timeline_new_top_ugc_icon_star_friend_push_unable;
            }
            pxqIconSVGView.setText(ImString.get(i));
        }
    }

    public void i(boolean z) {
        this.itemView.setTag("push");
        this.g = z;
        l(z);
    }

    public void j() {
        if (p.a(this.itemView.getContext())) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075dT", "0");
            com.xunmeng.pinduoduo.timeline.listener.h hVar = this.k;
            if (hVar != null) {
                hVar.c(true);
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075dU", "0");
        PermissionManager.requestNotificationPermission(this.itemView.getContext(), null);
    }

    public h(final View view, final com.xunmeng.pinduoduo.timeline.listener.h hVar) {
        super(view);
        this.k = hVar;
        view.setOnClickListener(new q() { // from class: com.xunmeng.pinduoduo.timeline.j.a.h.1
            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                EventTrackSafetyUtils.with(view.getContext()).pageElSn(4636563).append("button_status", h.this.g).append("style", 1).click().track();
                if (hVar != null) {
                    if (!h.this.g) {
                        h.this.j();
                    } else {
                        hVar.c(false);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                r.a(this, view2);
            }
        });
    }
}
