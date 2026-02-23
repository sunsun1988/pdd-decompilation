package com.xunmeng.pinduoduo.goods.bottom.section;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.BottomNotice;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.RecommendGoodsList;
import com.xunmeng.pinduoduo.goods.util.ao;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class r extends a implements View.OnClickListener, ao {
    public static com.android.efix.a b;
    private TextView D;
    private TextView E;
    private View F;
    private List<Goods> G;
    private boolean H;
    private RecyclerView.OnScrollListener I;
    public com.xunmeng.pinduoduo.goods.q.a.c w;

    private String J(com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, this, b, false, 7174);
        if (c.f1422a) {
            return (String) c.b;
        }
        com.xunmeng.pinduoduo.goods.entity.g api = bVar.getApi();
        if (api != null) {
            return com.xunmeng.pinduoduo.basekit.util.l.i(api.c, "list_id");
        }
        return null;
    }

    private RecyclerView.OnScrollListener K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 7186);
        if (c.f1422a) {
            return (RecyclerView.OnScrollListener) c.b;
        }
        if (this.I == null) {
            this.I = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.goods.bottom.section.r.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f15699a;

                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i)}, this, f15699a, false, 7151).f1422a) {
                        return;
                    }
                    super.onScrollStateChanged(recyclerView, i);
                }

                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    boolean z = false;
                    if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2)}, this, f15699a, false, 7145).f1422a) {
                        return;
                    }
                    super.onScrolled(recyclerView, i, i2);
                    if (r.this.w != null) {
                        com.xunmeng.pinduoduo.goods.q.a.c cVar = r.this.w;
                        if (i2 != 0) {
                            z = true;
                        }
                        cVar.c(z);
                    }
                }
            };
        }
        return this.I;
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public void A() {
        ProductListView ad;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 7162).f1422a && (ad = this.y.ad()) != null) {
            ad.addOnScrollListener(K());
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public void B(float f) {
        com.xunmeng.pinduoduo.goods.q.a.c cVar;
        if (!com.android.efix.d.c(new Object[]{new Float(f)}, this, b, false, 7178).f1422a && (cVar = this.w) != null) {
            cVar.e();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.util.ao
    public void C(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 7181).f1422a) {
            return;
        }
        this.H = z;
        if (z) {
            com.xunmeng.pinduoduo.goods.utils.b.f(this.F, 180.0f);
        } else {
            com.xunmeng.pinduoduo.goods.utils.b.f(this.F, 0.0f);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    public View k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup}, this, b, false, 7166);
        if (c.f1422a) {
            return (View) c.b;
        }
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c07a1, viewGroup, false);
        this.D = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0919e4);
        this.F = inflate.findViewById(R.id.pdd_res_0x7f0908d0);
        this.E = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0918b6);
        com.xunmeng.pinduoduo.goods.utils.b.h(inflate.findViewById(R.id.pdd_res_0x7f090ef6), this);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a
    public void n(com.xunmeng.pinduoduo.goods.model.m mVar, com.xunmeng.pinduoduo.goods.entity.section.a.b bVar) {
        if (com.android.efix.d.c(new Object[]{mVar, bVar}, this, b, false, 7170).f1422a) {
            return;
        }
        GoodsResponse a2 = com.xunmeng.pinduoduo.goods.util.ab.a(mVar);
        if (this.c != null && a2 != null) {
            String goods_id = a2.getGoods_id();
            String defaultProvinceId = a2.getDefaultProvinceId();
            com.xunmeng.pinduoduo.goods.q.a.c cVar = this.w;
            if (cVar == null) {
                cVar = new com.xunmeng.pinduoduo.goods.q.a.c(this.y, mVar, goods_id, defaultProvinceId, this.c, this);
                this.w = cVar;
            }
            com.xunmeng.pinduoduo.goods.entity.o oVar = (com.xunmeng.pinduoduo.goods.entity.o) bVar.getSectionData(com.xunmeng.pinduoduo.goods.entity.o.class);
            if (oVar != null) {
                com.xunmeng.pinduoduo.goods.utils.b.r(this.D, oVar.f15824a);
                com.xunmeng.pinduoduo.goods.utils.b.r(this.E, oVar.b);
                cVar.b = false;
                cVar.d(J(bVar), this.G);
                com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).o().b(53661).p();
                return;
            }
            BottomNotice userNoticeDynamic = a2.getUserNoticeDynamic();
            if (userNoticeDynamic == null) {
                r(8);
                return;
            }
            com.xunmeng.pinduoduo.goods.utils.b.r(this.D, userNoticeDynamic.getNotice());
            com.xunmeng.pinduoduo.goods.utils.b.j(this.E, 0);
            cVar.d(J(bVar), this.G);
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).o().b(53661).p();
            return;
        }
        r(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, b, false, 7183).f1422a && !com.xunmeng.pinduoduo.util.aa.a() && this.e != null) {
            Logger.logI("GoodsDetail.InfoRecBottomSection", "onClick, sectionId=" + this.e.getSectionId() + ", foldState=" + this.H, "0");
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.f15692a).n().b(53661).p();
            com.xunmeng.pinduoduo.goods.q.a.c cVar = this.w;
            if (cVar != null) {
                cVar.f();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.a, com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public void q() {
        RecyclerView.OnScrollListener onScrollListener;
        if (com.android.efix.d.c(new Object[0], this, b, false, 7177).f1422a) {
            return;
        }
        super.q();
        ProductListView ad = this.y.ad();
        if (ad != null && (onScrollListener = this.I) != null) {
            ad.removeOnScrollListener(onScrollListener);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public boolean z(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, b, false, 7159);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        RecommendGoodsList recommendGoodsList = (RecommendGoodsList) JSONFormatUtils.fromJson(str, RecommendGoodsList.class);
        if (recommendGoodsList == null) {
            return false;
        }
        List<Goods> list = recommendGoodsList.list;
        this.G = list;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public r(ProductDetailFragment productDetailFragment) {
        super(productDetailFragment);
    }

    @Override // com.xunmeng.pinduoduo.goods.bottom.section.h, com.xunmeng.pinduoduo.goods.bottom.section.p
    public int x() {
        return com.xunmeng.pinduoduo.goods.utils.a.M;
    }
}
