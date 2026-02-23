package com.xunmeng.pinduoduo.app_favorite_mall.widget.recommend_entrance;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.a.c;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.v;
import com.xunmeng.pinduoduo.app_favorite_mall.f.o;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RecommendEntranceViewV3 extends AbstractRecommendEntranceView {
    private RecyclerView h;
    private com.xunmeng.pinduoduo.app_favorite_mall.c.d.b i;
    private TextView j;
    private View k;
    private View l;
    private View m;
    private View n;
    private TextView o;
    private float p;
    private float q;

    public RecommendEntranceViewV3(Context context) {
        this(context, null);
    }

    public RecommendEntranceViewV3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void r() {
        o.b(this.m.getContext()).pageElSn(3311109).impr().track();
    }

    private void s(boolean z) {
        int i;
        o.b(this.m.getContext()).pageElSn(2828600).appendSafely("is_top", (Object) Integer.valueOf(z ? 1 : 0)).impr().track();
        if (this.f7473a != null && (this.f7473a instanceof com.xunmeng.pinduoduo.app_favorite_mall.entity.a.c)) {
            Iterator V = l.V(((com.xunmeng.pinduoduo.app_favorite_mall.entity.a.c) this.f7473a).c());
            while (V.hasNext()) {
                c.a aVar = (c.a) V.next();
                if (aVar != null) {
                    EventTrackSafetyUtils.Builder pageElSn = o.b(this.m.getContext()).pageElSn(2828599);
                    if (this.b == 0) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    pageElSn.appendSafely("is_top", (Object) Integer.valueOf(i)).appendSafely("p_rec", (Object) aVar.e()).appendSafely("publisher_id", aVar.f()).appendSafely("feeds_type", aVar.g()).impr().track();
                }
            }
        }
    }

    private void t() {
        int i;
        EventTrackSafetyUtils.Builder pageElSn = o.b(this.m.getContext()).pageElSn(3566960);
        if (this.b == 0) {
            i = 1;
        } else {
            i = 0;
        }
        pageElSn.appendSafely("is_top", (Object) Integer.valueOf(i)).impr().track();
    }

    public RecommendEntranceViewV3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p = 0.0f;
        this.q = 0.0f;
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.widget.recommend_entrance.AbstractRecommendEntranceView
    protected void c(Context context) {
        LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0247, this);
        this.h = (RecyclerView) findViewById(R.id.pdd_res_0x7f091c8f);
        this.i = new com.xunmeng.pinduoduo.app_favorite_mall.c.d.b(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.widget.recommend_entrance.d

            /* renamed from: a  reason: collision with root package name */
            private final RecommendEntranceViewV3 f7477a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f7477a.g(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7477a = this;
            }
        }, this.h);
        this.j = (TextView) findViewById(R.id.pdd_res_0x7f091689);
        this.k = findViewById(R.id.pdd_res_0x7f091687);
        this.l = findViewById(R.id.pdd_res_0x7f091688);
        this.m = findViewById(R.id.root);
        this.o = (TextView) findViewById(R.id.pdd_res_0x7f0910f7);
        this.n = findViewById(R.id.pdd_res_0x7f091685);
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.widget.recommend_entrance.AbstractRecommendEntranceView
    public void d(v vVar, com.xunmeng.pinduoduo.app_favorite_mall.entity.a.a aVar, int i, boolean z, int i2) {
        super.d(vVar, aVar, i, z, i2);
        com.xunmeng.pinduoduo.app_favorite_mall.entity.a.b bVar = (com.xunmeng.pinduoduo.app_favorite_mall.entity.a.b) aVar;
        if (bVar == null) {
            return;
        }
        this.i.e(bVar, this.b);
        if (vVar != null) {
            l.O(this.j, vVar.a());
        } else {
            l.O(this.j, ImString.getString((int) R.string.app_favorite_mall_update_text));
        }
        l.T(this.m, 0);
        this.o.setVisibility(8);
        l.T(this.n, 0);
        this.h.setVisibility(0);
        int a2 = com.xunmeng.pinduoduo.app_favorite_mall.widget.d.a(aVar, i, z, i2);
        if (a2 != 1) {
            if (a2 != 3) {
                if (a2 != 4) {
                    l.T(this.m, 8);
                    return;
                }
                l.T(this.l, 0);
                l.T(this.k, 8);
                s(false);
                t();
                return;
            }
            l.T(this.l, 8);
            l.T(this.k, 8);
            s(true);
            t();
            return;
        }
        l.T(this.n, 8);
        this.h.setVisibility(8);
        this.o.setVisibility(0);
        if (vVar != null) {
            l.O(this.o, vVar.a());
        } else {
            l.O(this.o, ImString.getString((int) R.string.app_favorite_mall_update_text));
        }
        r();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (Math.abs(motionEvent.getY() - this.q) <= Math.abs(motionEvent.getX() - this.p)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    } else {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    }
                }
            } else {
                this.p = 0.0f;
                this.q = 0.0f;
            }
        } else {
            this.p = motionEvent.getX();
            this.q = motionEvent.getY();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        e(view);
    }
}
