package com.xunmeng.pinduoduo.social.mall.a.b;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView;
import com.xunmeng.pinduoduo.social.mall.entity.MallMoment;
import com.xunmeng.pinduoduo.social.mall.view.MallTextWrapperView;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class x extends com.xunmeng.pinduoduo.social.mall.base.a.a.c<com.xunmeng.pinduoduo.social.mall.a.c.e> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22277a;
    private final MallTextWrapperView g;

    @Override // com.xunmeng.pinduoduo.social.mall.base.a.a.c, com.xunmeng.pinduoduo.social.mall.base.a.a.a
    /* renamed from: b */
    public void d(com.xunmeng.pinduoduo.social.mall.a.c.e eVar) {
        String str;
        if (com.android.efix.d.c(new Object[]{eVar}, this, f22277a, false, 14146).f1422a) {
            return;
        }
        super.d(eVar);
        final UniversalDetailConDef universalDetailConDef = eVar.f22281a;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("page_el_sn", (Number) 8542288);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("type", (Number) 2);
        jsonObject2.add("params", jsonObject);
        universalDetailConDef.setTrackInfo(jsonObject2);
        MallMoment mallMoment = this.s;
        String str2 = com.pushsdk.a.d;
        if (mallMoment != null) {
            str = this.s.getJumpUrl();
        } else {
            str = com.pushsdk.a.d;
        }
        universalDetailConDef.setLinkUrl(str);
        if (this.s != null) {
            str2 = this.s.getBroadcastSn();
        }
        this.g.b(universalDetailConDef, com.xunmeng.pinduoduo.social.mall.c.c.b(this.itemView.getContext(), this.s, this.o), str2);
        this.g.setTextWrapperCallback(new TextWrapperView.a() { // from class: com.xunmeng.pinduoduo.social.mall.a.b.x.1
            public static com.android.efix.a f;

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void a(int i) {
                if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f, false, 14166).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.social.common.view.template.w.a(this, i);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void b(Object obj, boolean z) {
                if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 14158).f1422a) {
                    return;
                }
                PLog.logI("Mall.MainTextCell", "onExpandStateChanged tag = " + obj + ", isExpand = " + z, "0");
                com.xunmeng.pinduoduo.social.mall.c.c.b(x.this.itemView.getContext(), x.this.s, x.this.o).pageElSn(8542287).click().track();
                universalDetailConDef.setExpand(z);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void c(Object obj, boolean z) {
                if (com.android.efix.d.c(new Object[]{obj, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 14163).f1422a) {
                    return;
                }
                PLog.logI("Mall.MainTextCell", "onShowExpandStateChanged tag = " + obj + ", showExpand = " + z, "0");
                universalDetailConDef.setShowExpand(z);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void d(TextView textView, String str3) {
                if (com.android.efix.d.c(new Object[]{textView, str3}, this, f, false, 14168).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.social.common.view.template.w.d(this, textView, str3);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public boolean e(String str3, int i, Map map) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{str3, new Integer(i), map}, this, f, false, 14171);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return com.xunmeng.pinduoduo.social.common.view.template.w.e(this, str3, i, map);
            }
        });
    }

    public x(View view, RecyclerView recyclerView) {
        super(view, recyclerView);
        MallTextWrapperView mallTextWrapperView = (MallTextWrapperView) view.findViewById(R.id.pdd_res_0x7f091057);
        this.g = mallTextWrapperView;
        mallTextWrapperView.d(ScreenUtil.dip2px(4.0f), 1.0f);
    }
}
