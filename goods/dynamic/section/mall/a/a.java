package com.xunmeng.pinduoduo.goods.dynamic.section.mall.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.holder.e;
import com.xunmeng.pinduoduo.goods.m.a.c;
import com.xunmeng.pinduoduo.goods.model.ae;
import com.xunmeng.pinduoduo.goods.util.ac;
import com.xunmeng.pinduoduo.goods.util.ad;
import com.xunmeng.pinduoduo.goods.util.ar;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.util.j;
import com.xunmeng.pinduoduo.goods.util.v;
import com.xunmeng.pinduoduo.goods.utils.track.b;
import com.xunmeng.pinduoduo.goods.z.u;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.pinduoduo.util.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements ITrack {
    private final Context e;
    private final LayoutInflater f;
    private String h;
    private String i;
    private String j;
    private String k;
    private boolean l;
    private boolean m;
    private int n;
    private Boolean p;
    private final List<Goods> g = new ArrayList(6);

    /* renamed from: a  reason: collision with root package name */
    public int f15755a = -1;
    public String b = com.pushsdk.a.d;
    private int o = 6;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.goods.dynamic.section.mall.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    private class View$OnClickListenerC0658a extends RecyclerView.ViewHolder implements View.OnClickListener {
        private Context c;
        private ImageView d;
        private ImageView e;
        private TextView f;
        private TextView g;
        private TextView h;
        private TextView i;
        private ImageView j;
        private ImageView k;
        private int l;
        private int m;
        private String n;
        private Goods o;

        public View$OnClickListenerC0658a(View view) {
            super(view);
            this.c = view.getContext();
            this.d = (ImageView) view.findViewById(R.id.iv_goods_img);
            this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f090abf);
            this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c2);
            this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
            this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f091b0c);
            this.j = (ImageView) view.findViewById(R.id.pdd_res_0x7f0908fd);
            this.k = (ImageView) view.findViewById(R.id.pdd_res_0x7f0908ff);
            this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c3);
        }

        private void p(Goods goods, boolean z, boolean z2) {
            IconTag iconTag;
            String str;
            int i = this.l;
            IconTag iconTag2 = goods.icon;
            List<IconTag> list = goods.iconList;
            if (j.bx() && list != null && l.u(list) > 1) {
                iconTag2 = (IconTag) l.y(list, 0);
                iconTag = (IconTag) l.y(list, 1);
            } else {
                iconTag = null;
            }
            if (z && (v.c(iconTag2) || v.c(iconTag))) {
                if (v.c(iconTag2)) {
                    l.U(this.j, 0);
                    ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
                    layoutParams.height = ScreenUtil.dip2px(14.0f);
                    layoutParams.width = (int) (((ScreenUtil.dip2px(14.0f) * (iconTag2.getWidth() / 3)) * 1.0f) / (iconTag2.getHeight() / 3));
                    i -= layoutParams.width;
                    this.j.setLayoutParams(layoutParams);
                    GlideUtils.with(this.c).load(iconTag2.getUrl()).decodeDesiredSize(layoutParams.width, layoutParams.height).diskCacheStrategy(DiskCacheStrategy.SOURCE).into(this.j);
                } else {
                    l.U(this.j, 8);
                }
                if (v.c(iconTag)) {
                    l.U(this.k, 0);
                    ViewGroup.LayoutParams layoutParams2 = this.k.getLayoutParams();
                    layoutParams2.height = ScreenUtil.dip2px(14.0f);
                    layoutParams2.width = (int) (((ScreenUtil.dip2px(14.0f) * (iconTag.getWidth() / 3)) * 1.0f) / (iconTag.getHeight() / 3));
                    i -= layoutParams2.width;
                    this.k.setLayoutParams(layoutParams2);
                    GlideUtils.with(this.c).load(iconTag.getUrl()).decodeDesiredSize(layoutParams2.width, layoutParams2.height).diskCacheStrategy(DiskCacheStrategy.SOURCE).into(this.k);
                } else {
                    l.U(this.k, 8);
                }
            } else {
                l.U(this.j, 8);
                l.U(this.k, 8);
            }
            if (z && !z2) {
                this.f.setVisibility(0);
                if (goods.goods_name != null) {
                    str = goods.goods_name;
                } else {
                    str = com.pushsdk.a.d;
                }
                int d = v.d(str, this.g, i - com.xunmeng.pinduoduo.goods.utils.a.f);
                if (d != l.m(str)) {
                    l.O(this.g, i.b(str, 0, d));
                    l.O(this.f, i.a(str, d));
                    return;
                }
                l.O(this.g, str);
                l.O(this.f, null);
                return;
            }
            l.O(this.g, goods.goods_name);
            this.f.setVisibility(8);
        }

        public void b(Goods goods, int i, String str, boolean z, int i2, boolean z2) {
            String str2;
            int i3;
            if (goods == null) {
                return;
            }
            this.o = goods;
            this.m = i;
            this.n = str;
            this.l = this.itemView.getLayoutParams().width;
            JsonElement jsonElement = goods.ext;
            Goods.TagEntity tagEntity = null;
            if (jsonElement != null) {
                str2 = com.xunmeng.pinduoduo.basekit.util.l.i(jsonElement, "left_top_icon");
            } else {
                str2 = null;
            }
            if (!TextUtils.isEmpty(str2)) {
                l.U(this.e, 0);
                GlideUtils.with(this.c).load(str2).fitCenter().into(this.e);
            } else {
                l.U(this.e, 8);
            }
            com.xunmeng.pinduoduo.goods.dynamic.section.mall.d.a.a(this.d, goods, this.l);
            if (i > 2) {
                if (i2 == 1) {
                    ay.q(this.itemView, 0);
                } else {
                    ay.q(this.itemView, com.xunmeng.pinduoduo.goods.utils.a.k);
                }
            } else {
                ay.q(this.itemView, com.xunmeng.pinduoduo.goods.utils.a.k);
            }
            p(goods, z, z2);
            com.xunmeng.pinduoduo.goods.utils.b.q(this.h, ar.d(goods, 11.0f, 12.0f, true));
            List<Goods.TagEntity> tagList = goods.getTagList();
            if (l.u(tagList) > 0) {
                tagEntity = (Goods.TagEntity) l.y(tagList, 0);
            }
            if (j.bx() && tagEntity != null && !TextUtils.isEmpty(tagEntity.getText())) {
                this.i.setVisibility(0);
                l.O(this.i, tagEntity.getText());
                this.i.setTextColor(r.b(tagEntity.getTextColor(), -16777216));
            } else if (goods.sales_tip == null && goods.sales > 0) {
                this.i.setVisibility(0);
                if (j.K()) {
                    i3 = R.string.goods_detail_mall_recommend_sales;
                } else {
                    i3 = R.string.goods_detail_mall_recommend_group_sales;
                }
                l.O(this.i, ImString.format(i3, SourceReFormat.normalReFormatSales(goods.sales)));
            } else if (goods.sales_tip != null && l.m(goods.sales_tip) > 0) {
                this.i.setVisibility(0);
                l.O(this.i, goods.sales_tip);
            } else {
                this.i.setVisibility(8);
            }
            this.itemView.setOnClickListener(this);
            if (a.this.d()) {
                ay.j(this.itemView, ad.d(goods));
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (aa.a()) {
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Bb", "0");
            Goods goods = this.o;
            if (goods == null) {
                c.a(50000, "GoodsDetail.MallRecommendAdapter#onClick", "position = " + this.m);
                return;
            }
            b.a b = com.xunmeng.pinduoduo.goods.utils.track.b.b(this.c);
            com.xunmeng.android_ui.util.l.b(goods, b.f16223a);
            ac.a(this.c, b.b(96513).f("tab_idx", a.this.f15755a).h("tab_name", a.this.b).h("rec_goods_id", goods.goods_id).f("orientation", 0).k("p_rec", goods.p_rec).j(this.m).m(this.n).n().p(), goods, "402");
        }
    }

    public boolean d() {
        if (this.p == null) {
            this.p = Boolean.valueOf(DeviceUtil.enableAccessibility());
        }
        return p.g(this.p);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                int b = p.b((Integer) V.next());
                arrayList.add(new u(this.f15755a, this.b, (Goods) l.y(this.g, b), b));
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.g);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof View$OnClickListenerC0658a) {
            ((View$OnClickListenerC0658a) viewHolder).b((Goods) l.y(this.g, i), i, this.h, this.l, this.n, this.m);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        final View inflate = this.f.inflate(R.layout.pdd_res_0x7f0c0776, viewGroup, false);
        ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
        layoutParams.width = e.a(ScreenUtil.getDisplayWidth(this.e));
        layoutParams.height = -2;
        inflate.setLayoutParams(layoutParams);
        GoodsViewModel fromContext = GoodsViewModel.fromContext(this.e);
        if (fromContext != null) {
            fromContext.getDisplayWidthData().a(new com.xunmeng.pinduoduo.goods.o.b<Integer>() { // from class: com.xunmeng.pinduoduo.goods.dynamic.section.mall.a.a.1
                @Override // com.xunmeng.pinduoduo.goods.o.b
                /* renamed from: c */
                public void update(Integer num) {
                    if (num != null) {
                        ViewGroup.LayoutParams layoutParams2 = inflate.getLayoutParams();
                        layoutParams2.width = e.a(p.b(num));
                        inflate.setLayoutParams(layoutParams2);
                    }
                }
            });
        }
        return new View$OnClickListenerC0658a(inflate);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && l.u(list) != 0) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof com.xunmeng.pinduoduo.goods.z.l) {
                    ((com.xunmeng.pinduoduo.goods.z.l) trackable).d(this.e);
                }
            }
        }
    }

    public a(Context context) {
        this.e = context;
        this.f = LayoutInflater.from(context);
    }

    public void c(ae aeVar, com.xunmeng.pinduoduo.goods.dynamic.section.mall.b.a aVar, int i) {
        List<Goods> f = aVar.f();
        if (f == null) {
            return;
        }
        String str = aVar.b;
        if (!TextUtils.isEmpty(str)) {
            this.f15755a = aVar.f15762a;
            this.b = str;
        } else {
            this.f15755a = -1;
            this.b = com.pushsdk.a.d;
        }
        this.n = i;
        this.h = aeVar.q;
        this.j = aeVar.f16049a;
        this.i = aeVar.d;
        this.k = aeVar.g;
        this.l = aeVar.E();
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.m = z;
        CollectionUtils.removeNull(f);
        this.g.clear();
        int u = l.u(f);
        int i2 = this.o;
        if (u > i2) {
            this.g.addAll(f.subList(0, i2));
            c.a(60301, "mall_section_error", "Mall goods num over 6.");
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Bc", "0");
        } else {
            this.g.addAll(f);
        }
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
