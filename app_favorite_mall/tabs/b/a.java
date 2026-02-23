package com.xunmeng.pinduoduo.app_favorite_mall.tabs.b;

import android.content.Context;
import com.xunmeng.pinduoduo.app_favorite_mall.f.o;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends Trackable<String> {

    /* renamed from: a  reason: collision with root package name */
    private String f7426a;
    private Context b;

    public a(Context context, int i) {
        super(com.pushsdk.a.d + i);
        this.b = context;
        this.f7426a = com.pushsdk.a.d + i;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public void track() {
        super.track();
        o.b(this.b).pageElSn(6754523).appendSafely("tab_type", this.f7426a).impr().track();
    }
}
