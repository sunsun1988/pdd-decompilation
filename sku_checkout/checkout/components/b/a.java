package com.xunmeng.pinduoduo.sku_checkout.checkout.components.b;

import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.checkout_core.data.address.AddressTipContent;
import com.xunmeng.pinduoduo.checkout_core.data.address.RichTextLabelVo;
import com.xunmeng.pinduoduo.entity.AddressEntity;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21258a;
    private List<com.xunmeng.pinduoduo.checkout_core.data.c.a> I;
    private List<com.xunmeng.pinduoduo.checkout_core.data.c.a> J;
    private List<AddressTipContent> K;
    private List<RichTextLabelVo.a> L;
    private List<DisplayItem> M;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;
    public com.xunmeng.pinduoduo.checkout_core.data.address.b t;
    public String u;
    public int v;
    public String w;

    public AddressEntity D(a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, this, f21258a, false, 12767);
        if (c.f1422a) {
            return (AddressEntity) c.b;
        }
        AddressEntity addressEntity = new AddressEntity();
        addressEntity.setName(aVar.i);
        addressEntity.setMobile(aVar.n);
        addressEntity.setProvince_id(aVar.k);
        addressEntity.setProvince(aVar.j);
        addressEntity.setCity_id(aVar.p);
        addressEntity.setCity(aVar.o);
        addressEntity.setDistrict_id(aVar.m);
        addressEntity.setDistrict(aVar.l);
        addressEntity.setAddress_id(aVar.f);
        addressEntity.setAddressSnapshotId(aVar.g);
        addressEntity.setPost_code(aVar.h);
        addressEntity.setAddress(aVar.r);
        return addressEntity;
    }

    public String y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21258a, false, 12766);
        if (c.f1422a) {
            return (String) c.b;
        }
        String str = this.i;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        if (str.codePointCount(0, l.m(str)) >= 6) {
            return i.b(this.i, 0, 4) + ImString.get(R.string.app_sku_checkout_name_ellipsize_end);
        }
        return this.i;
    }

    public void A(List<com.xunmeng.pinduoduo.checkout_core.data.c.a> list) {
        this.J = list;
    }

    public void B(List<AddressTipContent> list) {
        this.K = list;
    }

    public void C(List<com.xunmeng.pinduoduo.checkout_core.data.c.a> list) {
        this.I = list;
    }

    public void E(List<RichTextLabelVo.a> list) {
        this.L = list;
    }

    public void H(List<DisplayItem> list) {
        this.M = list;
    }

    public List<RichTextLabelVo.a> F() {
        return this.L;
    }

    public List<DisplayItem> G() {
        return this.M;
    }

    public boolean x() {
        return this.c;
    }

    public List<com.xunmeng.pinduoduo.checkout_core.data.c.a> z() {
        return this.J;
    }
}
