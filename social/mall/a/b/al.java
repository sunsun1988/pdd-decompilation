package com.xunmeng.pinduoduo.social.mall.a.b;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.MotionEvent;
import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.NestedOnScreenCalculator;
import com.xunmeng.pinduoduo.util.impr.NestedRecyclerViewTrackableManager;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class al extends com.xunmeng.pinduoduo.social.mall.base.a.a.c<com.xunmeng.pinduoduo.social.mall.a.c.j> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22265a;
    private final com.xunmeng.pinduoduo.social.mall.a.b.a.e f;
    private float g;
    private float h;

    @Override // com.xunmeng.pinduoduo.social.mall.base.a.a.c, com.xunmeng.pinduoduo.social.mall.base.a.a.a
    /* renamed from: b */
    public void d(com.xunmeng.pinduoduo.social.mall.a.c.j jVar) {
        if (com.android.efix.d.c(new Object[]{jVar}, this, f22265a, false, 14184).f1422a) {
            return;
        }
        super.d(jVar);
        this.f.c(jVar.g, jVar.a());
    }

    public al(View view, RecyclerView recyclerView) {
        super(view, recyclerView);
        com.xunmeng.pinduoduo.social.mall.a.b.a.e eVar = new com.xunmeng.pinduoduo.social.mall.a.b.a.e(view.getContext(), this.o);
        this.f = eVar;
        RecyclerView recyclerView2 = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09132f);
        recyclerView2.setLayoutManager(new GridLayoutManager(view.getContext(), 3));
        recyclerView2.addItemDecoration(new com.xunmeng.pinduoduo.widget.f(ScreenUtil.dip2px(3.0f), ScreenUtil.dip2px(4.0f)));
        recyclerView2.setAdapter(eVar);
        recyclerView2.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.am

            /* renamed from: a  reason: collision with root package name */
            private final al f22266a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f22266a.e(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22266a = this;
            }
        });
        NestedRecyclerViewTrackableManager nestedRecyclerViewTrackableManager = new NestedRecyclerViewTrackableManager(recyclerView2, eVar, eVar);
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
            this.g = motionEvent.getX();
            this.h = motionEvent.getY();
            return false;
        } else if (motionEvent.getAction() == 1 && view.getId() != 0 && Math.abs(this.g - motionEvent.getX()) <= 5.0f && Math.abs(this.h - motionEvent.getY()) <= 5.0f) {
            u(view);
            return false;
        } else {
            return false;
        }
    }
}
