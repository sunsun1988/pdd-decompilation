package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.IEvent;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.holder.bx;
import com.xunmeng.pinduoduo.mall.view.MallCommentLabelView;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bx extends dh {
    private static final int k = ScreenUtil.dip2px(7.0f);

    /* renamed from: a  reason: collision with root package name */
    public IconView f17685a;
    public TextView b;
    public boolean c;
    public int e;
    private View l;
    private View m;
    private LinearLayout n;
    private LinearLayout o;
    private Context p;
    private ICommentTrack q;
    private final List<MallCombinationInfo.g> r;
    private boolean s;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.holder.bx$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements View.OnLayoutChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f17686a;

        AnonymousClass1(View view) {
            this.f17686a = view;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c() {
            bx bxVar = bx.this;
            bxVar.e = bxVar.f17685a.getLeft() - bx.this.b.getRight();
            bx.this.g();
            bx bxVar2 = bx.this;
            bxVar2.h(bxVar2.c);
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            com.xunmeng.pinduoduo.mall.bg.a().c("MallCommentEntranceViewHolder#mall_MallCommentEntranceViewHolder_onLayoutChange", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.holder.ca

                /* renamed from: a  reason: collision with root package name */
                private final bx.AnonymousClass1 f17694a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17694a.c();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17694a = this;
                }
            });
            this.f17686a.removeOnLayoutChangeListener(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.bb
    public void d(boolean z) {
        int i;
        int i2;
        String str;
        this.c = z;
        View view = this.itemView;
        int i3 = -1;
        int i4 = 0;
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        view.setBackgroundColor(i);
        LinearLayout linearLayout = this.n;
        if (z) {
            i3 = 0;
        }
        linearLayout.setBackgroundColor(i3);
        TextView textView = this.b;
        String str2 = "#99ffffff";
        if (textView != null) {
            if (z) {
                str = "#99ffffff";
            } else {
                str = "#9c9c9c";
            }
            textView.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.b(str));
        }
        IconView iconView = this.f17685a;
        if (!z) {
            str2 = "#9c9c9c";
        }
        iconView.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.b(str2));
        View view2 = this.l;
        Resources resources = this.p.getResources();
        if (z) {
            i2 = R.color.pdd_res_0x7f06016f;
        } else {
            i2 = R.color.pdd_res_0x7f06016e;
        }
        view2.setBackgroundColor(resources.getColor(i2));
        View view3 = this.l;
        if (!z && !this.s) {
            i4 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view3, i4);
        h(z);
    }

    public void f(List<MallCombinationInfo.g> list, boolean z) {
        int i;
        int a2;
        this.r.clear();
        this.r.addAll(list);
        this.s = z;
        View view = this.l;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        if (this.b != null && (a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.apollo.a.l().y("app_mall.app_mall_comment_entrance_text_size", "-1"))) > 0) {
            this.b.setTextSize(1, a2);
        }
    }

    public void g() {
        this.o.removeAllViews();
        float f = 0.0f;
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.r); i++) {
            MallCombinationInfo.g gVar = (MallCombinationInfo.g) com.xunmeng.pinduoduo.aop_defensor.l.y(this.r, i);
            if (gVar != null) {
                MallCommentLabelView mallCommentLabelView = new MallCommentLabelView(this.p);
                mallCommentLabelView.a(gVar, this.c);
                float labelWidth = f + mallCommentLabelView.getLabelWidth();
                int i2 = k;
                f = labelWidth + i2;
                if (f < this.e) {
                    this.o.addView(mallCommentLabelView);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mallCommentLabelView.getLayoutParams();
                    marginLayoutParams.leftMargin = i2;
                    mallCommentLabelView.setLayoutParams(marginLayoutParams);
                } else {
                    return;
                }
            }
        }
    }

    public void h(boolean z) {
        int childCount = this.o.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.o.getChildAt(i);
            if (childAt instanceof MallCommentLabelView) {
                MallCommentLabelView mallCommentLabelView = (MallCommentLabelView) childAt;
                if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.r)) {
                    MallCombinationInfo.g gVar = (MallCombinationInfo.g) com.xunmeng.pinduoduo.aop_defensor.l.y(this.r, i);
                    if (gVar != null) {
                        mallCommentLabelView.b(z, gVar);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public bx(View view, final com.xunmeng.pinduoduo.mall.a.f fVar) {
        super(view);
        this.e = 0;
        this.r = new ArrayList();
        this.s = false;
        this.p = view.getContext();
        this.f17685a = (IconView) view.findViewById(R.id.pdd_res_0x7f090609);
        this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f09060b);
        this.l = view.findViewById(R.id.pdd_res_0x7f090608);
        this.m = view.findViewById(R.id.pdd_res_0x7f09060a);
        this.n = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090607);
        this.o = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f09161d);
        this.m.setOnClickListener(new View.OnClickListener(this, fVar) { // from class: com.xunmeng.pinduoduo.mall.holder.by

            /* renamed from: a  reason: collision with root package name */
            private final bx f17687a;
            private final com.xunmeng.pinduoduo.mall.a.f b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f17687a.j(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17687a = this;
                this.b = fVar;
            }
        });
        this.m.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.mall.holder.bz

            /* renamed from: a  reason: collision with root package name */
            private final bx f17688a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f17688a.i(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17688a = this;
            }
        });
        view.addOnLayoutChangeListener(new AnonymousClass1(view));
        this.q = (ICommentTrack) Router.build("ICommentTrack").getModuleService(ICommentTrack.class);
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "1203990");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "exps", this.q.getExtraParams());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "op", EventStat.Op.IMPR.value());
        EventTrackSafetyUtils.trackEvent(this.p, (IEvent) null, hashMap);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, ImString.get(R.string.app_mall_new_comment_labels_new_title));
        this.b.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.b("#9c9c9c"));
        this.f17685a.setTextSize(10.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean i(View view, MotionEvent motionEvent) {
        int i;
        int i2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (this.c) {
                    i2 = 0;
                } else {
                    i2 = -1;
                }
                this.n.setBackgroundColor(i2);
            }
        } else {
            LinearLayout linearLayout = this.n;
            if (this.c) {
                i = com.xunmeng.pinduoduo.mall.c.af.i;
            } else {
                i = com.xunmeng.pinduoduo.mall.c.af.h;
            }
            linearLayout.setBackgroundColor(i);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(com.xunmeng.pinduoduo.mall.a.f fVar, View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && fVar != null) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "1203990");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "exps", this.q.getExtraParams());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "op", EventStat.Op.CLICK.value());
            EventTrackSafetyUtils.trackEvent(this.p, (IEvent) null, hashMap);
            fVar.n(1);
        }
    }
}
