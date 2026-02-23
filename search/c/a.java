package com.xunmeng.pinduoduo.search.c;

import android.support.v7.widget.RecyclerView;
import com.aimi.android.hybrid.module.AMNotification;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends RecyclerView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    private long f20106a = 0;
    private int b = 0;
    private int c = 0;
    private int d = 0;

    private static void e(String str, int i, int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(LivePlayUrlEntity.PLUS_SIGN, i);
            jSONObject2.put("y", i2);
            jSONObject.put("pos", jSONObject2);
            AMNotification.get().broadcast(str, jSONObject);
        } catch (Exception e) {
            PLog.logE("Search.CouponOnScrollListener", l.s(e), "0");
        }
    }

    @Override // android.support.v7.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1 && this.d == 0) {
            e("onHighLayerScrollBegin", -this.b, -this.c);
        } else if (i == 0) {
            e("onHighLayerScrollEnd", -this.b, -this.c);
        } else if (this.d == 0) {
            e("onHighLayerScrollBegin", -this.b, -this.c);
        } else {
            e("onHighLayerScrollMove", -this.b, -this.c);
        }
        this.d = i;
    }

    @Override // android.support.v7.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        this.b -= i;
        this.c -= i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f20106a < 100) {
            return;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        this.f20106a = currentTimeMillis;
        e("onHighLayerScrollMove", -this.b, -this.c);
    }
}
