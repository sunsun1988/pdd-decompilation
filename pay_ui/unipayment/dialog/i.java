package com.xunmeng.pinduoduo.pay_ui.unipayment.dialog;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.pay_ui.unipayment.c.a;
import com.xunmeng.pinduoduo.pay_ui.unipayment.c.g;
import com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.i;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i extends RecyclerView.Adapter implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18940a;
    public com.xunmeng.pinduoduo.pay_core.common.b.c b;
    public final a c;
    private com.xunmeng.pinduoduo.pay_core.unipayment.b.b i;
    private final a.C0772a j;
    private LayoutInflater k;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.i$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 extends SimpleHolder {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f18941a;

        @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
        public void bindData(Object obj) {
            if (com.android.efix.d.c(new Object[]{obj}, this, f18941a, false, 22555).f1422a) {
                return;
            }
            this.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.k

                /* renamed from: a  reason: collision with root package name */
                private final i.AnonymousClass1 f18943a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f18943a.c(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18943a = this;
                }
            });
        }

        AnonymousClass1(View view) {
            super(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(View view) {
            i.this.f();
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void g(int i);

        void h(String str);

        void i(List<com.xunmeng.pinduoduo.pay_core.entity.pay.a> list);
    }

    private void l() {
        if (com.android.efix.d.c(new Object[0], this, f18940a, false, 22577).f1422a) {
            return;
        }
        this.c.g(getItemCount() - 1);
    }

    private LayoutInflater m(Context context) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{context}, this, f18940a, false, 22592);
        if (c2.f1422a) {
            return (LayoutInflater) c2.b;
        }
        if (this.k == null) {
            this.k = LayoutInflater.from(context);
        }
        return this.k;
    }

    private com.xunmeng.pinduoduo.pay_core.unipayment.item.d n(int i) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f18940a, false, 22594);
        if (c2.f1422a) {
            return (com.xunmeng.pinduoduo.pay_core.unipayment.item.d) c2.b;
        }
        if (i >= 0 && i < l.u(this.i.h())) {
            return (com.xunmeng.pinduoduo.pay_core.unipayment.item.d) l.y(this.i.h(), i);
        }
        return null;
    }

    public void d(com.xunmeng.pinduoduo.pay_core.unipayment.b.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, f18940a, false, 22560).f1422a) {
            return;
        }
        this.i = bVar;
        this.j.f18925a = 2;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074if", "0");
        notifyDataSetChanged();
    }

    public void e(com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar) {
        int g;
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{dVar}, this, f18940a, false, 22588).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.pay_core.common.b.c cVar = this.b;
        if (cVar != null) {
            cVar.e(dVar.b);
        }
        com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar2 = this.i.f18914a;
        z = (dVar2 == null || !dVar2.j) ? false : false;
        boolean z2 = dVar.j;
        if (dVar.equals(dVar2)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074iz", "0");
            return;
        }
        this.i.n(dVar);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074iQ", "0");
        this.j.f18925a = 0;
        int g2 = g(dVar);
        if (z2 != dVar.j) {
            notifyItemChanged(g2, "payload_select");
        }
        if (dVar2 != null && dVar2.j != z && (g = g(dVar2)) != g2) {
            notifyItemChanged(g, "payload_select");
        }
        if (dVar.t != null) {
            this.c.i(dVar.t);
        }
    }

    public void f() {
        if (com.android.efix.d.c(new Object[0], this, f18940a, false, 22590).f1422a) {
            return;
        }
        int itemCount = getItemCount();
        this.i.o();
        int itemCount2 = getItemCount() - itemCount;
        Logger.logI("Pay.UniPaymentListAdapter", "[onPaymentItemUpdate] user control, delta: " + itemCount2, "0");
        this.j.f18925a = 0;
        if (itemCount2 >= 0) {
            notifyItemChanged(itemCount - 1, 1);
            if (itemCount2 > 0) {
                notifyItemRangeInserted(itemCount, itemCount2);
            }
        } else {
            notifyItemRemoved(itemCount - 1);
        }
        l();
        com.xunmeng.pinduoduo.pay_core.common.b.c cVar = this.b;
        if (cVar != null) {
            cVar.g();
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{list}, this, f18940a, false, 22598);
        if (c2.f1422a) {
            return (List) c2.b;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                int b2 = p.b((Integer) V.next());
                if (1 == getItemViewType(b2)) {
                    arrayList.add(new c(null));
                } else {
                    com.xunmeng.pinduoduo.pay_core.unipayment.item.d n = n(b2);
                    if (n != null) {
                        arrayList.add(new b(n));
                    }
                }
            }
        }
        return arrayList;
    }

    public int g(com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{dVar}, this, f18940a, false, 22596);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        List<com.xunmeng.pinduoduo.pay_core.unipayment.item.d> d = this.i.d();
        for (int i = 0; i < l.u(d); i++) {
            if (dVar.equals(l.y(d, i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f18940a, false, 22586);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        return l.u(this.i.h()) + (this.i.j() ? 1 : 0);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f18940a, false, 22574);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        int u = l.u(this.i.h());
        if (i >= u) {
            return (this.i.j() && i == u) ? 1 : 0;
        }
        com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar = (com.xunmeng.pinduoduo.pay_core.unipayment.item.d) l.y(this.i.h(), i);
        if (dVar instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.item.d) {
            return -2;
        }
        if (dVar instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.item.a) {
            return -3;
        }
        if (dVar instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.item.c) {
            return -4;
        }
        if (dVar instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.item.b) {
            return -5;
        }
        return -1;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        float f;
        float f2;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f18940a, false, 22584).f1422a) {
            return;
        }
        final com.xunmeng.pinduoduo.pay_core.unipayment.item.d n = n(i);
        if (n != null) {
            viewHolder.itemView.setOnClickListener(new View.OnClickListener(this, n) { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.j

                /* renamed from: a  reason: collision with root package name */
                private final i f18942a;
                private final com.xunmeng.pinduoduo.pay_core.unipayment.item.d b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f18942a.h(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18942a = this;
                    this.b = n;
                }
            });
        }
        if (viewHolder instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.c.k) {
            ((com.xunmeng.pinduoduo.pay_ui.unipayment.c.k) viewHolder).d(n, this.j);
            return;
        }
        final com.xunmeng.pinduoduo.pay_ui.unipayment.item.e eVar = null;
        if (viewHolder instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.c.g) {
            com.xunmeng.pinduoduo.pay_ui.unipayment.c.g gVar = (com.xunmeng.pinduoduo.pay_ui.unipayment.c.g) viewHolder;
            if (n instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.item.e) {
                eVar = (com.xunmeng.pinduoduo.pay_ui.unipayment.item.e) n;
            }
            gVar.k(eVar, this.j);
            gVar.j = new g.a() { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.i.2
                public static com.android.efix.a c;

                @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.c.g.a
                public void a(boolean z) {
                    if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 22556).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.pay_ui.unipayment.item.e eVar2 = eVar;
                    if (eVar2 != null) {
                        i.this.e(eVar2);
                    }
                    if (z) {
                        i.this.c.h(ImString.getString((int) R.string.app_pay_pay_installment_term_not_optional));
                    }
                }

                @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.c.g.a
                public void b() {
                    com.xunmeng.pinduoduo.pay_ui.unipayment.item.e eVar2;
                    if (!com.android.efix.d.c(new Object[0], this, c, false, 22564).f1422a && (eVar2 = eVar) != null) {
                        i.this.c.g(i.this.g(eVar2));
                    }
                }
            };
        } else if (viewHolder instanceof SimpleHolder) {
            ((SimpleHolder) viewHolder).bindData(null);
            if (getItemViewType(i) == 1) {
                TextView textView = (TextView) viewHolder.itemView.findViewById(R.id.pdd_res_0x7f0919af);
                IconView iconView = (IconView) viewHolder.itemView.findViewById(R.id.pdd_res_0x7f090b53);
                boolean A = com.xunmeng.pinduoduo.app_pay.a.A();
                float f3 = 13.0f;
                if (A) {
                    f = 16.0f;
                } else {
                    f = 13.0f;
                }
                textView.setTextSize(1, f);
                if (!A) {
                    f3 = 9.0f;
                }
                iconView.setTextSize(f3);
                if (viewHolder.itemView.getLayoutParams() != null) {
                    ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
                    if (A) {
                        f2 = 40.0f;
                    } else {
                        f2 = 36.0f;
                    }
                    layoutParams.height = ScreenUtil.dip2px(f2);
                }
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i), list}, this, f18940a, false, 22583).f1422a) {
            return;
        }
        if (!list.isEmpty()) {
            if ((viewHolder instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.c.a) && l.R("payload_select", l.y(list, 0))) {
                ((com.xunmeng.pinduoduo.pay_ui.unipayment.c.a) viewHolder).a(n(i));
            } else if ((viewHolder instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.c.g) && l.R("item_locked", l.y(list, 0))) {
                ((com.xunmeng.pinduoduo.pay_ui.unipayment.c.g) viewHolder).l();
            }
            z = true;
        }
        if (!z) {
            onBindViewHolder(viewHolder, i);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f18940a, false, 22575);
        if (c2.f1422a) {
            return (RecyclerView.ViewHolder) c2.b;
        }
        if (i != -5) {
            if (i != -4) {
                if (i != -3) {
                    if (i != -2) {
                        if (i != -1) {
                            if (i != 1) {
                                return new SimpleHolder(m(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c00ad, viewGroup, false));
                            }
                            return new AnonymousClass1(m(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c03c3, viewGroup, false));
                        }
                        return new com.xunmeng.pinduoduo.pay_ui.unipayment.c.k(m(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c03c1, viewGroup, false));
                    }
                } else {
                    return new com.xunmeng.pinduoduo.pay_ui.unipayment.c.b(m(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c03bf, viewGroup, false));
                }
            }
            return new com.xunmeng.pinduoduo.pay_ui.unipayment.c.g(m(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c03c0, viewGroup, false));
        }
        return new com.xunmeng.pinduoduo.pay_ui.unipayment.c.c(m(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c03c1, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        com.xunmeng.pinduoduo.pay_core.common.b.c cVar;
        if (!com.android.efix.d.c(new Object[]{list}, this, f18940a, false, 22600).f1422a && list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof b) {
                    b bVar = (b) trackable;
                    if (this.b != null && bVar.t != 0) {
                        this.b.d(((com.xunmeng.pinduoduo.pay_core.unipayment.item.d) bVar.t).b);
                    }
                } else if ((trackable instanceof c) && (cVar = this.b) != null) {
                    cVar.f();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f18940a, false, 22603).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    public i(com.xunmeng.pinduoduo.pay_core.unipayment.b.b bVar, a aVar) {
        a.C0772a c0772a = new a.C0772a();
        this.j = c0772a;
        this.i = bVar;
        this.c = aVar;
        c0772a.f18925a = 1;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class b extends Trackable<com.xunmeng.pinduoduo.pay_core.unipayment.item.d> {
        public b(com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar) {
            super(dVar);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class c extends Trackable {
        public c(Object obj) {
            super(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar, View view) {
        e(dVar);
    }
}
