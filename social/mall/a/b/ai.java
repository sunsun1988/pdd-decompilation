package com.xunmeng.pinduoduo.social.mall.a.b;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.MotionEvent;
import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.MediaBrief;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.NestedOnScreenCalculator;
import com.xunmeng.pinduoduo.util.impr.NestedRecyclerViewTrackableManager;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ai extends com.xunmeng.pinduoduo.social.mall.base.a.a.c<com.xunmeng.pinduoduo.social.mall.a.c.i> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22263a;
    private final com.xunmeng.pinduoduo.social.mall.a.b.a.c f;
    private final GridLayoutManager g;
    private float h;
    private float i;

    @Override // com.xunmeng.pinduoduo.social.mall.base.a.a.c, com.xunmeng.pinduoduo.social.mall.base.a.a.a
    /* renamed from: b */
    public void d(com.xunmeng.pinduoduo.social.mall.a.c.i iVar) {
        int i;
        if (com.android.efix.d.c(new Object[]{iVar}, this, f22263a, false, 14181).f1422a) {
            return;
        }
        super.d(iVar);
        List<MediaBrief> a2 = iVar.a();
        GridLayoutManager gridLayoutManager = this.g;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(a2) > 1) {
            i = 3;
        } else {
            i = 2;
        }
        gridLayoutManager.setSpanCount(i);
        this.f.b(iVar.g, a2);
    }

    public ai(View view, RecyclerView recyclerView) {
        super(view, recyclerView);
        com.xunmeng.pinduoduo.social.mall.a.b.a.c cVar = new com.xunmeng.pinduoduo.social.mall.a.b.a.c(view.getContext(), this.o);
        this.f = cVar;
        RecyclerView recyclerView2 = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09132f);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(view.getContext(), 3);
        this.g = gridLayoutManager;
        recyclerView2.setLayoutManager(gridLayoutManager);
        recyclerView2.addItemDecoration(new com.xunmeng.pinduoduo.widget.f(ScreenUtil.dip2px(3.0f), ScreenUtil.dip2px(3.0f)));
        recyclerView2.setAdapter(cVar);
        recyclerView2.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.aj

            /* renamed from: a  reason: collision with root package name */
            private final ai f22264a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f22264a.e(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22264a = this;
            }
        });
        NestedRecyclerViewTrackableManager nestedRecyclerViewTrackableManager = new NestedRecyclerViewTrackableManager(recyclerView2, cVar, cVar);
        ImpressionTracker impressionTracker = new ImpressionTracker(nestedRecyclerViewTrackableManager);
        com.xunmeng.pinduoduo.social.common.t.a aVar = new com.xunmeng.pinduoduo.social.common.t.a();
        if (this.m != null && recyclerView != null) {
            nestedRecyclerViewTrackableManager.setOuterVisibleContainer(recyclerView);
            nestedRecyclerViewTrackableManager.setOnScreenCalculator(new NestedOnScreenCalculator(nestedRecyclerViewTrackableManager));
            aVar.h(impressionTracker, nestedRecyclerViewTrackableManager, recyclerView2, recyclerView, this.m);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean e(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.h = motionEvent.getX();
            this.i = motionEvent.getY();
            return false;
        } else if (motionEvent.getAction() == 1 && view.getId() != 0 && Math.abs(this.h - motionEvent.getX()) <= 5.0f && Math.abs(this.i - motionEvent.getY()) <= 5.0f) {
            u(view);
            return false;
        } else {
            return false;
        }
    }
}
