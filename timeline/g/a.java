package com.xunmeng.pinduoduo.timeline.g;

import android.widget.FrameLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.timeline.g.k;
import com.xunmeng.pinduoduo.timeline.g.l;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends k {
    @Override // com.xunmeng.pinduoduo.timeline.g.k
    public void a(final k.a aVar) {
        int optInt = this.h.optInt("auto_open_timeline");
        PLog.logI("TIMELINE_NEW_CHECKER.AutoOpenProcessor", "autoOpenTimeline is " + optInt, "0");
        if (optInt != 1) {
            q(aVar);
        } else {
            l.d(this.l, this.g, 4, new l.d(this, aVar) { // from class: com.xunmeng.pinduoduo.timeline.g.b
                private final a b;
                private final k.a c;

                @Override // com.xunmeng.pinduoduo.timeline.g.l.d
                public void a(boolean z) {
                    this.b.b(this.c, z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = aVar;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(k.a aVar, boolean z) {
        PLog.logI("TIMELINE_NEW_CHECKER.AutoOpenProcessor", "openTimeline result is " + z, "0");
        if (z) {
            if (aVar != null) {
                aVar.a(j.e(this.m, 2));
                return;
            }
            return;
        }
        q(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public a(PDDFragment pDDFragment, JSONObject jSONObject, FrameLayout frameLayout, TimelineInternalService timelineInternalService) {
        super(pDDFragment, jSONObject, frameLayout, timelineInternalService);
    }
}
