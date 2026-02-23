package com.xunmeng.pinduoduo.goods.b;

import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.b.o;
import com.xunmeng.pinduoduo.goods.entity.f;
import com.xunmeng.pinduoduo.goods.util.aq;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.an;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.pinduoduo.widget.HorizontalRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l extends o implements MessageReceiver, com.xunmeng.pinduoduo.goods.holder.c.a {
    private GoodsViewModel E;

    /* renamed from: a  reason: collision with root package name */
    public String f15670a;
    an b;

    @Override // com.xunmeng.pinduoduo.goods.b.o, com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        int i;
        f.a aVar;
        ArrayList arrayList = null;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            if (this.m == null) {
                return null;
            }
            arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if (b == 0 && this.l != null) {
                    arrayList.add(new com.xunmeng.pinduoduo.goods.z.y(this.l.f15806a, 0, this.f15670a));
                } else if (b >= 2 && this.q != null && b - 2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.q) && (aVar = (f.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.q, i)) != null) {
                    arrayList.add(new com.xunmeng.pinduoduo.goods.z.y(aVar.f15806a, i + 1, this.f15670a));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.goods.b.o
    public void c() {
        com.xunmeng.pinduoduo.goods.entity.f fVar;
        if (this.m == null || (fVar = this.m.d) == null) {
            return;
        }
        if (com.xunmeng.pinduoduo.goods.util.j.bq()) {
            this.r = fVar.d();
        } else {
            this.r = fVar.c();
        }
        this.q = fVar.b();
        this.o = new o.b(this) { // from class: com.xunmeng.pinduoduo.goods.b.m
            private final l b;

            @Override // com.xunmeng.pinduoduo.goods.b.o.b
            public void a(int i, int i2) {
                this.b.i(i, i2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.goods.b.o
    public void d(int i) {
        int i2;
        String str = com.pushsdk.a.d;
        int i3 = 0;
        if (i == 0 && this.l != null) {
            str = this.l.f15806a;
        } else if (i >= 2 && this.q != null && (i2 = i - 2) < com.xunmeng.pinduoduo.aop_defensor.l.u(this.q)) {
            i3 = i2 + 1;
            f.a aVar = (f.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.q, i2);
            if (aVar != null) {
                str = aVar.f15806a;
            }
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.p).h("first_page_id", this.f15670a).h("group_goodsid", str).f("groupgoods_idx", i3).b(7893849).n().p();
    }

    public void e(aq aqVar) {
        this.m = aqVar;
        com.xunmeng.pinduoduo.goods.entity.f fVar = aqVar.d;
        if (fVar == null) {
            return;
        }
        this.l = fVar.f15805a;
        this.q = fVar.b();
        if (this.n != null) {
            this.n.c();
        }
    }

    public void f() {
        if (this.n == null) {
            return;
        }
        if (this.l != null && this.l.g()) {
            this.n.c();
        } else if (this.q == null) {
        } else {
            int i = 2;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.q);
            while (V.hasNext()) {
                if (((f.a) V.next()).g()) {
                    this.n.d(i);
                    return;
                }
                i++;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.b.o, android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.q == null) {
            return 2;
        }
        return 2 + com.xunmeng.pinduoduo.aop_defensor.l.u(this.q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(int i, int i2) {
        com.xunmeng.pinduoduo.goods.util.w.b("goods_preview_goods_selected_changed_v2", i, this.m, i2);
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        String optString = message0.payload.optString("goods_id");
        JSONObject optJSONObject = message0.payload.optJSONObject("cross_goods");
        if (optJSONObject != null && this.m != null && TextUtils.equals(this.m.f, optString)) {
            String optString2 = optJSONObject.optString("goods_id");
            String optString3 = optJSONObject.optString("sku_id");
            if (this.l != null && this.q != null && !TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString2)) {
                long u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.q) * 40;
                if (u > 600) {
                    u = 600;
                }
                if (TextUtils.equals(this.l.f15806a, optString2) && TextUtils.equals(this.l.e, optString3)) {
                    JsonElement jsonElement = this.l.c;
                    if (jsonElement != null && !(jsonElement instanceof com.google.gson.j)) {
                        g(0, 0, u);
                        return;
                    }
                    return;
                }
                for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.q); i++) {
                    f.a aVar = (f.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.q, i);
                    if (aVar != null && TextUtils.equals(aVar.f15806a, optString2) && TextUtils.equals(aVar.e, optString3)) {
                        JsonElement jsonElement2 = aVar.c;
                        if (jsonElement2 != null && !(jsonElement2 instanceof com.google.gson.j)) {
                            g(2, i + 2, u);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    public l(Context context, f.a aVar, aq aqVar, HorizontalRecyclerView horizontalRecyclerView) {
        super(context, aVar, aqVar, horizontalRecyclerView);
        this.E = null;
        this.v = true;
        if (com.xunmeng.pinduoduo.goods.util.j.bq() && (context instanceof LifecycleOwner)) {
            MessageCenter.getInstance().register(this, "onCrossSkuRefreshEvent");
            GoodsViewModel from = GoodsViewModel.from((LifecycleOwner) context);
            this.E = from;
            if (from != null) {
                from.putMessageRecycler(this);
            }
        }
    }

    public void g(final int i, int i2, long j) {
        d(i2);
        z(i, i2);
        final int A = A(i2);
        this.b = ThreadPool.getInstance().postDelayTaskWithView(this.k, ThreadBiz.Goods, "GoodsPreviewCrossAdapter#selectBySkuCross", new Runnable(this, A, i) { // from class: com.xunmeng.pinduoduo.goods.b.n

            /* renamed from: a  reason: collision with root package name */
            private final l f15671a;
            private final int b;
            private final int c;

            @Override // java.lang.Runnable
            public void run() {
                this.f15671a.h(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15671a = this;
                this.b = A;
                this.c = i;
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(int i, int i2) {
        d(i2);
        z(i, i2);
        com.xunmeng.pinduoduo.goods.util.w.b("goods_preview_goods_selected_changed_v2", A(i2), this.m, i);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c.a
    public void onCleared() {
        MessageCenter.getInstance().unregister(this, "onCrossSkuRefreshEvent");
    }
}
