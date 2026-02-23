package com.xunmeng.pinduoduo.timeline.g;

import android.app.Activity;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class k {
    private final String c;
    private k d;
    protected PDDFragment g;
    protected JSONObject h;
    protected FrameLayout i;
    protected Activity j;
    protected int k;
    protected TimelineInternalService l;
    protected String m;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(j jVar);
    }

    public abstract void a(a aVar);

    public static k n(PDDFragment pDDFragment, JSONObject jSONObject, FrameLayout frameLayout, TimelineInternalService timelineInternalService) {
        if (timelineInternalService == null) {
            timelineInternalService = new TimelineInternalServiceImpl();
        }
        com.xunmeng.pinduoduo.timeline.g.a aVar = new com.xunmeng.pinduoduo.timeline.g.a(pDDFragment, jSONObject, frameLayout, timelineInternalService);
        aVar.p(new w(pDDFragment, jSONObject, frameLayout, timelineInternalService)).p(new g(pDDFragment, jSONObject, frameLayout, timelineInternalService)).p(new c(pDDFragment, jSONObject, frameLayout, timelineInternalService));
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void o() {
        TimelineInternalService timelineInternalService;
        PLog.logI("TIMELINE_NEW_CHECKER.TimelineStateChecker", "syncMomentIfNecessary sourceFrom is " + this.k + ", syncContentRequest is " + this.c, "0");
        if (this.k == 18 && !TextUtils.isEmpty(this.c) && (timelineInternalService = this.l) != null) {
            l.a(timelineInternalService, this.j, this.c);
        }
    }

    public void q(a aVar) {
        PLog.logI("TIMELINE_NEW_CHECKER.TimelineStateChecker", "nextProcessor is " + this.d, "0");
        k kVar = this.d;
        if (kVar != null) {
            kVar.a(aVar);
        }
    }

    public void r(a aVar, int i) {
        PLog.logI("TIMELINE_NEW_CHECKER.TimelineStateChecker", "nextProcessor is " + this.d, "0");
        k kVar = this.d;
        if (kVar != null) {
            kVar.b(aVar, i);
        }
    }

    public boolean s() {
        PDDFragment pDDFragment = this.g;
        if (pDDFragment == null || !pDDFragment.isAdded() || !com.xunmeng.pinduoduo.util.x.a(this.j)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public k(PDDFragment pDDFragment, JSONObject jSONObject, FrameLayout frameLayout, TimelineInternalService timelineInternalService) {
        FragmentActivity activity;
        this.l = timelineInternalService;
        this.g = pDDFragment;
        jSONObject = jSONObject == null ? new JSONObject() : jSONObject;
        this.h = jSONObject;
        this.i = frameLayout;
        this.m = jSONObject.optString("soc_target_url");
        this.k = this.h.optInt("soc_from", -1);
        this.c = this.h.optString("sync_content_request");
        if (pDDFragment == null) {
            activity = null;
        } else {
            activity = pDDFragment.getActivity();
        }
        this.j = activity;
    }

    public void b(a aVar, int i) {
    }

    public k p(k kVar) {
        this.d = kVar;
        return kVar;
    }
}
