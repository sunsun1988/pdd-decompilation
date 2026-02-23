package com.xunmeng.pinduoduo.goods.holder.b;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.entity.EndorseSectionData;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.RulerTag;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p extends a<com.xunmeng.pinduoduo.goods.model.m> implements View.OnClickListener, com.xunmeng.pinduoduo.goods.i.a {
    public IconSVGView m;
    private View p;
    private LinearLayout q;
    private LayoutInflater r;
    private EndorseSectionData s;
    private final List<RulerTag> t = new ArrayList();

    private void u() {
        ViewGroup.LayoutParams c = com.xunmeng.pinduoduo.goods.utils.b.c(this.q);
        if (c instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c;
            marginLayoutParams.rightMargin = com.xunmeng.pinduoduo.goods.utils.a.f + ay.f(this.m);
            this.q.setLayoutParams(marginLayoutParams);
        }
    }

    private void v(List<RulerTag> list) {
        if (this.t.equals(list)) {
            return;
        }
        int i = 1;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 1) {
            i = 0;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            RulerTag rulerTag = (RulerTag) V.next();
            if (rulerTag != null) {
                jSONArray.put(rulerTag.getType());
            }
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(4407980).f("type", i).i("tag", jSONArray).o().p();
    }

    @Override // com.xunmeng.pinduoduo.goods.i.a
    public void C(boolean z) {
        int i;
        View view = this.p;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    public void k(View view) {
        this.r = LayoutInflater.from(this.d);
        this.p = view.findViewById(R.id.pdd_res_0x7f09167b);
        this.m = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f091379);
        this.q = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e44);
        view.setOnClickListener(this);
        u();
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: o */
    public void l(com.xunmeng.pinduoduo.goods.model.m mVar) {
        List<RulerTag> tags;
        EndorseSectionData u = com.xunmeng.pinduoduo.goods.util.ab.u(this.c);
        this.s = u;
        if (u != null && (tags = u.getTags()) != null && !tags.isEmpty()) {
            int displayWidth = ScreenUtil.getDisplayWidth(this.d);
            ViewGroup.LayoutParams layoutParams = this.q.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                displayWidth = (displayWidth - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin;
            }
            List<RulerTag> f = o.f(this.q, tags, this.d, this.r, mVar, displayWidth);
            v(f);
            this.t.clear();
            this.t.addAll(f);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073CE", "0");
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        EndorseSectionData endorseSectionData = this.s;
        if (endorseSectionData == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073CG", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.EndorseSection#click", "mEndorseSection is null");
            return;
        }
        if (!TextUtils.isEmpty(endorseSectionData.getLegoUrl())) {
            com.xunmeng.pinduoduo.goods.util.q.n(null, this.s.getLegoUrl(), com.xunmeng.pinduoduo.goods.util.h.b(this.s.getLegoData()), com.xunmeng.pinduoduo.goods.util.n.c(view.getContext()), "goods_detail_endorse_popup", true);
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Dc", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.EndorseSection#click", "mEndorseSection.getLegoUrl() is null");
        }
        int i = 1;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.t) == 1) {
            i = 0;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.t);
        while (V.hasNext()) {
            RulerTag rulerTag = (RulerTag) V.next();
            if (rulerTag != null) {
                jSONArray.put(rulerTag.getType());
            }
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(4407980).f("type", i).i("tag", jSONArray).n().p();
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: n */
    public com.xunmeng.pinduoduo.goods.model.m j(com.xunmeng.pinduoduo.goods.model.m mVar, GoodsDynamicSection goodsDynamicSection) {
        List<RulerTag> tags;
        EndorseSectionData u = com.xunmeng.pinduoduo.goods.util.ab.u(mVar);
        if (u == null || (tags = u.getTags()) == null || tags.isEmpty()) {
            return null;
        }
        return mVar;
    }
}
