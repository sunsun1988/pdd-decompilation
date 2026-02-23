package com.xunmeng.pinduoduo.timeline.j.a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d extends a {
    private String j;

    public static d g(ViewGroup viewGroup, com.xunmeng.pinduoduo.timeline.listener.h hVar) {
        return new d(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c067f, viewGroup, false), hVar);
    }

    public void h(String str) {
        char c;
        String str2;
        this.itemView.setTag(str);
        this.j = str;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i != 96417) {
            if (i != 835260333) {
                if (i == 1082103922 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "rec_add")) {
                    c = 1;
                }
                c = 65535;
            } else {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "manager")) {
                    c = 2;
                }
                c = 65535;
            }
        } else {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "add")) {
                c = 0;
            }
            c = 65535;
        }
        String str3 = com.pushsdk.a.d;
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    str2 = com.pushsdk.a.d;
                } else {
                    str3 = ImString.get(R.string.app_timeline_top_ugc_star_friend_manager);
                    str2 = ImString.get(R.string.app_timeline_new_top_ugc_icon_star_friend_manager);
                }
            } else {
                str3 = ImString.get(R.string.app_timeline_top_ugc_star_friend_rec_add);
                str2 = ImString.get(R.string.app_timeline_new_top_ugc_icon_star_friend_rec_add);
            }
        } else {
            str3 = ImString.get(R.string.app_timeline_top_ugc_star_friend_add);
            str2 = ImString.get(R.string.app_timeline_new_top_ugc_icon_star_friend_add);
        }
        if (this.e != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, str3);
        }
        if (this.f23412a != null) {
            this.f23412a.setText(str2);
        }
    }

    public d(final View view, final com.xunmeng.pinduoduo.timeline.listener.h hVar) {
        super(view);
        view.setOnClickListener(new q(this, view, hVar) { // from class: com.xunmeng.pinduoduo.timeline.j.a.e
            private final d b;
            private final View c;
            private final com.xunmeng.pinduoduo.timeline.listener.h d;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.i(this.c, this.d, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = view;
                this.d = hVar;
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(View view, com.xunmeng.pinduoduo.timeline.listener.h hVar, View view2) {
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(view.getContext());
        String str = this.j;
        if (str != null) {
            char c = 65535;
            int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            if (i != 96417) {
                if (i != 835260333) {
                    if (i == 1082103922 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "rec_add")) {
                        c = 1;
                    }
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "manager")) {
                    c = 2;
                }
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "add")) {
                c = 0;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c == 2) {
                        with.pageElSn(4512469).append("style", 1);
                    }
                } else {
                    with.pageElSn(5651069);
                }
            } else {
                with.pageElSn(4512622).append("style", 1);
            }
        }
        with.click().track();
        if (hVar != null) {
            hVar.b(this.j);
        }
    }
}
