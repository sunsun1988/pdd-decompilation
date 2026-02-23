package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.social.common.entity.HistoryEntranceInfo;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.view.AvatarListLayoutV2;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class qe extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.au> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24238a;
    private final AvatarListLayoutV2 h;
    private final TextView l;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void g(View view) {
        com.xunmeng.pinduoduo.timeline.new_moments.c.b bVar;
        if (com.android.efix.d.c(new Object[]{view}, this, f24238a, false, 23885).f1422a) {
            return;
        }
        if (this.x instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.b) {
            bVar = (com.xunmeng.pinduoduo.timeline.new_moments.c.b) this.x;
        } else {
            bVar = null;
        }
        if (bVar != null && bVar.as() != null) {
            JsonObject as = bVar.as();
            PLog.logI("RecHistoryCell", "forwardMomentsRecHistory cursor = " + as, "0");
            com.xunmeng.pinduoduo.social.common.b.k(view.getContext(), as);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.au auVar) {
        com.xunmeng.pinduoduo.timeline.new_moments.c.b bVar;
        boolean z;
        if (com.android.efix.d.c(new Object[]{auVar}, this, f24238a, false, 23882).f1422a) {
            return;
        }
        if (this.x instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.b) {
            bVar = (com.xunmeng.pinduoduo.timeline.new_moments.c.b) this.x;
        } else {
            bVar = null;
        }
        if (bVar == null) {
            z(false);
        } else if (bVar.t() != 3) {
            z(false);
        } else if (bVar.as() == null) {
            z(false);
        } else {
            if (!auVar.f) {
                if (!bVar.au()) {
                    z(false);
                    return;
                }
                if (this.y instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.a) {
                    z = ((com.xunmeng.pinduoduo.timeline.new_moments.c.a) this.y).bX();
                } else {
                    z = false;
                }
                if (z) {
                    z(false);
                    return;
                }
            }
            z(true);
            HistoryEntranceInfo at = bVar.at();
            ArrayList arrayList = new ArrayList();
            HashMap<String, String> hashMap = new HashMap<>();
            if (at != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(at.getDisplayUserList());
                while (V.hasNext()) {
                    User user = (User) V.next();
                    if (!TextUtils.isEmpty(user.getAvatar())) {
                        arrayList.add(user.getAvatar());
                        if (!TextUtils.isEmpty(user.getTag())) {
                            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, user.getAvatar(), user.getTag());
                        }
                    }
                }
            }
            this.h.a(arrayList, hashMap);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, ImString.get(R.string.app_timeline_rec_history_check_all));
        }
    }

    public qe(View view) {
        super(view);
        FlexibleLinearLayout flexibleLinearLayout = (FlexibleLinearLayout) view.findViewById(R.id.pdd_res_0x7f0907a4);
        this.h = (AvatarListLayoutV2) view.findViewById(R.id.pdd_res_0x7f090303);
        this.l = (TextView) view.findViewById(R.id.pdd_res_0x7f0918f6);
        if (flexibleLinearLayout != null) {
            flexibleLinearLayout.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.qf
                private final qe b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view2) {
                    this.b.g(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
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
}
