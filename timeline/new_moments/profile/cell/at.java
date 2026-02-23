package com.xunmeng.pinduoduo.timeline.new_moments.profile.cell;

import android.graphics.drawable.Drawable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.social.common.entity.GoodsEntity;
import com.xunmeng.pinduoduo.timeline.entity.ExtUserInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import java.util.HashMap;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class at extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.profile.a.p> {
    private final TextView f;
    private final RecyclerView g;
    private final com.xunmeng.pinduoduo.timeline.c.t h;
    private List<GoodsEntity> l;
    private final com.xunmeng.pinduoduo.timeline.f.d m;

    private void n(com.xunmeng.pinduoduo.timeline.new_moments.profile.a.p pVar) {
        int i;
        if (this.f != null) {
            ExtUserInfo extUserInfo = pVar.b;
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(pVar.c).h(au.f24322a).j(false)) && extUserInfo != null && !extUserInfo.isSelf()) {
                g.a d = com.xunmeng.pinduoduo.rich.g.d(this.f.getContext());
                StringBuilder sb = new StringBuilder();
                if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(extUserInfo).h(av.f24323a).j(0)) == 1) {
                    i = R.string.app_timeline_male;
                } else {
                    i = R.string.app_timeline_female;
                }
                String string = ImString.getString(R.string.app_timeline_profile_often_order_recommend_title_begin, ImString.get(i));
                String string2 = ImString.getString((int) R.string.app_timeline_profile_often_order_recommend_title_end);
                sb.append(string);
                d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(string), sb.length(), new ForegroundColorSpan(-15395562));
                sb.append("#");
                int length = sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#");
                int length2 = sb.length();
                d.n(length, length2, new AbsoluteSizeSpan(17, true));
                d.n(length, length2, new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)));
                sb.append(string2);
                int length3 = sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(string2);
                int length4 = sb.length();
                d.n(length3, length4, new AbsoluteSizeSpan(17, true));
                d.n(length3, length4, new ForegroundColorSpan(-2085340));
                Drawable drawable = android.support.v4.app.a.getDrawable(this.f.getContext(), R.drawable.pdd_res_0x7f07040c);
                if (drawable != null) {
                    drawable.setBounds(0, 0, ScreenUtil.dip2px(15.0f), ScreenUtil.dip2px(19.0f));
                    sb.append("#");
                    int length5 = sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#");
                    int length6 = sb.length();
                    com.xunmeng.pinduoduo.rich.span.f fVar = new com.xunmeng.pinduoduo.rich.span.f(drawable);
                    fVar.a(ScreenUtil.dip2px(1.0f), 0);
                    d.n(length5, length6, fVar);
                }
                d.d(sb.toString());
                d.q(this.f);
                return;
            }
            boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(pVar.c).h(aw.f24324a).j(false));
            if (extUserInfo != null && extUserInfo.isSelf() && g) {
                g.a d2 = com.xunmeng.pinduoduo.rich.g.d(this.f.getContext());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(ImString.get(R.string.app_timeline_profile_often_order_title));
                sb2.append("#");
                d2.n(sb2.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb2.length(), new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(4.0f)));
                String str = ImString.get(R.string.app_timeline_profile_often_order_tip);
                sb2.append(str);
                d2.n(sb2.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(str), sb2.length(), new AbsoluteSizeSpan(15, true));
                d2.n(sb2.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(str), sb2.length(), new ForegroundColorSpan(com.xunmeng.pinduoduo.social.common.d.a.e));
                d2.d(sb2.toString());
                d2.q(this.f);
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, ImString.get(R.string.app_timeline_profile_often_order_title));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: a */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.profile.a.p pVar) {
        MomentsUserProfileInfo.TopModel topModel = pVar.c;
        String str = pVar.f24308a;
        if (topModel == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075l1", "0");
            return;
        }
        this.l = topModel.getRecommendGoodsList();
        if (this.f != null) {
            n(pVar);
        }
        List<GoodsEntity> list = this.l;
        List<GoodsEntity> subList = list.subList(0, Math.min(15, com.xunmeng.pinduoduo.aop_defensor.l.u(list)));
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "page_sn", "29446");
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "page_el_sn", "8058111");
        if (!com.xunmeng.pinduoduo.timeline.extension.b.b.a(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075l5", "0");
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "friend_scid", str);
            this.h.a(subList, hashMap);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075lA", "0");
        this.h.a(subList, hashMap);
    }

    public at(View view) {
        super(view);
        RecyclerView al;
        com.xunmeng.pinduoduo.timeline.f.d dVar = new com.xunmeng.pinduoduo.timeline.f.d();
        this.m = dVar;
        com.xunmeng.pinduoduo.timeline.c.t tVar = new com.xunmeng.pinduoduo.timeline.c.t(view.getContext());
        this.h = tVar;
        this.f = (TextView) view.findViewById(R.id.tv_title);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09145f);
        this.g = recyclerView;
        if (recyclerView != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(view.getContext());
            linearLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(tVar);
            recyclerView.addItemDecoration(dVar);
        }
        ChildRecyclerViewTrackableManager childRecyclerViewTrackableManager = new ChildRecyclerViewTrackableManager(recyclerView, tVar, tVar);
        childRecyclerViewTrackableManager.setMinVisibleRatio(0.75f);
        ImpressionTracker impressionTracker = new ImpressionTracker(childRecyclerViewTrackableManager);
        ChildRecyclerViewTrackableStateManager childRecyclerViewTrackableStateManager = new ChildRecyclerViewTrackableStateManager();
        if ((this.v instanceof BaseSocialFragment) && (al = ((BaseSocialFragment) this.v).al()) != null) {
            childRecyclerViewTrackableStateManager.init(impressionTracker, recyclerView, al, this.v);
        }
    }
}
