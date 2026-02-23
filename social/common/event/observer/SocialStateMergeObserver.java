package com.xunmeng.pinduoduo.social.common.event.observer;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.social.common.event.b;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class SocialStateMergeObserver extends BaseSocialObserver {
    private Comparator<b> stateComparable = new Comparator<b>() { // from class: com.xunmeng.pinduoduo.social.common.event.observer.SocialStateMergeObserver.1
        @Override // java.util.Comparator
        /* renamed from: b */
        public int compare(b bVar, b bVar2) {
            if (bVar != null && bVar2 != null) {
                return SocialStateMergeObserver.this.compareWithScid(bVar.b, bVar2.b);
            }
            return 0;
        }
    };

    public abstract void onDataSetChanged(List<com.xunmeng.pinduoduo.social.common.event.a> list, JSONObject jSONObject);

    @Override // com.xunmeng.pinduoduo.social.common.event.observer.BaseSocialObserver
    protected void executeNow() {
        Iterator V = l.V(this.queue);
        while (V.hasNext()) {
            b bVar = (b) V.next();
            if (!bVar.c) {
                onDataSetChanged(bVar.g(), bVar.b);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.event.observer.BaseSocialObserver
    protected void merge() {
        Collections.sort(this.queue, this.stateComparable);
        b bVar = (b) l.y(this.queue, 0);
        for (int i = 1; i < l.u(this.queue); i++) {
            b bVar2 = (b) l.y(this.queue, i);
            if (bVar.b == bVar2.b) {
                bVar.g().add(bVar2.f21820a);
                bVar.b = bVar2.b;
                bVar2.c = true;
            } else {
                bVar = bVar2;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.event.observer.BaseSocialObserver
    protected boolean shouldMerged() {
        return true;
    }
}
