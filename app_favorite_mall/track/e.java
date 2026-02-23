package com.xunmeng.pinduoduo.app_favorite_mall.track;

import android.content.Context;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.ArrivalLiveEntrance;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends Trackable<ArrivalLiveEntrance> {

    /* renamed from: a  reason: collision with root package name */
    private Context f7454a;

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public void track() {
        Context context;
        if (this.t != 0 && (context = this.f7454a) != null) {
            com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(context).pageElSn(1830374).impr().track();
            if (((ArrivalLiveEntrance) this.t).isValidNavi()) {
                com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.f7454a).pageElSn(1937042).impr().track();
            }
        }
    }

    public e(Context context, ArrivalLiveEntrance arrivalLiveEntrance, String str) {
        super(arrivalLiveEntrance, str);
        this.f7454a = context;
    }
}
