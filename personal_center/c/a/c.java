package com.xunmeng.pinduoduo.personal_center.c.a;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.j;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.personal_center.entity.IconConfig;
import com.xunmeng.pinduoduo.personal_center.entity.WalletInfo;
import com.xunmeng.pinduoduo.personal_center.entity.f;
import com.xunmeng.pinduoduo.personal_center.util.PersonalConstant;
import com.xunmeng.pinduoduo.personal_center.util.e;
import com.xunmeng.pinduoduo.personal_center.util.r;
import com.xunmeng.pinduoduo.ui.widget.gnl.ViewPressedStateTintUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends RecyclerView.ViewHolder implements View.OnClickListener {
    private static final int[] r = {R.id.pdd_res_0x7f0905f9, R.id.pdd_res_0x7f0905fc, R.id.pdd_res_0x7f0905fb, R.id.pdd_res_0x7f0905f8, R.id.pdd_res_0x7f0905f7, R.id.pdd_res_0x7f0905fa};

    /* renamed from: a  reason: collision with root package name */
    public Context f19125a;
    private List<IconConfig> d;
    private List<com.xunmeng.pinduoduo.personal_center.c.c> e;
    private View f;
    private View g;
    private WalletInfo h;
    private List<IconConfig> i;
    private List<com.xunmeng.pinduoduo.personal_center.c.c> j;
    private List<IconConfig> k;
    private List<IconConfig> l;
    private Fragment m;
    private List<com.xunmeng.pinduoduo.personal_center.c.c> n;
    private Map<String, JSONObject> o;
    private Map<String, String> p;
    private boolean q;

    private void C(JSONObject jSONObject, List<IconConfig> list, List<com.xunmeng.pinduoduo.personal_center.c.c> list2) {
        for (int i = 0; i < l.u(list) && i < l.u(list2); i++) {
            com.xunmeng.pinduoduo.personal_center.c.c cVar = (com.xunmeng.pinduoduo.personal_center.c.c) l.y(list2, i);
            IconConfig iconConfig = (IconConfig) l.y(list, i);
            if (cVar != null && iconConfig != null) {
                cVar.e.n(jSONObject.optJSONObject(iconConfig.name));
            }
        }
    }

    private void v(View view, List<IconConfig> list, List<com.xunmeng.pinduoduo.personal_center.c.c> list2, int i) {
        int i2;
        int i3;
        int i4;
        for (int i5 = 0; i5 < 6; i5++) {
            View findViewById = view.findViewById(l.b(r, i5));
            if (i == 3) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            list2.add(new com.xunmeng.pinduoduo.personal_center.c.c(view, findViewById, (IconSVGView) findViewById.findViewById(R.id.pdd_res_0x7f090a62), (TextView) findViewById.findViewById(R.id.pdd_res_0x7f091836), new com.xunmeng.pinduoduo.personal_center.entity.l(i2)));
            com.xunmeng.pinduoduo.personal_center.c.c cVar = (com.xunmeng.pinduoduo.personal_center.c.c) l.y(list2, i5);
            cVar.e.j((TextView) cVar.b.findViewById(R.id.pdd_res_0x7f091c2f));
            cVar.e.f(cVar.b.findViewById(R.id.pdd_res_0x7f090bc2));
            cVar.e.c((ImageView) cVar.b.findViewById(R.id.pdd_res_0x7f090c40));
            if (i5 < l.u(list)) {
                IconSVGView.a b = cVar.c.edit().b(((IconConfig) l.y(list, i5)).iconFontTxt);
                if (i == 1) {
                    i3 = -6513508;
                } else if (i == 2) {
                    i3 = -2085340;
                } else {
                    i3 = -36608;
                }
                IconSVGView.a d = b.d(i3);
                if (i == 1) {
                    i4 = -8684678;
                } else if (i == 2) {
                    i4 = -3858924;
                } else {
                    i4 = -2596863;
                }
                d.e(i4).g();
            }
        }
    }

    private void x(f fVar) {
        if (fVar == null) {
            if (this.q) {
                w(this.d, this.e, 1);
                w(this.i, this.j, 2);
                w(this.k, this.n, 3);
                return;
            }
            return;
        }
        List<IconConfig> j = fVar.j();
        if (j != null && l.u(j) != 0) {
            this.d.clear();
            this.d.addAll(j);
        }
        w(this.d, this.e, 1);
        List<IconConfig> k = fVar.k();
        if (k != null && l.u(k) != 0) {
            this.i.clear();
            this.i.addAll(k);
        }
        w(this.i, this.j, 2);
        List<IconConfig> arrayList = new ArrayList<>(this.l);
        this.k.clear();
        List<IconConfig> m = fVar.m();
        if (m != null && l.u(m) != 0) {
            this.k.addAll(0, m);
        }
        List<IconConfig> l = fVar.l();
        List<IconConfig> list = this.k;
        if (l != null && l.u(l) > 0) {
            arrayList = l;
        }
        list.addAll(arrayList);
        CollectionUtils.removeDuplicate(this.k);
        w(this.k, this.n, 3);
    }

    private void z(List<com.xunmeng.pinduoduo.personal_center.c.c> list) {
        com.xunmeng.pinduoduo.personal_center.c.c cVar;
        for (int i = 0; i < l.u(list) && (cVar = (com.xunmeng.pinduoduo.personal_center.c.c) l.y(list, i)) != null; i++) {
            r.b(cVar.b, cVar.d, cVar.e);
        }
    }

    public void c(IconConfig iconConfig, com.xunmeng.pinduoduo.personal_center.c.c cVar, int i) {
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ITracker.event().with(this.f19125a).append("page_el_sn", iconConfig.getPageElSn()).append("has_reddot", String.valueOf(cVar.e.h() <= 0 ? 0 : 1)).click().track();
                    if (l.R("setting", iconConfig.name)) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("needs_activity_result", "1");
                        } catch (JSONException e) {
                            Logger.i("Personal.ElderIconViewHolder", e);
                        }
                        RouterService.getInstance().builder(this.f19125a, iconConfig.url).E().x(1002, this.m).s(jSONObject).r();
                        return;
                    }
                    RouterService.getInstance().builder(this.f19125a, iconConfig.url).E().r();
                    return;
                }
                return;
            }
            IEventTrack.Builder F = F((JSONObject) l.h(this.o, iconConfig.name));
            if (l.M(F.getEventMap()) == 0) {
                F.append("page_el_sn", iconConfig.page_el_sn);
            }
            RouterService.getInstance().builder(this.f19125a, iconConfig.url).t(F.click().track()).E().r();
            return;
        }
        RouterService.getInstance().builder(this.f19125a, iconConfig.url).t(ITracker.event().with(this.f19125a).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(iconConfig.page_el_sn)).append("badge_num", iconConfig.number).click().track()).E().r();
    }

    private void A(WalletInfo walletInfo) {
        if (walletInfo != null && !TextUtils.isEmpty(walletInfo.getTitle()) && !TextUtils.isEmpty(walletInfo.getUrl())) {
            l.T(this.f, 0);
            l.T(this.g, 0);
            this.h = walletInfo;
            l.O((TextView) this.f.findViewById(R.id.pdd_res_0x7f091c63), walletInfo.getTitle());
            int pageElSn = this.h.getPageElSn();
            if (pageElSn != 0) {
                ITracker.event().with(this.f19125a).pageElSn(pageElSn).impr().track();
                return;
            }
            return;
        }
        l.T(this.f, 8);
        l.T(this.g, 8);
    }

    private void B(JSONObject jSONObject) {
        int i;
        if (jSONObject == null) {
            D();
            return;
        }
        C(jSONObject, this.d, this.e);
        C(jSONObject, this.i, this.j);
        C(jSONObject, this.k, this.n);
        Iterator V = l.V(this.d);
        while (true) {
            int i2 = 0;
            if (!V.hasNext()) {
                break;
            }
            IconConfig iconConfig = (IconConfig) V.next();
            if (iconConfig != null) {
                JSONObject optJSONObject = jSONObject.optJSONObject(iconConfig.getName());
                if (optJSONObject != null) {
                    i2 = optJSONObject.optInt("number");
                }
                iconConfig.number = i2;
                ITracker.event().with(this.f19125a).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(iconConfig.page_el_sn)).append("badge_num", i2).impr().track();
            }
        }
        E(jSONObject, this.i, this.j);
        for (int i3 = 0; i3 < l.u(this.k); i3++) {
            IconConfig iconConfig2 = (IconConfig) l.y(this.k, i3);
            if (iconConfig2 != null) {
                JSONObject optJSONObject2 = jSONObject.optJSONObject(iconConfig2.getName());
                IEventTrack.Builder pageElSn = ITracker.event().with(this.f19125a).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(iconConfig2.page_el_sn));
                if (optJSONObject2 != null && optJSONObject2.optInt("type") > 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                pageElSn.append("has_reddot", i).impr().track();
            }
        }
    }

    private void D() {
        Iterator V = l.V(this.e);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.personal_center.c.c) V.next()).e.l();
        }
        Iterator V2 = l.V(this.j);
        while (V2.hasNext()) {
            ((com.xunmeng.pinduoduo.personal_center.c.c) V2.next()).e.l();
        }
        Iterator V3 = l.V(this.n);
        while (V3.hasNext()) {
            ((com.xunmeng.pinduoduo.personal_center.c.c) V3.next()).e.l();
        }
    }

    private void E(JSONObject jSONObject, List<IconConfig> list, List<com.xunmeng.pinduoduo.personal_center.c.c> list2) {
        JSONObject optJSONObject;
        this.o.clear();
        for (int i = 0; i < l.u(list) && i < l.u(list2); i++) {
            IconConfig iconConfig = (IconConfig) l.y(list, i);
            String name = iconConfig.getName();
            JSONObject optJSONObject2 = jSONObject.optJSONObject(name);
            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("track_info")) != null) {
                if (!optJSONObject.has("page_el_sn")) {
                    try {
                        optJSONObject.putOpt("page_el_sn", iconConfig.getPageElSn());
                    } catch (JSONException e) {
                        Logger.e("Personal.ElderIconViewHolder", e);
                    }
                }
                l.I(this.o, name, optJSONObject);
            }
            IEventTrack.Builder F = F((JSONObject) l.h(this.o, name));
            if (l.M(F.getEventMap()) == 0) {
                F.append("page_el_sn", iconConfig.page_el_sn);
            }
            F.impr().track();
        }
    }

    private void s() {
        ArrayList arrayList = new ArrayList(6);
        this.d = arrayList;
        arrayList.add(new IconConfig("show_all_order", ImString.get(R.string.app_personal_text_all_order), "orders.html?type=0&comment_tab=1&combine_orders=1&main_orders=1", "99994", "e675"));
        this.d.add(new IconConfig("order_un_pay", ImString.get(R.string.app_personal_text_un_pay), "orders.html?type=1&comment_tab=1&combine_orders=1&main_orders=1", "99999", "e674"));
        this.d.add(new IconConfig("order_groupping", ImString.get(R.string.app_personal_text_grouping), "orders.html?type=5&comment_tab=1&combine_orders=1&main_orders=1", "99998", "e672"));
        this.d.add(new IconConfig("order_un_delivery", ImString.get(R.string.app_personal_text_un_delivery), "orders.html?type=2&comment_tab=1&combine_orders=1&main_orders=1", "99997", "e673"));
        this.d.add(new IconConfig("order_un_receive", ImString.get(R.string.app_personal_text_un_receive), "orders.html?type=3&comment_tab=1&combine_orders=1&main_orders=1", "99996", "e676"));
        this.d.add(new IconConfig("order_un_comment", ImString.get(R.string.app_personal_text_un_comment), "orders.html?type=4&comment_tab=1&combine_orders=1&main_orders=1", "99995", "e677"));
        ArrayList arrayList2 = new ArrayList(5);
        this.i = arrayList2;
        arrayList2.add(new IconConfig("coupon", ImString.get(R.string.app_personal_text_coupon), PersonalConstant.getUrlCoupons(), "99992", "e670"));
        this.i.add(new IconConfig("goods_collect", ImString.get(R.string.app_personal_text_goods_collect), PersonalConstant.getUrlGoodCollect(), "99991", "e671"));
        this.i.add(new IconConfig("store_collect", ImString.get(R.string.app_personal_text_store_collect), PersonalConstant.getUrlStoreCollect(), "94926", "e66d"));
        this.i.add(new IconConfig("footprint", ImString.get(R.string.app_personal_text_footprint), PersonalConstant.getUrlFootPrint(), "99989", "e66f"));
        this.i.add(new IconConfig("aftersale", ImString.get(R.string.app_personal_text_after_sale), PersonalConstant.getUrlRefunds(), "99990", "e66e"));
        ArrayList arrayList3 = new ArrayList(4);
        this.k = arrayList3;
        arrayList3.add(new IconConfig("train", ImString.get(R.string.app_personal_text_train), PersonalConstant.getUrlTrain(), "1409747", "e66b"));
        ArrayList arrayList4 = new ArrayList(3);
        this.l = arrayList4;
        arrayList4.add(new IconConfig("address", ImString.get(R.string.app_personal_text_address), "addresses.html", "99985", "e66c"));
        this.l.add(new IconConfig("customer_service", ImString.get(R.string.app_personal_text_customer_service), "self_service.html", "99982", "e66a"));
        this.l.add(new IconConfig("setting", ImString.get(R.string.app_personal_text_setting), "setting.html", "99984", "e669"));
        this.k.addAll(this.l);
        Iterator V = l.V(this.d);
        while (V.hasNext()) {
            IconConfig iconConfig = (IconConfig) V.next();
            l.I(this.p, iconConfig.name, iconConfig.iconFontTxt);
        }
        Iterator V2 = l.V(this.i);
        while (V2.hasNext()) {
            IconConfig iconConfig2 = (IconConfig) V2.next();
            l.I(this.p, iconConfig2.name, iconConfig2.iconFontTxt);
        }
        Iterator V3 = l.V(this.k);
        while (V3.hasNext()) {
            IconConfig iconConfig3 = (IconConfig) V3.next();
            l.I(this.p, iconConfig3.name, iconConfig3.iconFontTxt);
        }
    }

    private void t(View view) {
        this.e = new ArrayList(6);
        v(view.findViewById(R.id.pdd_res_0x7f090e96), this.d, this.e, 1);
        this.f = view.findViewById(R.id.pdd_res_0x7f090fb7);
        this.g = view.findViewById(R.id.pdd_res_0x7f091d59);
        this.f.setOnClickListener(this);
        this.j = new ArrayList(6);
        v(view.findViewById(R.id.pdd_res_0x7f090e97), this.i, this.j, 2);
        this.n = new ArrayList(6);
        v(view.findViewById(R.id.pdd_res_0x7f090e95), this.k, this.n, 3);
    }

    private void u() {
        int i;
        List<IconConfig> list;
        String i2 = e.i();
        if (TextUtils.isEmpty(i2)) {
            return;
        }
        JSONArray jSONArray = null;
        try {
            jSONArray = k.c(i2);
        } catch (JSONException e) {
            Logger.e("Personal.ElderIconViewHolder", e);
        }
        if (jSONArray == null) {
            return;
        }
        for (int length = jSONArray.length() - 1; length >= 0; length--) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(length);
                boolean optBoolean = jSONObject.optBoolean("hide");
                int optInt = jSONObject.optInt("index");
                if (optInt <= 6) {
                    i = optInt - 1;
                } else {
                    i = (optInt <= 11 ? optInt - 6 : (optInt - 6) - 5) - 1;
                }
                if (optInt <= 6) {
                    list = this.d;
                } else if (optInt <= 11) {
                    list = this.i;
                } else {
                    list = this.k;
                }
                IconConfig iconConfig = list.get(i);
                if (optBoolean) {
                    Logger.logI("Personal.ElderIconViewHolder", "initConfig remove index:" + optInt + ", subArrayIndex:" + i + ", title:" + iconConfig.text, "0");
                    list.remove(i);
                } else {
                    String optString = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
                    String optString2 = jSONObject.optString(PayChannel.IconContentVO.TYPE_TEXT);
                    Logger.logI("Personal.ElderIconViewHolder", "initConfig set url:" + optString + ", text:" + optString2 + ", text before change:" + iconConfig.text, "0");
                    if (!TextUtils.isEmpty(optString)) {
                        iconConfig.url = optString;
                    }
                    if (!TextUtils.isEmpty(optString2)) {
                        iconConfig.text = optString2;
                    }
                }
            } catch (Exception e2) {
                Logger.e("Personal.ElderIconViewHolder", e2);
            }
        }
    }

    private void y() {
        z(this.e);
        z(this.j);
        z(this.n);
    }

    public c(View view, Fragment fragment) {
        super(view);
        this.o = new HashMap();
        this.p = new HashMap();
        this.q = true;
        this.f19125a = view.getContext();
        this.m = fragment;
        s();
        u();
        t(view);
    }

    private IEventTrack.Builder F(JSONObject jSONObject) {
        IEventTrack.Builder with = ITracker.event().with(this.f19125a);
        if (jSONObject == null) {
            return with;
        }
        JSONArray names = jSONObject.names();
        if (names != null && names.length() > 0) {
            for (int i = 0; i < names.length(); i++) {
                String optString = names.optString(i);
                with.append(optString, jSONObject.opt(optString));
            }
        }
        return with;
    }

    private void w(List<IconConfig> list, List<com.xunmeng.pinduoduo.personal_center.c.c> list2, final int i) {
        int i2;
        final int i3;
        final int i4;
        int i5;
        int u = l.u(list);
        View findViewById = ((com.xunmeng.pinduoduo.personal_center.c.c) l.y(list2, 0)).f19136a.findViewById(R.id.pdd_res_0x7f090e3e);
        if (u <= 3) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        l.T(findViewById, i2);
        for (int i6 = 0; i6 < 6; i6++) {
            View view = ((com.xunmeng.pinduoduo.personal_center.c.c) l.y(list2, i6)).b;
            if (i6 < u) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            l.T(view, i5);
        }
        for (int i7 = 0; i7 < l.u(list2) && i7 < l.u(list); i7++) {
            final com.xunmeng.pinduoduo.personal_center.c.c cVar = (com.xunmeng.pinduoduo.personal_center.c.c) l.y(list2, i7);
            final IconConfig iconConfig = (IconConfig) l.y(list, i7);
            if (iconConfig != null && cVar != null) {
                if (!TextUtils.isEmpty(iconConfig.text)) {
                    l.O(cVar.d, iconConfig.text);
                }
                if (TextUtils.isEmpty(iconConfig.iconFontTxt)) {
                    iconConfig.iconFontTxt = (String) l.h(this.p, iconConfig.name);
                }
                if (i == 1) {
                    i3 = R.color.pdd_res_0x7f060195;
                } else if (i == 2) {
                    i3 = R.color.pdd_res_0x7f060197;
                } else {
                    i3 = R.color.pdd_res_0x7f060199;
                }
                if (i == 1) {
                    i4 = R.color.pdd_res_0x7f060194;
                } else if (i == 2) {
                    i4 = R.color.pdd_res_0x7f060196;
                } else {
                    i4 = R.color.pdd_res_0x7f060198;
                }
                if (!TextUtils.isEmpty(iconConfig.imgUrl) && !iconConfig.isDefault()) {
                    GlideUtils.with(this.f19125a).load(iconConfig.imgUrl).isWebp(true).fitCenter().placeholder(R.drawable.pdd_res_0x7f070579).error(R.drawable.pdd_res_0x7f070579).build().into(new com.xunmeng.pinduoduo.glide.target.b<View, Drawable>(cVar.c) { // from class: com.xunmeng.pinduoduo.personal_center.c.a.c.1
                        @Override // com.xunmeng.pinduoduo.glide.target.b
                        /* renamed from: f */
                        public void k(Drawable drawable) {
                            if (drawable != null && (drawable instanceof j)) {
                                cVar.c.setImageDrawable(ViewPressedStateTintUtil.getPressedStateTintDrawable(c.this.f19125a, new BitmapDrawable(c.this.f19125a.getResources(), ((j) drawable).c()), i3, i4));
                            }
                        }
                    });
                } else if (!TextUtils.isEmpty(iconConfig.iconFontTxt)) {
                    cVar.c.edit().b(iconConfig.iconFontTxt).g();
                } else {
                    cVar.c.setImageDrawable(ViewPressedStateTintUtil.getPressedStateTintDrawable(this.f19125a, (int) R.drawable.pdd_res_0x7f070579, i3, i4));
                    cVar.c.setScaleType(ImageView.ScaleType.FIT_CENTER);
                }
                cVar.b.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.personal_center.c.a.c.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Logger.logI("Personal.ElderIconViewHolder", "Onclick.Personal icon name:" + iconConfig.name + ", url:" + iconConfig.url, "0");
                        c.this.c(iconConfig, cVar, i);
                    }
                });
            }
        }
    }

    public void b(WalletInfo walletInfo, JSONObject jSONObject, f fVar) {
        x(fVar);
        A(walletInfo);
        B(jSONObject);
        y();
        this.q = false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        if (!aa.a() && view.getId() == R.id.pdd_res_0x7f090fb7) {
            StringBuilder sb = new StringBuilder();
            sb.append("Personal.Onclick wallet, url:");
            WalletInfo walletInfo = this.h;
            if (walletInfo != null) {
                str = walletInfo.getUrl();
            } else {
                str = com.pushsdk.a.d;
            }
            sb.append(str);
            Logger.logI("Personal.ElderIconViewHolder", sb.toString(), "0");
            WalletInfo walletInfo2 = this.h;
            if (walletInfo2 != null && !TextUtils.isEmpty(walletInfo2.getUrl())) {
                ITracker.event().with(this.f19125a).pageElSn(this.h.getPageElSn()).click().track();
                RouterService.getInstance().builder(this.f19125a, this.h.getUrl()).E().r();
            }
        }
    }
}
