package com.xunmeng.pinduoduo.app_favorite_mall.track;

import android.content.Context;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.a.b;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k extends Trackable<b.c> {

    /* renamed from: a  reason: collision with root package name */
    private int f7457a;
    private Context b;
    private int c;

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public void track() {
        int i = this.c;
        if (i != 0) {
            if (i == 1) {
                com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.b).pageElSn(3562162).append("is_top", this.f7457a).impr().track();
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.b).pageElSn(3562161).append("is_top", this.f7457a).append("feeds_type", ((b.c) this.t).c()).append("p_rec", (Object) ((b.c) this.t).a()).append("publisher_id", ((b.c) this.t).b()).impr().track();
    }

    public k(b.c cVar, int i, int i2, Context context) {
        super(cVar);
        int i3;
        this.b = context;
        this.c = i;
        if (i2 == 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        this.f7457a = i3;
    }
}
