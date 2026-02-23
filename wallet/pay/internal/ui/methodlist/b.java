package com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist;

import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.pinduoduo.wallet.common.card.CardInfo;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.paytypelist.b;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayPromotionCard;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayTypeData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public a f25897a;
    private final boolean d;
    private final boolean e;
    private final boolean f;
    private final String g;
    private final String h;
    private final PayTypeData i;
    private final List<PayTypeData> j;
    private final List<PayPromotionCard> k;
    private ItemFlex l;
    private final LayoutInflater m;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void b(PayTypeData payTypeData);

        void c();

        void d(PayTypeData payTypeData);

        void e(PayPromotionCard payPromotionCard);

        void f(PayPromotionCard payPromotionCard);

        void g(CardInfo cardInfo);
    }

    public b(List<PayTypeData> list, PayTypeData payTypeData, List<PayPromotionCard> list2, boolean z, String str) {
        this(list, payTypeData, list2, z, false, false, str, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(PayTypeData payTypeData) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075O5\u0005\u0007%s", "0", payTypeData);
        a aVar = this.f25897a;
        if (aVar != null) {
            aVar.b(payTypeData);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 1 && i != 2 && i != 3) {
            if (i != 5) {
                if (i != 6) {
                    return com.xunmeng.pinduoduo.wallet.common.widget.f.a();
                }
            } else {
                return new SimpleHolder(this.m.inflate(R.layout.pdd_res_0x7f0c095d, viewGroup, false));
            }
        }
        return new f(this.m.inflate(R.layout.pdd_res_0x7f0c0952, viewGroup, false), this.h);
    }

    private void n() {
        boolean z;
        this.l = new ItemFlex();
        List<PayTypeData> list = this.j;
        if (list != null) {
            Iterator V = l.V(list);
            z = false;
            while (V.hasNext()) {
                int i = ((PayTypeData) V.next()).payType;
                if (i != 0) {
                    if (i == 1) {
                        this.l.add(2);
                    }
                } else {
                    this.l.add(3);
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (!z) {
            WalletMarmot.c(this.g);
        }
        if (this.d) {
            this.l.add(1);
        }
        List<PayPromotionCard> list2 = this.k;
        if (list2 != null && l.u(list2) > 0) {
            this.l.add(5);
            for (int i2 = 0; i2 < l.u(this.k); i2++) {
                this.l.add(6);
            }
        }
    }

    private PayTypeData o(int i) {
        List<PayTypeData> list = this.j;
        if (list != null && i >= 0 && i < l.u(list)) {
            return (PayTypeData) l.y(this.j, i);
        }
        return null;
    }

    private PayPromotionCard p(int i) {
        int i2;
        int positionStart = this.l.getPositionStart(6);
        List<PayPromotionCard> list = this.k;
        if (list != null && l.u(list) > (i2 = i - positionStart) && getItemViewType(i) == 6) {
            return (PayPromotionCard) l.y(this.k, i2);
        }
        return null;
    }

    private boolean q(int i) {
        int positionStart = this.l.getPositionStart(5);
        if (positionStart == -1) {
            positionStart = getItemCount();
        }
        if (i >= positionStart - 1) {
            return true;
        }
        return false;
    }

    private boolean r(int i) {
        List<PayPromotionCard> list = this.k;
        if (list == null || l.u(list) <= 0 || i >= (this.l.getPositionStart(6) + l.u(this.k)) - 1) {
            return true;
        }
        return false;
    }

    private boolean s() {
        List<PayPromotionCard> list = this.k;
        if (list != null && l.u(list) > 0) {
            return true;
        }
        return false;
    }

    private boolean t(PayTypeData payTypeData) {
        PayTypeData payTypeData2;
        if (payTypeData != null && (payTypeData2 = this.i) != null) {
            return payTypeData.equals(payTypeData2);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(PayPromotionCard payPromotionCard) {
        this.f25897a.e(payPromotionCard);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Integer num = (Integer) V.next();
                PayTypeData o = o(p.b(num));
                if (o != null) {
                    arrayList.add(new c(o));
                } else {
                    PayPromotionCard p = p(p.b(num));
                    if (p != null) {
                        arrayList.add(new C0942b(p, com.pushsdk.a.d + num));
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.l.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.l.getItemViewType(i);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        a aVar;
        PayPromotionCard payPromotionCard;
        a aVar2;
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof c) {
                    PayTypeData payTypeData = (PayTypeData) ((c) trackable).t;
                    if (payTypeData != null && (aVar = this.f25897a) != null) {
                        aVar.d(payTypeData);
                    }
                } else if ((trackable instanceof C0942b) && (payPromotionCard = (PayPromotionCard) ((C0942b) trackable).t) != null && (aVar2 = this.f25897a) != null) {
                    aVar2.f(payPromotionCard);
                }
            }
        }
    }

    public b(List<PayTypeData> list, PayTypeData payTypeData, List<PayPromotionCard> list2, boolean z, boolean z2, boolean z3, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        this.l = new ItemFlex();
        this.m = LayoutInflater.from(NewBaseApplication.c());
        this.j = list;
        this.i = payTypeData;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = str;
        this.h = str2;
        if (list2 != null && arrayList != null) {
            arrayList.addAll(list2);
        }
        n();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int itemViewType = getItemViewType(i);
        if (viewHolder instanceof f) {
            boolean z = false;
            if (itemViewType != 1) {
                if (itemViewType != 2) {
                    if (itemViewType != 3) {
                        if (itemViewType == 6) {
                            final PayPromotionCard p = p(i);
                            if (p != null) {
                                b.C0940b c0940b = new b.C0940b();
                                c0940b.c = r(i);
                                c0940b.g = true;
                                ((f) viewHolder).q(p, c0940b, new b.a(this, p) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist.d
                                    private final b c;
                                    private final PayPromotionCard d;

                                    @Override // com.xunmeng.pinduoduo.wallet.common.paytypelist.b.a
                                    public void a() {
                                        this.c.b(this.d);
                                    }

                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    {
                                        this.c = this;
                                        this.d = p;
                                    }

                                    @Override // com.xunmeng.pinduoduo.wallet.common.paytypelist.b.a
                                    public void b(CardInfo cardInfo) {
                                        com.xunmeng.pinduoduo.wallet.common.paytypelist.d.a(this, cardInfo);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                    } else {
                        final PayTypeData o = o(i);
                        if (o != null) {
                            String str = o.displayTitle;
                            if (TextUtils.isEmpty(str)) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Nu", "0");
                                WalletMarmot.d(WalletMarmot.MarmotError.BALANCE_TITLE_IS_NULL).l();
                                str = ImString.format(R.string.wallet_pay_method_balance_desc, new Object[0]);
                            }
                            SpannableString a2 = com.xunmeng.pinduoduo.wallet.common.a.b.a(str, viewHolder.itemView.getContext());
                            b.C0940b c0940b2 = new b.C0940b();
                            c0940b2.b = o.isSupport();
                            c0940b2.c = q(i);
                            c0940b2.f = s();
                            if (t(o) && !o.notShowSelectedIcon) {
                                z = true;
                            }
                            c0940b2.f25633a = z;
                            c0940b2.e = this.f;
                            ((f) viewHolder).p(a2, o.displayMsg, o, c0940b2, new b.a(this, o) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist.c
                                private final b c;
                                private final PayTypeData d;

                                @Override // com.xunmeng.pinduoduo.wallet.common.paytypelist.b.a
                                public void a() {
                                    this.c.c(this.d);
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.c = this;
                                    this.d = o;
                                }

                                @Override // com.xunmeng.pinduoduo.wallet.common.paytypelist.b.a
                                public void b(CardInfo cardInfo) {
                                    com.xunmeng.pinduoduo.wallet.common.paytypelist.d.a(this, cardInfo);
                                }
                            });
                            return;
                        }
                    }
                } else {
                    final PayTypeData o2 = o(i);
                    if (o2 != null) {
                        b.C0940b c0940b3 = new b.C0940b();
                        c0940b3.c = q(i);
                        c0940b3.f = s();
                        if (t(o2) && !o2.notShowSelectedIcon && o2.isSupport()) {
                            z = true;
                        }
                        c0940b3.f25633a = z;
                        c0940b3.b = o2.isSupport();
                        o2.subTitle = o2.displayMsg;
                        c0940b3.d = this.e;
                        c0940b3.e = this.f;
                        ((f) viewHolder).k(o2, c0940b3, new b.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist.b.1
                            @Override // com.xunmeng.pinduoduo.wallet.common.paytypelist.b.a
                            public void a() {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ns\u0005\u0007%s", "0", o2);
                                if (b.this.f25897a != null) {
                                    b.this.f25897a.b(o2);
                                }
                            }

                            @Override // com.xunmeng.pinduoduo.wallet.common.paytypelist.b.a
                            public void b(CardInfo cardInfo) {
                                if (b.this.f25897a != null) {
                                    b.this.f25897a.g(cardInfo);
                                }
                            }
                        });
                        return;
                    }
                }
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075NP", "0");
                ((f) viewHolder).i();
                return;
            }
            String c2 = com.xunmeng.pinduoduo.wallet.common.c.a.c(R.string.wallet_pay_method_new_card_desc_promotion, this.h);
            b.C0940b c0940b4 = new b.C0940b();
            c0940b4.b = true;
            c0940b4.c = q(i);
            c0940b4.f = s();
            c0940b4.f25633a = false;
            ((f) viewHolder).m(c2, c0940b4, new b.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist.b.2
                @Override // com.xunmeng.pinduoduo.wallet.common.paytypelist.b.a
                public void a() {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Nq", "0");
                    if (b.this.f25897a != null) {
                        b.this.f25897a.c();
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.paytypelist.b.a
                public void b(CardInfo cardInfo) {
                    com.xunmeng.pinduoduo.wallet.common.paytypelist.d.a(this, cardInfo);
                }
            });
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist.b$b  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    static class C0942b extends Trackable<PayPromotionCard> {
        C0942b(PayPromotionCard payPromotionCard, String str) {
            super(payPromotionCard, str);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    static class c extends Trackable<PayTypeData> {
        c(PayTypeData payTypeData) {
            super(payTypeData);
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
