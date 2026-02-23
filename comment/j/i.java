package com.xunmeng.pinduoduo.comment.j;

import android.content.Context;
import android.graphics.Outline;
import android.os.Build;
import android.support.v7.widget.CardView;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.comment.model.h;
import com.xunmeng.pinduoduo.comment_base.WorksTrackData;
import com.xunmeng.pinduoduo.comment_base.d.b.a;
import com.xunmeng.pinduoduo.comment_base.d.b.b;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.x;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i implements View.OnClickListener {
    private com.xunmeng.pinduoduo.comment.manager.c A;

    /* renamed from: a  reason: collision with root package name */
    public View f13605a;
    public ImageView b;
    public Context c;
    private View p;
    private View q;
    private ImageView r;
    private CardView s;
    private View t;
    private boolean u;
    private com.xunmeng.pinduoduo.comment.l.c v;
    private boolean w;
    private com.xunmeng.pinduoduo.comment_base.d.b.b x;
    private int y = 1;
    private a.C0594a z;

    private void B() {
        if (!this.v.d()) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.f13605a, 0);
        ITracker.event().with(this.c).pageElSn(6151157).impr().track();
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Comment, "EffectFilterHolder#EffectFilterTip", new Runnable() { // from class: com.xunmeng.pinduoduo.comment.j.i.2
            @Override // java.lang.Runnable
            public void run() {
                if (!x.a(i.this.c)) {
                    return;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(i.this.f13605a, 8);
            }
        }, 3000L);
    }

    public void e(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.p.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.topMargin = ScreenUtil.dip2px(i);
            this.p.setLayoutParams(layoutParams);
        }
    }

    public void f(View.OnClickListener onClickListener) {
        this.f13605a.setOnClickListener(onClickListener);
        this.q.setOnClickListener(onClickListener);
    }

    public void g(int i) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.p, i);
    }

    public void h(com.xunmeng.pinduoduo.comment_base.d.b.b bVar) {
        int i;
        int i2;
        int i3;
        boolean z = bVar instanceof b.a;
        Logger.logI("Comment.EffectFilterHolder", "bindData noEffect:" + z, "0");
        if (!z) {
            Object l = bVar.l();
            if (l != null) {
                GlideUtils.with(this.c).placeholder(R.drawable.pdd_res_0x7f0700d2).load(l).centerCrop().into(this.b);
            }
            if (!com.xunmeng.pinduoduo.comment.k.a.t() && this.w) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000739A", "0");
                B();
                com.xunmeng.pinduoduo.comment.k.a.u();
            }
        }
        ImageView imageView = this.r;
        int i4 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i);
        ImageView imageView2 = this.b;
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView2, i2);
        CardView cardView = this.s;
        if (z) {
            i3 = 8;
        } else {
            i3 = 0;
        }
        cardView.setVisibility(i3);
        View view = this.t;
        if (z) {
            i4 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i4);
    }

    public void k(List<a.C0594a> list, com.xunmeng.pinduoduo.comment.manager.c cVar, List<h.b> list2, int i) {
        int i2;
        Pair<com.xunmeng.pinduoduo.comment_base.d.b.b, Integer> l;
        if (!this.u) {
            return;
        }
        String str = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073a5", "0");
        IEventTrack.Builder impr = ITracker.event().with(this.c).pageElSn(3260032).impr();
        if (!list.isEmpty() && com.xunmeng.pinduoduo.aop_defensor.l.y(list, i) != null) {
            List<com.xunmeng.pinduoduo.comment_base.d.b.b> list3 = ((a.C0594a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).d;
            if (cVar != null && list3 != null && !list3.isEmpty()) {
                com.xunmeng.pinduoduo.comment_base.d.b.b bVar = (com.xunmeng.pinduoduo.comment_base.d.b.b) com.xunmeng.pinduoduo.aop_defensor.l.y(list3, 0);
                if (bVar == null) {
                    impr.track();
                    return;
                }
                if (!TextUtils.isEmpty(bVar.i())) {
                    str = bVar.i();
                }
                String v = com.xunmeng.pinduoduo.comment.k.a.v();
                int i3 = 1;
                if (list2 != null && com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 0) != null && !TextUtils.isEmpty(((h.b) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 0)).f13668a) && (l = l(list3, (str = ((h.b) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, 0)).f13668a))) != null) {
                    bVar = (com.xunmeng.pinduoduo.comment_base.d.b.b) l.first;
                    i2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) l.second) + 1;
                } else {
                    i2 = 1;
                }
                boolean z = !com.xunmeng.pinduoduo.aop_defensor.l.R(v, str);
                Logger.logI("Comment.EffectFilterHolder", "effectTabListReady  effectId:" + bVar.i() + ", recommendIdChanged:" + z + ", cacheRecommendId:" + v, "0");
                if (z) {
                    if (!bVar.h()) {
                        com.xunmeng.pinduoduo.comment.k.a.w(str);
                    }
                    cVar.G(i2, (a.C0594a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i), bVar, true);
                } else {
                    if (list2 != null) {
                        this.y = i2;
                    }
                    cVar.G(this.y, (a.C0594a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i), bVar, false);
                    h(bVar);
                    this.x = bVar;
                    this.z = (a.C0594a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                    this.A = cVar;
                }
                IEventTrack.Builder append = impr.append("motion_id", bVar.i());
                if (!z) {
                    i3 = 2;
                }
                append.append("recommend_type", i3).track();
                return;
            }
            impr.track();
            return;
        }
        impr.track();
    }

    public boolean o() {
        String str;
        com.xunmeng.pinduoduo.comment.manager.c cVar = this.A;
        if (cVar != null) {
            str = cVar.O();
        } else {
            str = com.pushsdk.a.d;
        }
        return TextUtils.equals(str, "6");
    }

    public i(View view, boolean z, boolean z2, com.xunmeng.pinduoduo.comment.l.c cVar, com.xunmeng.pinduoduo.comment.manager.c cVar2) {
        this.u = z2;
        this.v = cVar;
        this.w = z;
        this.A = cVar2;
        d(view);
    }

    public void d(View view) {
        this.p = view.findViewById(R.id.pdd_res_0x7f0906b2);
        this.f13605a = view.findViewById(R.id.pdd_res_0x7f0906cd);
        this.q = view.findViewById(R.id.pdd_res_0x7f0906cc);
        this.r = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a5f);
        this.b = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a61);
        this.s = (CardView) view.findViewById(R.id.pdd_res_0x7f090585);
        this.t = view.findViewById(R.id.pdd_res_0x7f091cd8);
        this.c = view.getContext();
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.p, 0);
        if (Build.VERSION.SDK_INT >= 21) {
            this.b.setOutlineProvider(new ViewOutlineProvider() { // from class: com.xunmeng.pinduoduo.comment.j.i.1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view2, Outline outline) {
                    outline.setRect(0, 0, i.this.b.getWidth(), i.this.b.getHeight());
                }
            });
        }
        f(this);
        if (!this.u) {
            ITracker.event().with(this.c).pageElSn(3260032).impr().track();
        }
    }

    public void i() {
        if (com.xunmeng.pinduoduo.comment.k.a.t() && !com.xunmeng.pinduoduo.comment.k.a.x() && !com.xunmeng.pinduoduo.comment.k.a.z()) {
            B();
            com.xunmeng.pinduoduo.comment.k.a.y();
        }
    }

    public void j(WorksTrackData worksTrackData, String str, String str2) {
        if (com.xunmeng.pinduoduo.comment.utils.a.w()) {
            if (worksTrackData == null) {
                return;
            }
            if (TextUtils.isEmpty(str)) {
                worksTrackData.setEffectInfo(null);
            }
        } else if (worksTrackData == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (com.xunmeng.pinduoduo.basekit.commonutil.b.a(str) != 0 && com.xunmeng.pinduoduo.basekit.commonutil.b.a(str2) != 0) {
            String b = com.xunmeng.pinduoduo.effectservice.service.a.b(com.xunmeng.pinduoduo.basekit.commonutil.b.a(str2), com.xunmeng.pinduoduo.basekit.commonutil.b.a(str));
            Logger.logI("Comment.EffectFilterHolder", "setEffectInfo effectId:" + str + ", tabId:" + str2 + ", effectInfo:" + b, "0");
            worksTrackData.setMotionId(str);
            worksTrackData.setMotionType(str2);
            worksTrackData.setEffectInfo(b);
        }
    }

    public Pair<com.xunmeng.pinduoduo.comment_base.d.b.b, Integer> l(List<com.xunmeng.pinduoduo.comment_base.d.b.b> list, String str) {
        if (TextUtils.isEmpty(str) || list.isEmpty()) {
            return null;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            com.xunmeng.pinduoduo.comment_base.d.b.b bVar = (com.xunmeng.pinduoduo.comment_base.d.b.b) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            if (bVar != null && TextUtils.equals(bVar.i(), str)) {
                Logger.logI("Comment.EffectFilterHolder", "getRecommendMaterial.id" + bVar.i(), "0");
                return Pair.create(bVar, Integer.valueOf(i));
            }
        }
        return null;
    }

    public void m() {
        ITracker.event().with(this.c).pageElSn(3260032).impr().track();
    }

    public void n() {
        if (o()) {
            this.v.c();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.xunmeng.pinduoduo.comment.manager.c cVar;
        if (aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0906cc || id == R.id.pdd_res_0x7f0906cd) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073a7", "0");
            this.v.b();
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.f13605a, 8);
            if (this.x != null && (cVar = this.A) != null && !cVar.T()) {
                this.A.G(this.y, this.z, this.x, true);
                this.x = null;
            }
            if (id == R.id.pdd_res_0x7f0906cd) {
                ITracker.event().with(this.c).pageElSn(6151157).click().track();
            }
        }
    }
}
