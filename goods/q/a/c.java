package com.xunmeng.pinduoduo.goods.q.a;

import android.content.Context;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.goods.util.ao;
import com.xunmeng.pinduoduo.goods.util.k;
import com.xunmeng.pinduoduo.goods.util.m;
import com.xunmeng.pinduoduo.goods.utils.track.b;
import com.xunmeng.pinduoduo.router.e;
import com.xunmeng.pinduoduo.util.aq;
import com.xunmeng.pinduoduo.util.impr.GoodsTrackable;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.SimpleTrackable;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements View.OnClickListener, a, ITrack {
    public boolean b;
    private PDDFragment h;
    private Context i;
    private d j;
    private b k;
    private View m;
    private ao o;
    private final int g = 7;
    private boolean n = false;
    private LoadingViewHolder l = new LoadingViewHolder();

    private void p() {
        List<Goods> b = this.k.b();
        if (com.xunmeng.pinduoduo.goods.util.d.d(b)) {
            this.j.k();
        } else {
            this.j.j(b);
        }
        this.o.C(false);
    }

    @Override // com.xunmeng.pinduoduo.goods.q.a.a
    public void a(Context context, Goods goods) {
        int i;
        int i2;
        if (goods == null) {
            String str = m.n() + "?" + aq.a(this.k.e());
            b.a b = com.xunmeng.pinduoduo.goods.utils.track.b.b(context);
            if (this.b) {
                i2 = 2526545;
            } else {
                i2 = 53659;
            }
            e.k(context, str, b.b(i2).n().p());
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ey", "0");
            return;
        }
        b.a b2 = com.xunmeng.pinduoduo.goods.utils.track.b.b(context);
        if (this.b) {
            i = 2526544;
        } else {
            i = 49315;
        }
        e.n(context, goods, b2.b(i).n().h("rec_goods_id", goods.goods_id).l(goods.ad, goods.p_rec, goods.p_search).j(this.k.f(goods)).p());
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073EI", "0");
    }

    public void c(boolean z) {
        if (z && this.j.m()) {
            this.j.k();
            this.o.C(true);
        }
    }

    public void d(String str, List<Goods> list) {
        this.k.c(str, list);
        p();
    }

    public void e() {
        if (this.j.m()) {
            this.j.k();
            this.o.C(true);
        }
    }

    public void f() {
        if (this.j.m()) {
            this.j.k();
            this.o.C(true);
            return;
        }
        p();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && !list.isEmpty()) {
            LinkedList linkedList = new LinkedList();
            List<Goods> b = this.k.b();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                int b2 = p.b((Integer) V.next());
                if (b2 < 7) {
                    if (b != null && b2 < l.u(b)) {
                        linkedList.add(new GoodsTrackable((Goods) l.y(b, b2), b2));
                    }
                } else {
                    linkedList.add(new SimpleTrackable(this.k.d()));
                }
            }
            return linkedList;
        }
        return null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.j.m()) {
            this.j.k();
            this.o.C(true);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Eb", "0");
            return;
        }
        p();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ec", "0");
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        int i;
        int i2;
        if (list == null) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if ((trackable instanceof GoodsTrackable) && (trackable.t instanceof Goods)) {
                Goods goods = (Goods) trackable.t;
                b.a b = com.xunmeng.pinduoduo.goods.utils.track.b.b(this.i);
                if (this.b) {
                    i2 = 2526544;
                } else {
                    i2 = 49315;
                }
                b.b(i2).o().h("rec_goods_id", goods.goods_id).l(goods.ad, goods.p_rec, goods.p_search).j(((GoodsTrackable) trackable).idx).p();
            } else if (trackable instanceof SimpleTrackable) {
                b.a b2 = com.xunmeng.pinduoduo.goods.utils.track.b.b(this.i);
                if (this.b) {
                    i = 2526545;
                } else {
                    i = 53659;
                }
                b2.b(i).o().p();
            }
        }
    }

    public c(PDDFragment pDDFragment, com.xunmeng.pinduoduo.goods.model.m mVar, String str, String str2, View view, ao aoVar) {
        this.h = pDDFragment;
        this.i = view.getContext();
        this.b = k.b(mVar);
        this.j = new d(this, view, 7);
        this.k = new b(mVar, str, str2);
        this.o = aoVar;
        this.m = view;
        this.j.f = this;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
