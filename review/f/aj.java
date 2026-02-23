package com.xunmeng.pinduoduo.review.f;

import android.app.Activity;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.ui.widget.BorderTextView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.Collections;
import java.util.HashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aj implements View.OnClickListener, MessageReceiver {

    /* renamed from: a  reason: collision with root package name */
    public String f19796a;
    public long b = -1;
    public Activity c;
    public com.xunmeng.pinduoduo.review.entity.h d;
    private View h;
    private BorderTextView i;
    private IconSVGView j;
    private int k;
    private a l;
    private PDDFragment m;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void b(boolean z);
    }

    private void n() {
        String str = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ec", "0");
        if (TextUtils.isEmpty(this.f19796a) || this.b != -1) {
            return;
        }
        EventTrackSafetyUtils.with(this.m).pageElSn(4821384).click().track();
        final boolean z = false;
        int i = this.k;
        if (i != 1 && i != 3) {
            if (i == 2) {
                str = com.xunmeng.pinduoduo.review.constants.a.o();
                z = true;
            }
        } else {
            str = com.xunmeng.pinduoduo.review.constants.a.p();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.b = SystemClock.elapsedRealtime();
        HashMap<String, String> hashMap = new HashMap<>(2);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "uin", this.f19796a);
        HttpCall.Builder header = HttpCall.get().method("POST").params(hashMap).url(str).header(com.xunmeng.pinduoduo.aj.c.b());
        header.tag("CommentPgcFollow" + this.b).callback(new CMTCallback<com.xunmeng.pinduoduo.review.entity.i>() { // from class: com.xunmeng.pinduoduo.review.f.aj.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, com.xunmeng.pinduoduo.review.entity.i iVar) {
                int i3;
                if (iVar != null && com.xunmeng.pinduoduo.util.x.a(aj.this.c) && aj.this.d != null && TextUtils.equals(aj.this.d.w, aj.this.f19796a)) {
                    aj.this.b = -1L;
                    if (iVar.f19783a) {
                        Activity activity = aj.this.c;
                        if (z) {
                            i3 = R.string.app_review_pgc_follow_success;
                        } else {
                            i3 = R.string.app_review_pgc_no_follow_success;
                        }
                        ActivityToastUtil.showActivityToast(activity, ImString.getString(i3));
                        int i4 = iVar.b;
                        aj.this.d.F(i4);
                        aj.this.f(i4);
                        return;
                    }
                    ActivityToastUtil.showActivityToast(aj.this.c, ImString.getString((int) R.string.app_review_pgc_follow_failure_tip));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                if (!com.xunmeng.pinduoduo.util.x.a(aj.this.c)) {
                    return;
                }
                ActivityToastUtil.showActivityToast(aj.this.c, ImString.getString((int) R.string.app_review_pgc_follow_failure_tip));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                super.onResponseError(i2, httpError);
                if (!com.xunmeng.pinduoduo.util.x.a(aj.this.c)) {
                    return;
                }
                ActivityToastUtil.showActivityToast(aj.this.c, ImString.getString((int) R.string.app_review_pgc_follow_failure_tip));
            }
        }).build().execute();
    }

    public void e(boolean z, com.xunmeng.pinduoduo.review.entity.h hVar, a aVar, PDDFragment pDDFragment) {
        int i;
        this.m = pDDFragment;
        this.d = hVar;
        this.l = aVar;
        int i2 = hVar.x;
        IconSVGView iconSVGView = this.j;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        iconSVGView.setVisibility(i);
        if (i2 == 0) {
            this.i.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 0);
        this.i.setVisibility(0);
        this.i.setOnClickListener(this);
        String str = hVar.w;
        if (!TextUtils.isEmpty(this.f19796a) && !TextUtils.equals(str, this.f19796a) && this.b != -1) {
            HttpCall.cancel("CommentPgcFollow" + this.b);
        }
        this.f19796a = str;
        f(i2);
    }

    public void f(int i) {
        String str;
        this.k = i;
        int i2 = -2085340;
        int i3 = -1315861;
        int i4 = -10987173;
        int i5 = -6513508;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074DV\u0005\u0007%d", "0", Integer.valueOf(i));
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 8);
                        return;
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 8);
                    return;
                }
                str = ImString.get(R.string.app_review_pgc_friend);
            } else {
                str = ImString.get(R.string.app_review_pgc_no_follow);
                i4 = -3858924;
                i3 = -134158;
                i5 = -2085340;
                this.i.setText(str);
                com.xunmeng.pinduoduo.review.utils.g.c(this.i, i2, i4);
                this.i.setStrokeColor(i5);
                this.i.setBackgroundColor(-1);
                this.i.setPressedBackgroundColor(i3);
            }
        } else {
            str = ImString.get(R.string.app_review_pgc_follow);
        }
        i2 = -15395562;
        this.i.setText(str);
        com.xunmeng.pinduoduo.review.utils.g.c(this.i, i2, i4);
        this.i.setStrokeColor(i5);
        this.i.setBackgroundColor(-1);
        this.i.setPressedBackgroundColor(i3);
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        Logger.logI("CommentPgcFollow", message0.payload.toString(), "0");
        if (!com.xunmeng.pinduoduo.util.x.a(this.c) || this.k == 0) {
            return;
        }
        String optString = message0.payload.optString("uin");
        if (!TextUtils.isEmpty(optString) && TextUtils.equals(optString, this.f19796a)) {
            int optInt = message0.payload.optInt("status", -1);
            com.xunmeng.pinduoduo.review.entity.h hVar = this.d;
            if (hVar != null && optInt != -1) {
                if (optInt == 0) {
                    optInt = 4;
                }
                hVar.F(optInt);
                f(optInt);
            }
        }
    }

    public aj(View view) {
        this.h = view.findViewById(R.id.pdd_res_0x7f09073b);
        this.i = (BorderTextView) view.findViewById(R.id.pdd_res_0x7f09188e);
        this.j = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090515);
        this.c = com.xunmeng.pinduoduo.review.utils.r.c(view.getContext());
        this.j.setOnClickListener(this);
        MessageCenter.getInstance().register(this, Collections.singletonList("followStatusChange"));
    }

    public void g() {
        MessageCenter.getInstance().unregister(this, Collections.singletonList("followStatusChange"));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        if (view == this.i) {
            n();
        } else if (view == this.j) {
            this.l.b(true);
        }
    }
}
