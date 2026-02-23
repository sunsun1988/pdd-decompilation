package com.xunmeng.pinduoduo.sku_checkout.a;

import android.app.Activity;
import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.BaseAdapter;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.checkout_core.data.c;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.goods.entity.a.d;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.sku_checkout.e.a;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i extends RecyclerView.Adapter implements MessageReceiver, ITrack {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21053a;
    private Activity L;
    private LayoutInflater M;
    private com.xunmeng.pinduoduo.sku_checkout.view.a.c N;
    private a.InterfaceC0876a O;
    private List<String> P;
    private com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a T;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a U;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a V;
    private com.xunmeng.pinduoduo.sku_checkout.j.e W;
    private String X;
    private boolean Y;
    private int Z;
    private com.xunmeng.pinduoduo.sku_checkout.g.a aa;
    private String ab;
    private com.xunmeng.pinduoduo.checkout_core.data.g ac;
    public boolean d;
    public boolean e;
    public long f;
    public boolean g;
    public String i;
    public int j;
    public String k;
    public int l;
    public SkuSection.SkuSizeRec m;
    public boolean o;
    public com.xunmeng.pinduoduo.sku.b.a p;
    public boolean b = true;
    private ItemFlex K = new ItemFlex();
    private final List<List<SkuItem>> Q = new LinkedList();
    private List<SkuEntity> R = new ArrayList();
    private LinkedHashMap<String, SkuItem> S = new LinkedHashMap<>();
    public boolean c = true;
    public int h = 1;
    public boolean n = true;
    private final boolean ad = com.xunmeng.pinduoduo.sku_checkout.i.a.bq();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a extends Trackable<com.xunmeng.pinduoduo.sku.oldForNew.a> implements com.xunmeng.pinduoduo.sku.g.a {
        public static com.android.efix.a b;

        @Override // com.xunmeng.pinduoduo.sku.g.a
        public void a(Context context) {
            if (com.android.efix.d.c(new Object[]{context}, this, b, false, 12292).f1422a) {
                return;
            }
            EventTrackSafetyUtils.with(context).pageElSn(5881525).impr().track();
        }

        public a(com.xunmeng.pinduoduo.sku.oldForNew.a aVar) {
            super(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ SkuItem E(List list) {
        return (SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    private void ae(List<SkuItem> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, f21053a, false, 12331).f1422a && list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                SkuItem skuItem = (SkuItem) V.next();
                if (skuItem.status == 1) {
                    this.S.put(skuItem.key, skuItem);
                    return;
                }
            }
            this.S.put(((SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).key, (SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0));
        }
    }

    private void af(List<SkuItem> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, f21053a, false, 12334).f1422a && list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                SkuItem skuItem = (SkuItem) V.next();
                if (skuItem.status == 1) {
                    this.S.put(skuItem.key, skuItem);
                    return;
                }
            }
            this.S.put(((SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).key, (SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0));
        }
    }

    private int ah(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f21053a, false, 12344);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.n && i == 0) {
            return 0;
        }
        if (I()) {
            i--;
        }
        if (u()) {
            return i - 1;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ai */
    public boolean I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21053a, false, 12347);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar = this.T;
        return aVar != null && aVar.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aj */
    public boolean J() {
        com.xunmeng.pinduoduo.sku_checkout.g.a aVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21053a, false, 12348);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (!this.ad || TextUtils.isEmpty(this.ab) || (aVar = this.aa) == null || aVar.bG() || com.xunmeng.pinduoduo.aop_defensor.l.R("1", this.aa.cg("forbiddenMultiChoose"))) ? false : true;
    }

    private void ak(SimpleHolder simpleHolder, int i) {
        List<SkuItem> list;
        int i2;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{simpleHolder, new Integer(i)}, this, f21053a, false, 12352).f1422a) {
            return;
        }
        TagCloudLayout tagCloudLayout = (TagCloudLayout) simpleHolder.findById(R.id.pdd_res_0x7f091636);
        BaseAdapter adapter = tagCloudLayout.getAdapter();
        if (adapter == null) {
            adapter = new c(this.L, this.N);
            tagCloudLayout.setAdapter(adapter);
        }
        int positionStart = (i - this.K.getPositionStart(0)) + (this.n ? 1 : 0);
        if (positionStart >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q)) {
            list = (List) com.xunmeng.pinduoduo.aop_defensor.l.y(this.Q, positionStart);
        } else {
            list = null;
        }
        if (positionStart == com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1) {
            simpleHolder.setVisibility(R.id.pdd_res_0x7f0905da, 8);
        } else {
            simpleHolder.setVisibility(R.id.pdd_res_0x7f0905da, 0);
        }
        al(list);
        SkuItem skuItem = (SkuItem) com.xunmeng.pinduoduo.arch.foundation.b.f.c(list).g(l.f21057a).h(m.f21058a).j(null);
        if (adapter instanceof c) {
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.ae()) {
                int ah = ah(i);
                if (ah >= 0 && ah < com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q)) {
                    af((List) com.xunmeng.pinduoduo.aop_defensor.l.y(this.Q, ah));
                    if (ag(skuItem)) {
                        z(list);
                    }
                }
                c cVar = (c) adapter;
                if (ag(skuItem) && au()) {
                    z = true;
                }
                cVar.b = z;
            }
            c cVar2 = (c) adapter;
            if (this.n) {
                i2 = this.Z;
            } else {
                i2 = -1;
            }
            cVar2.c(list, i2);
        }
        am(simpleHolder, list, positionStart, skuItem);
    }

    private void al(List<SkuItem> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, f21053a, false, 12357).f1422a && list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ((SkuItem) V.next()).skuNum = this.h;
            }
        }
    }

    private void am(SimpleHolder simpleHolder, List<SkuItem> list, int i, SkuItem skuItem) {
        if (com.android.efix.d.c(new Object[]{simpleHolder, list, new Integer(i), skuItem}, this, f21053a, false, 12360).f1422a) {
            return;
        }
        ViewStub viewStub = (ViewStub) simpleHolder.findById(R.id.pdd_res_0x7f091eba);
        SkuItem skuItem2 = null;
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.T()) {
            skuItem2 = (SkuItem) com.xunmeng.pinduoduo.arch.foundation.b.f.c(list).g(n.f21059a).h(o.f21060a).j(null);
        }
        an(simpleHolder, i, skuItem, skuItem2);
    }

    private void an(SimpleHolder simpleHolder, int i, SkuItem skuItem, SkuItem skuItem2) {
        String str;
        if (com.android.efix.d.c(new Object[]{simpleHolder, new Integer(i), skuItem, skuItem2}, this, f21053a, false, 12362).f1422a) {
            return;
        }
        ViewStub viewStub = (ViewStub) simpleHolder.findById(R.id.pdd_res_0x7f091eba);
        if (viewStub.getParent() != null) {
            viewStub.setLayoutResource(R.layout.pdd_res_0x7f0c051d);
            viewStub.inflate();
        }
        if (skuItem != null) {
            if (i == 1) {
                if (this.L != null && (str = this.k) != null && !TextUtils.isEmpty(str)) {
                    ar(simpleHolder);
                } else if (!TextUtils.isEmpty(this.i)) {
                    aq(simpleHolder);
                } else if (as(skuItem2)) {
                    at(simpleHolder, skuItem2);
                } else if (ap(simpleHolder)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074Wd", "0");
                } else {
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f091b8b, 8);
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f090c12, 8);
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f0904c8, 8);
                    simpleHolder.setOnClickListener(R.id.pdd_res_0x7f090f6c, null);
                }
            } else if (as(skuItem2)) {
                at(simpleHolder, skuItem2);
            } else if (ap(simpleHolder)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Wq", "0");
            } else {
                simpleHolder.setVisibility(R.id.pdd_res_0x7f091b8b, 8);
                simpleHolder.setVisibility(R.id.pdd_res_0x7f090c12, 8);
                simpleHolder.setVisibility(R.id.pdd_res_0x7f0904c8, 8);
                simpleHolder.setOnClickListener(R.id.pdd_res_0x7f090f6c, null);
            }
            simpleHolder.setText(R.id.pdd_res_0x7f091562, skuItem.key);
        }
    }

    private void ao(final SimpleHolder simpleHolder, final d.a aVar) {
        if (com.android.efix.d.c(new Object[]{simpleHolder, aVar}, this, f21053a, false, 12367).f1422a) {
            return;
        }
        simpleHolder.setVisibility(R.id.pdd_res_0x7f0904c8, 0);
        simpleHolder.setText(R.id.pdd_res_0x7f091b8c, aVar.b);
        simpleHolder.setVisibility(R.id.pdd_res_0x7f091b8b, 8);
        simpleHolder.setVisibility(R.id.pdd_res_0x7f090c12, 8);
        if (!TextUtils.isEmpty(aVar.c)) {
            simpleHolder.setVisibility(R.id.pdd_res_0x7f090c13, 0);
            simpleHolder.setOnClickListener(R.id.pdd_res_0x7f090f6c, new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.sku_checkout.a.i.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21054a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (com.android.efix.d.c(new Object[]{view}, this, f21054a, false, 12291).f1422a) {
                        return;
                    }
                    RouterService.getInstance().go(simpleHolder.itemView.getContext(), aVar.c, null);
                    EventTrackSafetyUtils.with(simpleHolder.itemView.getContext()).pageElSn(7802411).click().track();
                }
            });
            return;
        }
        simpleHolder.setVisibility(R.id.pdd_res_0x7f090c13, 8);
        simpleHolder.setOnClickListener(R.id.pdd_res_0x7f090f6c, null);
    }

    private boolean ap(SimpleHolder simpleHolder) {
        com.xunmeng.pinduoduo.sku_checkout.g.a aVar;
        SkuEntity bJ;
        d.a c;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{simpleHolder}, this, f21053a, false, 12369);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (!com.xunmeng.pinduoduo.sku_checkout.i.a.aA() || (aVar = this.aa) == null || (bJ = aVar.bJ()) == null || (c = com.xunmeng.pinduoduo.sku_checkout.i.e.c(bJ.getSku_id(), com.xunmeng.pinduoduo.sku_checkout.i.e.b(this.aa.aa()))) == null) {
            return false;
        }
        EventTrackSafetyUtils.with(simpleHolder.itemView.getContext()).pageElSn(7802411).impr().track();
        ao(simpleHolder, c);
        return true;
    }

    private void aq(SimpleHolder simpleHolder) {
        if (com.android.efix.d.c(new Object[]{simpleHolder}, this, f21053a, false, 12371).f1422a) {
            return;
        }
        simpleHolder.setVisibility(R.id.pdd_res_0x7f0904c8, 4);
        simpleHolder.setVisibility(R.id.pdd_res_0x7f091b8b, 0);
        simpleHolder.setVisibility(R.id.pdd_res_0x7f090c12, 0);
        final ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.i);
        simpleHolder.setOnClickListener(R.id.pdd_res_0x7f090f6c, new View.OnClickListener(this, arrayList) { // from class: com.xunmeng.pinduoduo.sku_checkout.a.p

            /* renamed from: a  reason: collision with root package name */
            private final i f21061a;
            private final List b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f21061a.B(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21061a = this;
                this.b = arrayList;
            }
        });
        if (!this.Y) {
            EventTrackSafetyUtils.with(this.L).pageElSn(648235).impr().track();
            this.Y = true;
        }
    }

    private void ar(SimpleHolder simpleHolder) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{simpleHolder}, this, f21053a, false, 12374).f1422a) {
            return;
        }
        simpleHolder.setVisibility(R.id.pdd_res_0x7f0904c8, 0);
        if (this.j == 4) {
            i = 8;
        }
        simpleHolder.setVisibility(R.id.pdd_res_0x7f090c13, i);
        simpleHolder.setVisibility(R.id.pdd_res_0x7f091b8b, 8);
        simpleHolder.setVisibility(R.id.pdd_res_0x7f090c12, 8);
        simpleHolder.setText(R.id.pdd_res_0x7f091b8c, this.k);
        this.X = "GoodsSkuChangeUserSizeNotification_" + TimeStamp.getRealLocalTime();
        simpleHolder.setOnClickListener(R.id.pdd_res_0x7f090f6c, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.a.q

            /* renamed from: a  reason: collision with root package name */
            private final i f21062a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f21062a.A(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21062a = this;
            }
        });
        MessageCenter.getInstance().register(this, this.X);
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(this.L);
        with.appendSafely("size_recommend", this.j + "：" + this.k).appendSafely("goods_id", this.N.aq()).pageElSn(6280945).impr().track();
    }

    private boolean as(SkuItem skuItem) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuItem}, this, f21053a, false, 12377);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (!com.xunmeng.pinduoduo.sku_checkout.i.a.T() || skuItem == null || TextUtils.isEmpty(skuItem.matchSkuText)) ? false : true;
    }

    private void at(SimpleHolder simpleHolder, SkuItem skuItem) {
        if (com.android.efix.d.c(new Object[]{simpleHolder, skuItem}, this, f21053a, false, 12380).f1422a) {
            return;
        }
        simpleHolder.setVisibility(R.id.pdd_res_0x7f0904c8, 0);
        simpleHolder.setText(R.id.pdd_res_0x7f091b8c, skuItem.matchSkuText);
        simpleHolder.setVisibility(R.id.pdd_res_0x7f091b8b, 8);
        simpleHolder.setVisibility(R.id.pdd_res_0x7f090c13, 8);
        simpleHolder.setVisibility(R.id.pdd_res_0x7f090c12, 8);
        simpleHolder.setOnClickListener(R.id.pdd_res_0x7f090f6c, null);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f21053a, false, 12385);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                if (getItemViewType(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next())) == 3 && (aVar = this.V) != null) {
                    arrayList.add(new a(aVar.f21405a));
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21053a, false, 12345);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.o) {
            return 0;
        }
        return this.K.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f21053a, false, 12350);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.K.getItemViewType(i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar;
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f21053a, false, 12341).f1422a) {
            return;
        }
        int itemViewType = viewHolder.getItemViewType();
        List<SkuItem> list = null;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar = null;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar2 = null;
        list = null;
        if (itemViewType != 1) {
            if (itemViewType != 2) {
                if (itemViewType != 3) {
                    if (itemViewType != 4) {
                        if (itemViewType != 5) {
                            if (viewHolder instanceof SimpleHolder) {
                                ak((SimpleHolder) viewHolder, i);
                            }
                        } else if (viewHolder instanceof com.xunmeng.pinduoduo.sku_checkout.j.b) {
                            if (this.ab != null || this.ac != null) {
                                com.xunmeng.pinduoduo.sku_checkout.g.a aVar2 = this.aa;
                                if (aVar2 != null && aVar2.aZ().at("multi_choose_new", 0L) == 1 && this.aa.bJ() == null) {
                                    z2 = true;
                                }
                                ((com.xunmeng.pinduoduo.sku_checkout.j.b) viewHolder).c(this.ab, this.ac, !v(), z2);
                            }
                        }
                    } else if ((viewHolder instanceof com.xunmeng.pinduoduo.sku_checkout.j.a) && (aVar = this.T) != null) {
                        ((com.xunmeng.pinduoduo.sku_checkout.j.a) viewHolder).b(aVar, this.N);
                    }
                } else if ((viewHolder instanceof com.xunmeng.pinduoduo.sku_checkout.j.d) && this.V != null) {
                    com.xunmeng.pinduoduo.sku_checkout.j.d dVar = (com.xunmeng.pinduoduo.sku_checkout.j.d) viewHolder;
                    com.xunmeng.pinduoduo.sku_checkout.g.a aVar3 = this.aa;
                    if (aVar3 != null) {
                        bVar = aVar3.aZ();
                    }
                    int O = com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.O(bVar);
                    com.xunmeng.pinduoduo.sku.oldForNew.a aVar4 = this.V.f21405a;
                    com.xunmeng.pinduoduo.sku_checkout.view.a.c cVar = this.N;
                    if (i != com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1) {
                        z2 = true;
                    }
                    dVar.b(O, aVar4, cVar, z2);
                }
            } else if ((viewHolder instanceof com.xunmeng.pinduoduo.sku_checkout.j.j) && this.U != null) {
                com.xunmeng.pinduoduo.sku_checkout.j.j jVar = (com.xunmeng.pinduoduo.sku_checkout.j.j) viewHolder;
                com.xunmeng.pinduoduo.sku_checkout.g.a aVar5 = this.aa;
                if (aVar5 != null) {
                    bVar2 = aVar5.aZ();
                }
                jVar.b = bVar2;
                jVar.f(this.U);
            }
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.sku_checkout.j.e) {
            int ah = ah(i);
            if (ah >= 0 && ah < com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q)) {
                list = (List) com.xunmeng.pinduoduo.aop_defensor.l.y(this.Q, ah);
                if (com.xunmeng.pinduoduo.sku_checkout.i.a.ae()) {
                    af(list);
                    if (ag((SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0))) {
                        z(list);
                    }
                }
            }
            if (list != null) {
                al(list);
                com.xunmeng.pinduoduo.sku_checkout.j.e eVar = (com.xunmeng.pinduoduo.sku_checkout.j.e) viewHolder;
                if (getItemCount() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (ag((SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)) && au()) {
                    z2 = true;
                }
                eVar.c(list, z, z2);
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f21053a, false, 12338);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        if (this.M == null) {
            this.M = LayoutInflater.from(this.L);
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return new SimpleHolder(this.M.inflate(R.layout.pdd_res_0x7f0c0517, viewGroup, false));
                        }
                        return com.xunmeng.pinduoduo.sku_checkout.j.b.b(viewGroup, this.M, this.O);
                    }
                    return com.xunmeng.pinduoduo.sku_checkout.j.a.a(viewGroup, this.M);
                }
                return com.xunmeng.pinduoduo.sku_checkout.j.d.a(viewGroup, this.M);
            }
            return com.xunmeng.pinduoduo.sku_checkout.j.j.g(viewGroup, this.M, this.O);
        }
        com.xunmeng.pinduoduo.sku_checkout.j.e d = com.xunmeng.pinduoduo.sku_checkout.j.e.d(viewGroup, this.M, this.N, this.p, this.Z);
        this.W = d;
        return d;
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        String str;
        JSONObject jSONObject;
        SkuSection.SkuSizeRec skuSizeRec;
        SkuSection.RecInfo recInfo;
        String string;
        if (com.android.efix.d.c(new Object[]{message0}, this, f21053a, false, 12391).f1422a || !TextUtils.equals(message0.name, this.X)) {
            return;
        }
        String optString = message0.payload.optString("size_specs_tip", com.pushsdk.a.d);
        int optInt = message0.payload.optInt("size_specs_tip_type", 0);
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        this.k = optString;
        com.xunmeng.pinduoduo.sku.n.k.F(this.N.aa(), optString);
        this.j = optInt;
        com.xunmeng.pinduoduo.sku.n.k.H(this.N.aa(), optInt);
        JSONObject optJSONObject = message0.payload.optJSONObject("sku_size_rec");
        String str2 = null;
        if (optJSONObject != null) {
            try {
                jSONObject = optJSONObject.getJSONObject("rec_info");
                skuSizeRec = new SkuSection.SkuSizeRec();
                recInfo = new SkuSection.RecInfo();
                skuSizeRec.setUserIdentity(optJSONObject.optInt("user_identity"));
                skuSizeRec.setRecInfo(recInfo);
                recInfo.setUserH(jSONObject.getString("user_h"));
                recInfo.setUserW(jSONObject.getString("user_w"));
                recInfo.setRecSize(jSONObject.getString("rec_size"));
                string = jSONObject.getString("spec_key");
            } catch (Exception e) {
                e = e;
                str = null;
            }
            try {
                recInfo.setSpecKey(string);
                str2 = jSONObject.getString("spec_value");
                recInfo.setSpecKey(str2);
                this.m = skuSizeRec;
                com.xunmeng.pinduoduo.sku.n.k.D(this.N.aa(), recInfo);
                str2 = string;
                str = str2;
            } catch (Exception e2) {
                e = e2;
                String str3 = str2;
                str2 = string;
                str = str3;
                Logger.e("SkuCheckoutGraphicListAdapter", e);
                notifyDataSetChanged();
                if (str2 == null) {
                    return;
                }
                return;
            }
        } else {
            str = null;
        }
        notifyDataSetChanged();
        if (str2 == null && str != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            this.N.D_(str2, str);
        }
    }

    public void q(com.xunmeng.pinduoduo.sku_checkout.g.a aVar, List<String> list, Map<String, List<SkuItem>> map, List<SkuEntity> list2, com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a aVar2, com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar3, com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar4) {
        if (com.android.efix.d.c(new Object[]{aVar, list, map, list2, aVar2, aVar3, aVar4}, this, f21053a, false, 12293).f1422a) {
            return;
        }
        this.P = list;
        this.aa = aVar;
        r(map, list2, aVar2, aVar3, aVar4);
    }

    public void r(Map<String, List<SkuItem>> map, List<SkuEntity> list, com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar2, com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar3) {
        if (com.android.efix.d.c(new Object[]{map, list, aVar, aVar2, aVar3}, this, f21053a, false, 12327).f1422a) {
            return;
        }
        this.U = aVar;
        this.V = aVar2;
        this.T = aVar3;
        this.Q.clear();
        this.R = list;
        this.S.clear();
        List<String> list2 = this.P;
        if (list2 != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
            while (V.hasNext()) {
                String str = (String) V.next();
                if (str != null) {
                    List<SkuItem> list3 = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
                    if (com.xunmeng.pinduoduo.sku_checkout.i.a.ae()) {
                        ae(list3);
                    }
                    this.Q.add(list3);
                }
            }
        }
        com.xunmeng.pinduoduo.sku_checkout.g.a aVar4 = this.aa;
        if (aVar4 != null) {
            this.ac = (com.xunmeng.pinduoduo.checkout_core.data.g) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar4).h(v.f21066a).h(w.f21067a).h(x.f21068a).h(y.f21069a).j(null);
            this.ab = this.aa.ab();
        }
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, f21053a, false, 12388).f1422a && list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ((com.xunmeng.pinduoduo.sku.g.a) ((Trackable) V.next())).a(this.L);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f21053a, false, 12397).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    public boolean v() {
        List<c.a> list;
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b ax;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21053a, false, 12346);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.checkout_core.data.c s = s();
        if (t() != null) {
            return true;
        }
        if (s != null) {
            list = s.i();
        } else {
            list = null;
        }
        if (s == null || !s.h) {
            return (list == null || list.isEmpty()) ? false : true;
        }
        List<String> j = s.j();
        com.xunmeng.pinduoduo.sku_checkout.g.a aVar = this.aa;
        if (aVar == null || (ax = aVar.aZ().ax()) == null || ax.f13214a == null) {
            return false;
        }
        String channel = ax.f13214a.getChannel();
        return j == null || com.xunmeng.pinduoduo.aop_defensor.l.u(j) == 0 || (!TextUtils.isEmpty(channel) && j.contains(channel));
    }

    public void w(SkuItem skuItem) {
        com.xunmeng.pinduoduo.sku_checkout.j.e eVar;
        if (!com.android.efix.d.c(new Object[]{skuItem}, this, f21053a, false, 12382).f1422a && skuItem != null && (eVar = this.W) != null) {
            eVar.e(skuItem);
        }
    }

    public void y(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21053a, false, 12393).f1422a) {
            return;
        }
        this.o = z;
        notifyDataSetChanged();
    }

    public void z(List<SkuItem> list) {
        boolean z;
        if (com.android.efix.d.c(new Object[]{list}, this, f21053a, false, 12395).f1422a || list == null || list.isEmpty() || !this.g) {
            return;
        }
        this.g = false;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            SkuItem skuItem = (SkuItem) V.next();
            if (skuItem.status == 1) {
                if (this.e) {
                    skuItem.afterDiscountPrice = this.f;
                    this.c = this.b;
                } else {
                    if (this.b) {
                        if (skuItem.skuPrice == this.f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.b = z;
                    }
                    this.c = this.b;
                    skuItem.afterDiscountPrice = 0L;
                }
            } else {
                skuItem.afterDiscountPrice = 0L;
            }
        }
    }

    private boolean ag(SkuItem skuItem) {
        if (skuItem != null && skuItem.isAfterDisCountPriceShow) {
            return true;
        }
        return false;
    }

    private boolean au() {
        if (this.d && this.c && this.h == 1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A(View view) {
        com.xunmeng.pinduoduo.sku.n.k.J(this.L, this.m, this.N.aq(), this.N.ar(), this.N.as(), this.X, this.l, this.k, this.j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(List list, View view) {
        com.xunmeng.pinduoduo.sku_checkout.i.e.e(this.L, list, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int G() {
        if (this.n) {
            return com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q) - 1;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.Q);
    }

    public com.xunmeng.pinduoduo.checkout_core.data.c s() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a aVar = this.U;
        if (aVar != null) {
            return aVar.c;
        }
        return null;
    }

    public SkuSection.HaiTaoAntiepidemic t() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a aVar = this.U;
        if (aVar != null) {
            return aVar.d;
        }
        return null;
    }

    public boolean u() {
        if (this.V != null) {
            return true;
        }
        return false;
    }

    public void x(boolean z, int i) {
        this.n = z;
        this.Z = i;
    }

    public i(Activity activity, com.xunmeng.pinduoduo.sku_checkout.view.a.c cVar, a.InterfaceC0876a interfaceC0876a) {
        this.L = activity;
        this.N = cVar;
        this.O = interfaceC0876a;
        this.K.add(1, new ICondition(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.a.j

            /* renamed from: a  reason: collision with root package name */
            private final i f21055a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f21055a.H();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21055a = this;
            }
        });
        this.K.add(4, new ICondition(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.a.k

            /* renamed from: a  reason: collision with root package name */
            private final i f21056a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f21056a.I();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21056a = this;
            }
        });
        this.K.add(3, new ICondition(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.a.r

            /* renamed from: a  reason: collision with root package name */
            private final i f21063a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f21063a.u();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21063a = this;
            }
        });
        this.K.add(0, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.a.s
            private final i b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.G();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.K.add(5, new ICondition(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.a.t

            /* renamed from: a  reason: collision with root package name */
            private final i f21064a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f21064a.J();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21064a = this;
            }
        });
        this.K.add(2, new ICondition(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.a.u

            /* renamed from: a  reason: collision with root package name */
            private final i f21065a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f21065a.v();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21065a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ SkuItem C(List list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            SkuItem skuItem = (SkuItem) V.next();
            if (skuItem != null && skuItem.status == 1) {
                return skuItem;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean D(List list) {
        return !list.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean F(List list) {
        return !list.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean H() {
        return this.n;
    }
}
