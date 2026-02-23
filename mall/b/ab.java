package com.xunmeng.pinduoduo.mall.b;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.MallDecorationResponse;
import com.xunmeng.pinduoduo.mall.entity.aa;
import com.xunmeng.pinduoduo.mall.entity.ai;
import com.xunmeng.pinduoduo.mall.entity.aw;
import com.xunmeng.pinduoduo.mall.model.CouponInfoViewModel;
import com.xunmeng.pinduoduo.social.common.SocialConsts;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ab extends RecyclerView.Adapter implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17363a;
    private aw.a A;
    private aw.b B;
    private aw.e C;
    public Context b;
    public com.xunmeng.pinduoduo.mall.entity.aa c;
    public com.xunmeng.pinduoduo.mall.holder.new_star_head.c d;
    private LayoutInflater o;
    private com.xunmeng.pinduoduo.mall.k.b p;
    private CouponInfoViewModel q;
    private com.xunmeng.pinduoduo.mall.k.a r;
    private com.xunmeng.pinduoduo.mall.holder.new_star_head.d t;
    private com.xunmeng.pinduoduo.mall.holder.o u;
    private boolean w;
    private MallCombinationInfo z;
    private ItemFlex n = new ItemFlex();
    private boolean s = false;
    private boolean v = false;
    private boolean x = false;
    private boolean y = false;
    public final View.OnClickListener e = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.mall.b.ab.1

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f17364a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            aa.a b;
            ai.a b2;
            if (!com.android.efix.d.c(new Object[]{view}, this, f17364a, false, 9007).f1422a && ab.this.c != null && (b = ab.this.c.b()) != null && (b2 = b.b()) != null && !TextUtils.isEmpty(b2.b)) {
                RouterService.getInstance().go(ab.this.b, b2.b, null);
            }
        }
    };

    private void D() {
        int i;
        int i2;
        boolean z;
        if (com.android.efix.d.c(new Object[0], this, f17363a, false, 9014).f1422a) {
            return;
        }
        ItemFlex itemFlex = new ItemFlex();
        this.n = itemFlex;
        if (this.w) {
            itemFlex.add(1);
            ItemFlex itemFlex2 = this.n;
            if (F()) {
                i = 5;
            } else {
                i = 0;
            }
            itemFlex2.add(i);
            MallCombinationInfo mallCombinationInfo = this.z;
            if (mallCombinationInfo == null || mallCombinationInfo.bizExt == null || !this.z.bizExt.b()) {
                ItemFlex itemFlex3 = this.n;
                if (E()) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
                itemFlex3.add(i2);
            }
            MallCombinationInfo mallCombinationInfo2 = this.z;
            if (mallCombinationInfo2 != null && mallCombinationInfo2.getMallBasicInfo() != null && this.z.getMallBasicInfo().f17543a != null && com.xunmeng.pinduoduo.mall.c.ag.g()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                JsonElement jsonElement = this.z.getMallBasicInfo().f17543a.c;
                if (jsonElement instanceof com.google.gson.g) {
                    Iterator<JsonElement> it = jsonElement.getAsJsonArray().iterator();
                    while (it.hasNext()) {
                        JsonElement next = it.next();
                        if ((next instanceof JsonObject) && ((JsonObject) next).has("type")) {
                            int r = com.xunmeng.pinduoduo.basekit.util.l.r(next, "type");
                            if (r == 0) {
                                aw.a aVar = (aw.a) JSONFormatUtils.fromJson(next, aw.a.class);
                                this.A = aVar;
                                if (aVar != null) {
                                    this.n.add(29);
                                }
                            } else if (r == 1) {
                                aw.b bVar = (aw.b) JSONFormatUtils.fromJson(next, aw.b.class);
                                this.B = bVar;
                                if (bVar != null) {
                                    this.n.add(31);
                                }
                            } else if (r == 2) {
                                aw.e eVar = (aw.e) JSONFormatUtils.fromJson(next, aw.e.class);
                                this.C = eVar;
                                if (eVar != null) {
                                    this.n.add(30);
                                }
                            } else {
                                Logger.logE("NewStarHeadAdapter", "[generateNonEmptyMallList] invalid type " + r, "0");
                            }
                        }
                    }
                }
            }
            if (!this.x) {
                this.n.add(G() ? 3 : 0);
            }
        } else if (!MallCombinationInfo.isNewHeadStyle(this.z)) {
            this.n.add(H() ? 4 : 0);
        }
    }

    private boolean E() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17363a, false, 9042);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        CouponInfoViewModel couponInfoViewModel = this.q;
        return couponInfoViewModel != null && couponInfoViewModel.b();
    }

    private boolean F() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17363a, false, 9045);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        CouponInfoViewModel couponInfoViewModel = this.q;
        return couponInfoViewModel != null && couponInfoViewModel.c();
    }

    private boolean G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17363a, false, 9046);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.mall.entity.aa aaVar = this.c;
        return aaVar != null && com.xunmeng.pinduoduo.aop_defensor.l.u(aaVar.c()) >= 3;
    }

    private boolean H() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17363a, false, 9049);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.mall.entity.aa aaVar = this.c;
        return aaVar != null && com.xunmeng.pinduoduo.aop_defensor.l.u(aaVar.d()) > 0;
    }

    public boolean f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17363a, false, 9013);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return MallCombinationInfo.isNewHeadStyle(this.z);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f17363a, false, 9054);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int itemViewType = getItemViewType(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next()));
                if (itemViewType != 1) {
                    if (itemViewType != 2) {
                        if (itemViewType != 3) {
                            if (itemViewType == 5) {
                                arrayList.add(new com.xunmeng.pinduoduo.mall.r.f(5555655));
                            }
                        } else {
                            arrayList.add(new com.xunmeng.pinduoduo.mall.r.f(5275707));
                        }
                    } else {
                        arrayList.add(new com.xunmeng.pinduoduo.mall.r.f(5286497));
                    }
                } else {
                    arrayList.add(new com.xunmeng.pinduoduo.mall.r.f(5275708));
                }
            }
            return arrayList;
        }
        return null;
    }

    public void g(com.xunmeng.pinduoduo.mall.k.b bVar, com.xunmeng.pinduoduo.mall.k.a aVar, MallCombinationInfo mallCombinationInfo) {
        if (com.android.efix.d.c(new Object[]{bVar, aVar, mallCombinationInfo}, this, f17363a, false, 9016).f1422a) {
            return;
        }
        this.p = bVar;
        this.z = mallCombinationInfo;
        if (bVar.i() != null) {
            this.c = this.p.i();
            this.q = bVar.g();
            this.r = aVar;
            D();
            notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17363a, false, 9038);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.n.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17363a, false, 9036);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.n.getItemViewType(i);
    }

    public void h(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17363a, false, 9020).f1422a) {
            return;
        }
        this.x = false;
        this.y = z;
        D();
        notifyDataSetChanged();
    }

    public void i() {
        if (com.android.efix.d.c(new Object[0], this, f17363a, false, 9021).f1422a) {
            return;
        }
        this.x = true;
        D();
        notifyDataSetChanged();
    }

    public void j(String str, MallDecorationResponse.FavoriteInfo favoriteInfo) {
        com.xunmeng.pinduoduo.mall.holder.new_star_head.d dVar;
        if (!com.android.efix.d.c(new Object[]{str, favoriteInfo}, this, f17363a, false, 9024).f1422a && (dVar = this.t) != null) {
            dVar.f(str, favoriteInfo);
        }
    }

    public void k(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17363a, false, 9052).f1422a) {
            return;
        }
        boolean z2 = this.s;
        this.s = z;
        if (z2 != z) {
            for (int i = 0; i < getItemCount(); i++) {
                if (getItemViewType(i) == 4) {
                    notifyItemChanged(i);
                }
            }
        }
    }

    public void l(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17363a, false, 9057).f1422a) {
            return;
        }
        this.v = z;
        com.xunmeng.pinduoduo.mall.holder.new_star_head.d dVar = this.t;
        if (dVar != null) {
            dVar.g(z);
        }
    }

    public void m() {
        com.xunmeng.pinduoduo.mall.holder.o oVar;
        if (!com.android.efix.d.c(new Object[0], this, f17363a, false, 9058).f1422a && (oVar = this.u) != null) {
            oVar.b(this.q);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        aw.e eVar;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f17363a, false, 9029).f1422a) {
            return;
        }
        int itemViewType = getItemViewType(i);
        if (itemViewType != 1) {
            if (itemViewType != 2) {
                if (itemViewType != 3) {
                    if (itemViewType != 4) {
                        if (itemViewType != 5) {
                            switch (itemViewType) {
                                case 29:
                                    if (viewHolder instanceof com.xunmeng.pinduoduo.mall.b.b.c) {
                                        ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
                                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = ScreenUtil.dip2px(10.0f);
                                        }
                                        aw.a aVar = this.A;
                                        if (aVar != null) {
                                            ((com.xunmeng.pinduoduo.mall.b.b.c) viewHolder).e(aVar, true);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                case SocialConsts.IUgcType.MOOD /* 30 */:
                                    if ((viewHolder instanceof com.xunmeng.pinduoduo.mall.b.b.d) && (eVar = this.C) != null) {
                                        ((com.xunmeng.pinduoduo.mall.b.b.d) viewHolder).e(eVar);
                                        return;
                                    }
                                    return;
                                case 31:
                                    if (viewHolder instanceof com.xunmeng.pinduoduo.mall.b.b.a) {
                                        ViewGroup.LayoutParams layoutParams2 = viewHolder.itemView.getLayoutParams();
                                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                                            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = ScreenUtil.dip2px(4.0f);
                                        }
                                        aw.b bVar = this.B;
                                        if (bVar != null) {
                                            ((com.xunmeng.pinduoduo.mall.b.b.a) viewHolder).c(bVar, true);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    return;
                            }
                        }
                    } else {
                        com.xunmeng.pinduoduo.mall.entity.aa aaVar = this.c;
                        if (aaVar != null) {
                            ((com.xunmeng.pinduoduo.mall.holder.new_star_head.a) viewHolder).b(aaVar.d(), this.s);
                            return;
                        }
                        return;
                    }
                } else if (viewHolder instanceof com.xunmeng.pinduoduo.mall.holder.new_star_head.c) {
                    com.xunmeng.pinduoduo.mall.entity.aa aaVar2 = this.c;
                    if (aaVar2 != null) {
                        ((com.xunmeng.pinduoduo.mall.holder.new_star_head.c) viewHolder).c(aaVar2.c());
                    }
                    if (viewHolder != null) {
                        if (this.y) {
                            viewHolder.itemView.setAlpha(0.01f);
                            return;
                        } else {
                            viewHolder.itemView.setAlpha(1.0f);
                            return;
                        }
                    }
                    return;
                } else {
                    return;
                }
            }
            ((com.xunmeng.pinduoduo.mall.holder.o) viewHolder).c(true, this.q);
            return;
        }
        ((com.xunmeng.pinduoduo.mall.holder.new_star_head.d) viewHolder).c(this.z, this.p);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f17363a, false, 9026);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            switch (i) {
                                case 29:
                                    return com.xunmeng.pinduoduo.mall.b.b.c.c(viewGroup, this.e);
                                case SocialConsts.IUgcType.MOOD /* 30 */:
                                    return com.xunmeng.pinduoduo.mall.b.b.d.c(viewGroup, this.e);
                                case 31:
                                    return com.xunmeng.pinduoduo.mall.b.b.a.b(viewGroup);
                                default:
                                    return EmptyHolder.create(viewGroup, R.layout.pdd_res_0x7f0c00ad);
                            }
                        }
                        return new com.xunmeng.pinduoduo.mall.holder.o(F(), true, this.o.inflate(R.layout.pdd_res_0x7f0c0307, viewGroup, false), this.r.a(), true, true);
                    }
                    return com.xunmeng.pinduoduo.mall.holder.new_star_head.a.a(this.o, viewGroup);
                }
                com.xunmeng.pinduoduo.mall.holder.new_star_head.c b = com.xunmeng.pinduoduo.mall.holder.new_star_head.c.b(this.o, viewGroup);
                this.d = b;
                return b;
            }
            com.xunmeng.pinduoduo.mall.holder.o oVar = new com.xunmeng.pinduoduo.mall.holder.o(F(), false, this.o.inflate(R.layout.pdd_res_0x7f0c0307, viewGroup, false), this.r.a(), true, true);
            this.u = oVar;
            return oVar;
        }
        com.xunmeng.pinduoduo.mall.holder.new_star_head.d b2 = com.xunmeng.pinduoduo.mall.holder.new_star_head.d.b(this.o, viewGroup, this.r.a(), this);
        this.t = b2;
        l(this.v);
        return b2;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f17363a, false, 9056).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof com.xunmeng.pinduoduo.mall.r.f) {
                ((com.xunmeng.pinduoduo.mall.r.f) trackable).a(this.b);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f17363a, false, 9059).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    public ab(Context context, boolean z) {
        this.w = true;
        this.b = context;
        this.o = LayoutInflater.from(context);
        this.w = z;
    }
}
