package com.xunmeng.pinduoduo.goods.z;

import android.content.Context;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class y extends Trackable<String> implements l {

    /* renamed from: a  reason: collision with root package name */
    int f16329a;
    String b;

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        if (this.t == 0) {
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(context).h("first_page_id", this.b).h("group_goodsid", (String) this.t).f("groupgoods_idx", this.f16329a).b(7893849).o().p();
    }

    public y(String str, int i, String str2) {
        super(str);
        this.f16329a = i;
        this.b = str2;
    }
}
