package com.xunmeng.pinduoduo.review.f;

import android.support.v4.app.DialogFragment;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.dialog.BottomDialog;
import java.util.HashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ai implements View.OnClickListener, BottomDialog.a {
    private PDDFragment d;
    private com.xunmeng.pinduoduo.review.entity.h e;
    private View f;
    private View g;
    private View h;
    private View i;
    private DialogFragment j;
    private boolean k;

    public boolean b() {
        com.xunmeng.pinduoduo.review.entity.h hVar = this.e;
        if (hVar == null) {
            return false;
        }
        return !TextUtils.isEmpty(hVar.u);
    }

    public ai(com.xunmeng.pinduoduo.review.entity.h hVar, PDDFragment pDDFragment) {
        this.e = hVar;
        this.d = pDDFragment;
    }

    @Override // com.xunmeng.pinduoduo.dialog.BottomDialog.a
    public void a(View view, DialogFragment dialogFragment) {
        this.f = view.findViewById(R.id.pdd_res_0x7f090376);
        this.i = view.findViewById(R.id.pdd_res_0x7f0905cf);
        this.g = view.findViewById(R.id.pdd_res_0x7f090377);
        this.h = view.findViewById(R.id.pdd_res_0x7f090382);
        this.j = dialogFragment;
        com.xunmeng.pinduoduo.review.entity.h hVar = this.e;
        if (hVar == null) {
            com.xunmeng.pinduoduo.review.utils.f.f(dialogFragment);
            return;
        }
        if (!this.k && !TextUtils.isEmpty(hVar.m)) {
            EventTrackSafetyUtils.with(this.d).pageElSn(4402185).impr().track();
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.i, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.i, 8);
        }
        if (TextUtils.isEmpty(this.e.u)) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.g, 8);
        } else {
            EventTrackSafetyUtils.with(this.d).pageElSn(4402184).impr().track();
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.g, 0);
        }
        this.f.setOnClickListener(this);
        this.g.setOnClickListener(this);
        this.h.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        DialogFragment dialogFragment;
        if (!com.xunmeng.pinduoduo.util.aa.a() && (dialogFragment = this.j) != null && this.e != null) {
            if (view == this.g) {
                EventTrackSafetyUtils.with(this.d).pageElSn(4402184).click().track();
                RouterService.getInstance().go(this.j.getContext(), this.e.u, null);
                com.xunmeng.pinduoduo.review.utils.f.f(this.j);
            } else if (view == this.f) {
                EventTrackSafetyUtils.with(this.d).pageElSn(4402185).click().track();
                String opt = StringUtil.opt(this.e.m, com.pushsdk.a.d);
                HashMap hashMap = new HashMap(2);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "current_sn", "24306");
                com.xunmeng.pinduoduo.review.utils.f.b(PageUrlJoint.pageUrlWithSuffix(opt) + "hidden_avatar=1", this.d, "reviews_task_modal", hashMap);
                com.xunmeng.pinduoduo.review.utils.f.f(this.j);
            } else if (view == this.h) {
                com.xunmeng.pinduoduo.review.utils.f.f(dialogFragment);
            } else {
                com.xunmeng.pinduoduo.review.utils.f.f(dialogFragment);
            }
        }
    }

    public void c(boolean z) {
        this.k = z;
    }
}
