package com.xunmeng.pinduoduo.goods.dynamic.section;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallEntity;
import com.xunmeng.pinduoduo.goods.holder.av;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class r extends av implements com.xunmeng.pinduoduo.goods.holder.c {
    private int A;
    private int B;
    private int C;
    private com.xunmeng.pinduoduo.goods.dynamic.section.mall.c D;
    private View.OnClickListener E;

    /* renamed from: a  reason: collision with root package name */
    public int f15769a;
    public String b;
    public String c;
    public int d;
    private ImageView j;
    private TextView p;
    private TextView q;
    private TextView r;
    private TextView s;
    private View t;
    private TextView u;
    private final LinearLayout v;
    private String w;
    private ProductDetailFragment x;
    private int y;
    private int z;

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0104  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00c8 -> B:32:0x00c9). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0101 -> B:29:0x00bc). Please submit an issue!!! */
    @Override // com.xunmeng.pinduoduo.goods.holder.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBind(com.xunmeng.pinduoduo.goods.model.m r10, com.xunmeng.pinduoduo.goods.ProductDetailFragment r11) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.dynamic.section.r.onBind(com.xunmeng.pinduoduo.goods.model.m, com.xunmeng.pinduoduo.goods.ProductDetailFragment):void");
    }

    protected void e(GoodsMallEntity goodsMallEntity) {
        LinearLayout linearLayout;
        if (com.xunmeng.pinduoduo.util.x.c(this.x) && (linearLayout = this.v) != null) {
            int i = 1;
            for (int childCount = linearLayout.getChildCount() - 1; childCount > 0; childCount--) {
                this.v.removeViewAt(childCount);
            }
            int displayWidth = ScreenUtil.getDisplayWidth(this.x.getContext()) - ScreenUtil.dip2px(148.0f);
            List<GoodsMallEntity.MallLogo> mallLogoList = goodsMallEntity.getMallLogoList();
            if (mallLogoList != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(mallLogoList);
                while (V.hasNext()) {
                    GoodsMallEntity.MallLogo mallLogo = (GoodsMallEntity.MallLogo) V.next();
                    if (mallLogo != null && mallLogo.getWidth() > 0 && mallLogo.getHeight() > 0) {
                        ImageView imageView = new ImageView(this.itemView.getContext());
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                        layoutParams.width = ScreenUtil.dip2px(mallLogo.getWidth() / 3);
                        layoutParams.height = ScreenUtil.dip2px(mallLogo.getHeight() / 3);
                        layoutParams.gravity = 17;
                        layoutParams.leftMargin = ScreenUtil.dip2px(6.0f);
                        this.v.addView(imageView, layoutParams);
                        displayWidth -= layoutParams.width + layoutParams.leftMargin;
                        GlideUtils.with(this.itemView.getContext()).load(mallLogo.getLogoUrl()).into(imageView);
                    }
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, goodsMallEntity.getMallName());
            float f = displayWidth;
            if (com.xunmeng.pinduoduo.aop_defensor.h.b(this.p.getPaint(), goodsMallEntity.getMallName()) <= f) {
                i = 0;
            }
            this.f15769a = i;
            if (TextUtils.equals("true", com.xunmeng.pinduoduo.goods.util.j.aI())) {
                this.p.setMaxWidth(displayWidth);
            } else {
                com.xunmeng.pinduoduo.goods.util.q.k(this.p, f);
            }
        }
    }

    public r(ProductDetailFragment productDetailFragment, View view) {
        super(view);
        this.f15769a = 0;
        this.y = ScreenUtil.dip2px(8.0f);
        this.z = ScreenUtil.dip2px(151.0f);
        this.A = 13;
        this.B = 11;
        this.E = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.goods.dynamic.section.r.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Map<String, String> p;
                boolean z;
                Object obj;
                String str = "0";
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073B7", "0");
                if (!com.xunmeng.pinduoduo.util.aa.a() && (view2.getTag() instanceof String)) {
                    String str2 = (String) view2.getTag();
                    if (view2.getId() == R.id.pdd_res_0x7f091b5b) {
                        p = com.xunmeng.pinduoduo.goods.utils.track.b.b(r.this.itemView.getContext()).b(96515).f("mall_show_type", r.this.d).n().p();
                    } else {
                        p = com.xunmeng.pinduoduo.goods.utils.track.b.b(r.this.itemView.getContext()).b(96514).f("mall_show_type", r.this.d).f("mallname_overlength", r.this.f15769a).n().p();
                    }
                    Map<String, String> map = p;
                    JSONObject jSONObject = new JSONObject();
                    if (com.xunmeng.pinduoduo.goods.util.j.aq()) {
                        boolean z2 = false;
                        if (r.this.l != null) {
                            z2 = r.this.l.i();
                            z = r.this.l.j();
                        } else {
                            z = false;
                        }
                        try {
                            if (view2.getId() == R.id.pdd_res_0x7f091b5b) {
                                jSONObject.putOpt("refer_page_el_sn", 96515);
                            } else {
                                jSONObject.putOpt("refer_page_el_sn", 96514);
                            }
                            if (!z2) {
                                obj = "0";
                            } else {
                                obj = "1";
                            }
                            jSONObject.putOpt("has_played_cycle_photo", obj);
                            if (z) {
                                str = "1";
                            }
                            jSONObject.putOpt("has_played_video", str);
                        } catch (JSONException e) {
                            Logger.i("MallInfoBrandSectionHolderV2", e);
                        }
                    }
                    com.xunmeng.pinduoduo.goods.util.v.a(view2.getContext(), r.this.b, r.this.c, map, str2, jSONObject);
                }
            }
        };
        this.j = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b31);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f09197f);
        this.p = textView;
        textView.getPaint().setFakeBoldText(true);
        this.q = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c4);
        this.r = (TextView) view.findViewById(R.id.pdd_res_0x7f091983);
        this.t = view.findViewById(R.id.pdd_res_0x7f091977);
        this.u = (TextView) view.findViewById(R.id.pdd_res_0x7f091989);
        this.s = (TextView) view.findViewById(R.id.pdd_res_0x7f091b5b);
        this.v = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f8f);
        this.D = new com.xunmeng.pinduoduo.goods.dynamic.section.mall.c(view);
        this.x = productDetailFragment;
        this.C = ScreenUtil.getDisplayWidth(productDetailFragment.getActivity()) - this.z;
    }

    private String F(TextView textView, View view, GoodsMallEntity goodsMallEntity) {
        if (!TextUtils.isEmpty(goodsMallEntity.getBrandGoodsSourceDesc())) {
            textView.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, goodsMallEntity.getBrandGoodsSourceDesc());
            return goodsMallEntity.getBrandGoodsSourceDesc();
        }
        textView.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        return com.pushsdk.a.d;
    }

    private String G(TextView textView, GoodsMallEntity goodsMallEntity) {
        if (!TextUtils.isEmpty(goodsMallEntity.getSalesTip())) {
            textView.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, goodsMallEntity.getSalesTip());
            return goodsMallEntity.getSalesTip();
        }
        textView.setVisibility(8);
        return com.pushsdk.a.d;
    }

    private String H(TextView textView, GoodsMallEntity goodsMallEntity) {
        String goodsNumDesc = goodsMallEntity.getGoodsNumDesc();
        int i = 8;
        if (com.xunmeng.pinduoduo.goods.util.j.cb()) {
            textView.setVisibility(8);
            this.r.setPadding(com.xunmeng.pinduoduo.goods.utils.a.k, 0, com.xunmeng.pinduoduo.goods.utils.a.g, 0);
            return com.pushsdk.a.d;
        } else if (goodsNumDesc != null) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.m(goodsNumDesc) > 0) {
                i = 0;
            }
            textView.setVisibility(i);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, goodsNumDesc);
            return goodsNumDesc;
        } else if (goodsMallEntity.getGoodsNum() > 0) {
            textView.setVisibility(0);
            String format = ImString.format(R.string.goods_detail_mall_goods_num, String.valueOf(goodsMallEntity.getGoodsNum()));
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, format);
            return format;
        } else {
            textView.setVisibility(8);
            return com.pushsdk.a.d;
        }
    }

    public static r f(LayoutInflater layoutInflater, ViewGroup viewGroup, ProductDetailFragment productDetailFragment) {
        r rVar = new r(productDetailFragment, layoutInflater.inflate(R.layout.pdd_res_0x7f0c077d, viewGroup, false));
        com.xunmeng.pinduoduo.goods.model.m z = productDetailFragment.z();
        if (z != null) {
            rVar.b = z.u();
        }
        return rVar;
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void setItemFlex(ItemFlex itemFlex) {
        com.xunmeng.pinduoduo.goods.holder.d.c(this, itemFlex);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment, int i) {
        com.xunmeng.pinduoduo.goods.holder.d.a(this, mVar, productDetailFragment, i);
    }
}
