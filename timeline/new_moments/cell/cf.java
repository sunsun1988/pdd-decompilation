package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.social.common.entity.AddRecUserFriends;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.timeline.manager.k;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class cf extends am<com.xunmeng.pinduoduo.social.new_moments.a.bm> {
    public static com.android.efix.a o;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.cell.am
    public void U(final View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, o, false, 23622).f1422a) {
            return;
        }
        this.Q = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b03);
        this.R = (FlexibleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090e7d);
        if (this.R != null) {
            this.R.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this, view) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.cg
                private final cf b;
                private final View c;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view2) {
                    this.b.q(this.c, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = view;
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
        this.S = (TextView) view.findViewById(R.id.pdd_res_0x7f091acd);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.c, com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: p */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.bm bmVar) {
        Moment.RedEnvelopeInfo redEnvelopeInfo;
        if (com.android.efix.d.c(new Object[]{bmVar}, this, o, false, 23634).f1422a) {
            return;
        }
        this.T = bmVar.f22316a;
        if (this.T == null || (redEnvelopeInfo = this.T.getRedEnvelopeInfo()) == null) {
            return;
        }
        V(redEnvelopeInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(final View view, View view2) {
        final String str;
        Moment.RedEnvelopeInfo redEnvelopeInfo = (Moment.RedEnvelopeInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.T).h(ch.f23943a).j(null);
        if (redEnvelopeInfo == null) {
            return;
        }
        final String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.social.new_moments.a.bm) this.i).h(ci.f23944a).h(cj.f23945a).j(com.pushsdk.a.d);
        if (F()) {
            com.xunmeng.pinduoduo.timeline.manager.k.c().b = str2;
        }
        com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.T).pageElSn(8186604).click().track();
        if (redEnvelopeInfo.getTransferData() != null) {
            str = redEnvelopeInfo.getTransferData().toString();
        } else {
            str = null;
        }
        final String str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.T).h(ck.f23946a).j(null);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075i8\u0005\u0007%s", "0", str3);
        if (!TextUtils.isEmpty(str3)) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.v).h(cl.f23947a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, str3, str, str2, view) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.cm
                private final cf b;
                private final String c;
                private final String d;
                private final String e;
                private final View f;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.r(this.c, this.d, this.e, this.f, (FragmentActivity) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = str3;
                    this.d = str;
                    this.e = str2;
                    this.f = view;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(String str, String str2, final String str3, final View view, FragmentActivity fragmentActivity) {
        com.xunmeng.pinduoduo.social.common.util.bj.f(fragmentActivity, str, "TrendsExternalRedEnvelopeCell", str2, true, true, "pxq_vendor_vlog_red_packet_result_popup", new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.cf.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f23942a;

            @Override // com.xunmeng.pinduoduo.popup.highlayer.e
            public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar, PopupState popupState, PopupState popupState2) {
                if (!com.android.efix.d.c(new Object[]{aVar, popupState, popupState2}, this, f23942a, false, 23626).f1422a && com.xunmeng.pinduoduo.timeline.manager.k.c().d() && popupState == PopupState.IMPRN && popupState2 == PopupState.DISMISSED) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00076it", "0");
                    com.xunmeng.pinduoduo.timeline.manager.k.g(str3, cf.this, view.getContext(), cf.this.x, cf.this.y, new k.a() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.cf.1.1
                        public static com.android.efix.a b;

                        @Override // com.xunmeng.pinduoduo.timeline.manager.k.a
                        public void a(boolean z, AddRecUserFriends addRecUserFriends) {
                            if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), addRecUserFriends}, this, b, false, 23627).f1422a && z && addRecUserFriends != null) {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("rec_friends", addRecUserFriends);
                                    jSONObject.put("broadcast_sn", str3);
                                } catch (Exception e) {
                                    PLog.e("TrendsExternalRedEnvelopeCell", "TrendsExternalRedEnvelopeCell click", e);
                                }
                                if (cf.this.y != null) {
                                    cf.this.y.h(SectionEvent.obtain("cell_action_add_friends_horizontal_scroll", jSONObject));
                                }
                            }
                        }
                    });
                }
            }
        }, null);
    }

    public cf(View view) {
        super(view);
    }
}
