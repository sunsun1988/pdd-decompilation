package com.xunmeng.pinduoduo.goods.holder.b;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.PropertyItem;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class x extends a<List<PropertyItem>> {
    private LinearLayout o;
    private boolean p;
    private LayoutInflater q;
    private boolean s;
    private List<PropertyItem> r = new ArrayList();
    private int t = ScreenUtil.dip2px(59.0f);
    private int u = ScreenUtil.dip2px(76.0f);
    private final int v = 1;

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    public void k(View view) {
        this.q = LayoutInflater.from(view.getContext());
        this.o = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f0911fb);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: m */
    public List<PropertyItem> j(com.xunmeng.pinduoduo.goods.model.m mVar, GoodsDynamicSection goodsDynamicSection) {
        GoodsResponse d = mVar.d();
        if (d == null) {
            return null;
        }
        boolean z = true;
        if (d.getGoodsPropertyType() != 1) {
            z = false;
        }
        this.s = z;
        if (!z) {
            return null;
        }
        return d.getGoodsProperty();
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: n */
    public void l(List<PropertyItem> list) {
        PropertyItem.IconBean icon;
        int i;
        if (list.isEmpty()) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 8);
            return;
        }
        this.r.clear();
        this.r.addAll(list);
        this.o.removeAllViews();
        if (!this.p) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(39208).o().p();
            this.p = true;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.r); i3++) {
            PropertyItem propertyItem = (PropertyItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.r, i3);
            if (propertyItem != null && (icon = propertyItem.getIcon()) != null) {
                i2++;
                View inflate = this.q.inflate(R.layout.pdd_res_0x7f0c07c4, (ViewGroup) this.o, false);
                TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091811);
                if (!TextUtils.isEmpty(icon.getIconName())) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, icon.getIconName());
                } else if (!TextUtils.isEmpty(((PropertyItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.r, i3)).getKey())) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ((PropertyItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.r, i3)).getKey());
                }
                String str = null;
                if (propertyItem.getValueOverflowTruncate() == 1) {
                    str = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.goods.util.q.j(textView, this.u, str);
                View findViewById = inflate.findViewById(R.id.pdd_res_0x7f0911fa);
                if (i2 == 1) {
                    i = 8;
                } else {
                    i = 0;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, i);
                TextView textView2 = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0919e9);
                StringBuilder sb = new StringBuilder();
                List<String> values = propertyItem.getValues();
                CollectionUtils.removeNull(values);
                if (values != null) {
                    for (int i4 = 0; i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(values); i4++) {
                        if (TextUtils.isEmpty(sb.toString())) {
                            if (!TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(values, i4))) {
                                sb.append((String) com.xunmeng.pinduoduo.aop_defensor.l.y(values, i4));
                            }
                        } else if (!TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(values, i4))) {
                            sb.append(com.xunmeng.pinduoduo.goods.d.b.d());
                            sb.append(" ");
                            sb.append((String) com.xunmeng.pinduoduo.aop_defensor.l.y(values, i4));
                        }
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, sb.toString());
                    com.xunmeng.pinduoduo.goods.util.q.k(textView2, this.t);
                }
                ImageView imageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f09268c);
                GlideUtils.with(imageView.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(icon.getIconUrl()).into(imageView);
                this.o.addView(inflate);
            }
        }
    }
}
