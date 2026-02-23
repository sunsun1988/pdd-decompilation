package com.xunmeng.pinduoduo.goods.holder.b;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.section.data.c;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends a<com.xunmeng.pinduoduo.goods.entity.section.data.c> implements View.OnClickListener, com.xunmeng.pinduoduo.goods.i.a {
    protected String m;
    protected View n;
    protected TextView o;
    protected TextView p;
    protected View q;
    protected IconSVGView r;
    protected ImageView s;
    protected IconSVGView t;
    protected com.xunmeng.pinduoduo.goods.entity.section.data.c u;
    protected List<com.xunmeng.pinduoduo.goods.entity.h> v;
    protected boolean w = false;
    protected int x = com.xunmeng.pinduoduo.goods.utils.a.w;
    protected int y = com.xunmeng.pinduoduo.goods.utils.a.w;
    protected int z = 0;

    private void D() {
        View view = this.q;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams c = com.xunmeng.pinduoduo.goods.utils.b.c(view);
        if (c instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c;
            marginLayoutParams.rightMargin = com.xunmeng.pinduoduo.goods.utils.a.k + ay.f(this.r);
            this.q.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: A */
    public com.xunmeng.pinduoduo.goods.entity.section.data.c j(com.xunmeng.pinduoduo.goods.model.m mVar, GoodsDynamicSection goodsDynamicSection) {
        if (goodsDynamicSection == null) {
            return null;
        }
        this.v = goodsDynamicSection.getTrackList();
        return (com.xunmeng.pinduoduo.goods.entity.section.data.c) goodsDynamicSection.getSectionData(com.xunmeng.pinduoduo.goods.entity.section.data.c.class);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: B */
    public void l(com.xunmeng.pinduoduo.goods.entity.section.data.c cVar) {
        this.u = cVar;
        String str = cVar.b;
        if ((TextUtils.isEmpty(str) && cVar.f == null) || this.o == null) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 8);
            return;
        }
        if (this.p != null && !TextUtils.isEmpty(cVar.c)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, cVar.c);
            this.p.setVisibility(0);
        } else {
            TextView textView = this.p;
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
        String str2 = cVar.f15837a;
        if (this.t != null && this.s != null) {
            if (!TextUtils.isEmpty(str2)) {
                this.t.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.s, 0);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.s.getLayoutParams();
                layoutParams.width = this.x;
                layoutParams.height = this.y + this.z;
                GlideUtils.with(this.d).load(str2).decodeDesiredSize(this.x, this.y).into(this.s);
                this.s.setPadding(0, 0, 0, this.z);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.s, 8);
                this.t.setVisibility(0);
            }
        }
        if (cVar.f != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, cVar.f);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, cVar.b);
        }
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.o);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.p);
        if (str != null && str.startsWith("「")) {
            com.xunmeng.pinduoduo.goods.utils.b.d(this.o, -ScreenUtil.dip2px(com.xunmeng.pinduoduo.goods.util.m.l()));
        } else {
            com.xunmeng.pinduoduo.goods.utils.b.d(this.o, 0.0f);
        }
        com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 0);
        com.xunmeng.pinduoduo.goods.utils.b.h(this.b, this);
        ay.j(this.b, str);
        if (!this.w) {
            this.w = true;
            com.xunmeng.pinduoduo.goods.dynamic.b.b.d(this.d, this.v);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.i.a
    public void C(boolean z) {
        int i;
        View view = this.n;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }
    }

    public void onClick(View view) {
        c.a aVar;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ch", "0");
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        com.xunmeng.pinduoduo.goods.entity.section.data.c cVar = this.u;
        if (cVar == null) {
            aVar = null;
        } else {
            aVar = cVar.d;
        }
        if (this.u != null && aVar != null) {
            JSONObject jsonElementToJSONObject = JSONFormatUtils.jsonElementToJSONObject(aVar.b);
            com.xunmeng.pinduoduo.m.a aVar2 = new com.xunmeng.pinduoduo.m.a();
            aVar2.a(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, aVar.f15838a);
            aVar2.e(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jsonElementToJSONObject);
            com.xunmeng.pinduoduo.goods.j.a.y yVar = new com.xunmeng.pinduoduo.goods.j.a.y(null, null);
            ArrayList arrayList = new ArrayList();
            arrayList.add(aVar2.f());
            try {
                yVar.a(arrayList, this.d);
            } catch (Exception e) {
                Logger.logE("CommonIconTextSection", "lego action execute exception. " + e.toString(), "0");
            }
            com.xunmeng.pinduoduo.goods.dynamic.b.b.f(this.d, this.u.e);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Cw", "0");
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    public void k(View view) {
        this.d = view.getContext();
        this.r = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f091379);
        this.q = view.findViewById(R.id.pdd_res_0x7f090ea1);
        this.o = (TextView) view.findViewById(R.id.tv_content);
        this.p = (TextView) view.findViewById(R.id.pdd_res_0x7f0919aa);
        this.n = view.findViewById(R.id.pdd_res_0x7f09167b);
        this.t = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090b1f);
        this.s = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b20);
        D();
    }
}
