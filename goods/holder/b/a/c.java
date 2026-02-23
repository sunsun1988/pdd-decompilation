package com.xunmeng.pinduoduo.goods.holder.b.a;

import android.app.Activity;
import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.g;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.PropertyItem;
import com.xunmeng.pinduoduo.goods.util.m;
import com.xunmeng.pinduoduo.goods.util.n;
import com.xunmeng.pinduoduo.goods.util.q;
import com.xunmeng.pinduoduo.util.aa;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends RecyclerView.ViewHolder implements View.OnClickListener {
    private Context c;
    private TextView d;
    private TextView e;
    private ImageView f;
    private View g;
    private JsonElement h;
    private final int i;

    private JsonObject j() {
        if (this.h == null) {
            return null;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("goods_property", this.h);
        jsonObject.add("sku_property", new g());
        return jsonObject;
    }

    public void b(PropertyItem propertyItem, int i, JsonElement jsonElement) {
        String str;
        if (propertyItem == null) {
            l.T(this.itemView, 8);
            return;
        }
        l.T(this.itemView, 0);
        this.h = jsonElement;
        PropertyItem.IconBean icon = propertyItem.getIcon();
        if (i == 0) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.g, 8);
        } else {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.g, 0);
        }
        String str2 = null;
        if (icon != null) {
            str = icon.getIconName();
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            str = propertyItem.getKey();
        }
        com.xunmeng.pinduoduo.goods.utils.b.r(this.d, str);
        if (icon != null && !TextUtils.isEmpty(icon.getIconUrl())) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.f, 0);
            GlideUtils.with(this.c).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(icon.getIconUrl()).into(this.f);
            q.k(this.d, com.xunmeng.pinduoduo.goods.utils.a.ak);
        } else {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.f, 8);
            q.k(this.d, com.xunmeng.pinduoduo.goods.utils.a.aA);
        }
        List<String> values = propertyItem.getValues();
        if (values != null && !values.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            Iterator V = l.V(values);
            while (V.hasNext()) {
                String str3 = (String) V.next();
                if (!TextUtils.isEmpty(str3)) {
                    if (sb.length() == 0) {
                        sb.append(str3);
                    } else {
                        sb.append(com.xunmeng.pinduoduo.goods.d.b.d());
                        sb.append(" ");
                        sb.append(str3);
                    }
                }
            }
            com.xunmeng.pinduoduo.goods.utils.b.r(this.e, sb.toString());
            if (propertyItem.getValueOverflowTruncate() == 1) {
                str2 = com.pushsdk.a.d;
            }
            q.j(this.e, com.xunmeng.pinduoduo.goods.utils.a.aE, str2);
        }
    }

    public c(View view) {
        super(view);
        this.i = 1;
        view.setOnClickListener(this);
        this.c = view.getContext();
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091811);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f0919e9);
        this.f = (ImageView) view.findViewById(R.id.pdd_res_0x7f09268c);
        this.g = view.findViewById(R.id.pdd_res_0x7f0911fa);
    }

    public static RecyclerView.ViewHolder a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new c(layoutInflater.inflate(R.layout.pdd_res_0x7f0c07c4, viewGroup, false));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (aa.a()) {
            return;
        }
        JsonObject j = j();
        Activity c = n.c(this.c);
        if (j != null && c != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073CK", "0");
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.c).b(7584606).n().p();
            com.xunmeng.pinduoduo.goods.j.b.b().b(m.e()).c("goods_detail_promise_lego").f(j).g(500).n(c);
        }
    }
}
