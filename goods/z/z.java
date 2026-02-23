package com.xunmeng.pinduoduo.goods.z;

import android.content.Context;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class z extends Trackable<String> implements l {

    /* renamed from: a  reason: collision with root package name */
    int f16330a;

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        if (this.t == 0) {
            return;
        }
        if (this.f16330a == -1) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(3719588).o().p();
        } else {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(context).f("pic_num", this.f16330a).b(3719589).o().p();
        }
    }

    public z(String str, int i) {
        super(str);
        this.f16330a = i;
    }
}
