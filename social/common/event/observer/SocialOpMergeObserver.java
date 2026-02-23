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
public abstract class SocialOpMergeObserver extends BaseSocialObserver {
    private Comparator<b> operatorComparable = new Comparator<b>() { // from class: com.xunmeng.pinduoduo.social.common.event.observer.SocialOpMergeObserver.1
        @Override // java.util.Comparator
        /* renamed from: b */
        public int compare(b bVar, b bVar2) {
            if (bVar == null || bVar2 == null || bVar.f21820a == null || bVar2.f21820a == null) {
                return 0;
            }
            if (bVar.f21820a.d == bVar2.f21820a.d) {
                return SocialOpMergeObserver.this.compareWithScid(bVar.b, bVar2.b);
            }
            if (bVar.f21820a.d > bVar2.f21820a.d) {
                return 1;
            }
            return -1;
        }
    };

    public abstract void onDataSetChanged(com.xunmeng.pinduoduo.social.common.event.a aVar, List<JSONObject> list);

    @Override // com.xunmeng.pinduoduo.social.common.event.observer.BaseSocialObserver
    protected void executeNow() {
        Iterator V = l.V(this.queue);
        while (V.hasNext()) {
            b bVar = (b) V.next();
            if (!bVar.c) {
                onDataSetChanged(bVar.f21820a, bVar.e());
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.event.observer.BaseSocialObserver
    protected void merge() {
        Collections.sort(this.queue, this.operatorComparable);
        b bVar = (b) l.y(this.queue, 0);
        for (int i = 1; i < l.u(this.queue); i++) {
            b bVar2 = (b) l.y(this.queue, i);
            if (bVar.f21820a == bVar2.f21820a) {
                JSONObject jSONObject = ((b) l.y(this.queue, i - 1)).b;
                JSONObject jSONObject2 = bVar2.b;
                if (jSONObject != jSONObject2) {
                    bVar.e().add(jSONObject2);
                }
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
