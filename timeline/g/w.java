package com.xunmeng.pinduoduo.timeline.g;

import android.text.TextUtils;
import android.widget.FrameLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.timeline.g.k;
import com.xunmeng.pinduoduo.timeline.g.l;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class w extends k {
    private boolean d;

    @Override // com.xunmeng.pinduoduo.timeline.g.k
    public void a(final k.a aVar) {
        l.c(this.l, this.j, new l.c(this, aVar) { // from class: com.xunmeng.pinduoduo.timeline.g.x
            private final w b;
            private final k.a c;

            @Override // com.xunmeng.pinduoduo.timeline.g.l.c
            public void a(int i) {
                this.b.c(this.c, i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = aVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public w(PDDFragment pDDFragment, JSONObject jSONObject, FrameLayout frameLayout, TimelineInternalService timelineInternalService) {
        super(pDDFragment, jSONObject, frameLayout, timelineInternalService);
        boolean z;
        if (jSONObject != null && jSONObject.optBoolean("force_soc_target_jump")) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(k.a aVar, int i) {
        if (!s()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cD", "0");
        } else if (this.d && !TextUtils.isEmpty(this.m) && i != 2) {
            if (aVar != null) {
                aVar.a(j.e(this.m, i));
            }
        } else {
            PLog.logI("TIMELINE_NEW_CHECKER.TimelineStateProcessorNew", "process getTimelineState timelineState is " + i, "0");
            if (i != 1 && i != 3) {
                if (aVar != null) {
                    aVar.a(j.e(this.m, i));
                    return;
                }
                return;
            }
            r(aVar, i);
        }
    }
}
