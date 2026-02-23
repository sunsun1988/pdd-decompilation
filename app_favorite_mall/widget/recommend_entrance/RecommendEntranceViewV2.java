package com.xunmeng.pinduoduo.app_favorite_mall.widget.recommend_entrance;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.a.c;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.v;
import com.xunmeng.pinduoduo.app_favorite_mall.f.o;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.Iterator;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RecommendEntranceViewV2 extends AbstractRecommendEntranceView {
    private RecyclerView j;
    private View k;
    private TextView l;
    private View m;
    private View n;
    private View o;
    private View p;
    private View q;
    private TextView r;
    private View s;
    private com.xunmeng.pinduoduo.app_favorite_mall.c.d.d t;
    private ImageView u;

    private void v() {
        o.b(this.o.getContext()).pageElSn(3311109).impr().track();
    }

    private void w(boolean z) {
        int i;
        o.b(this.o.getContext()).pageElSn(2828600).appendSafely("is_top", (Object) Integer.valueOf(z ? 1 : 0)).impr().track();
        if (this.f7473a != null && (this.f7473a instanceof com.xunmeng.pinduoduo.app_favorite_mall.entity.a.c)) {
            Iterator V = l.V(((com.xunmeng.pinduoduo.app_favorite_mall.entity.a.c) this.f7473a).c());
            while (V.hasNext()) {
                c.a aVar = (c.a) V.next();
                if (aVar != null) {
                    EventTrackSafetyUtils.Builder pageElSn = o.b(this.o.getContext()).pageElSn(2828599);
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

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.widget.recommend_entrance.AbstractRecommendEntranceView
    protected void c(Context context) {
        LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c024c, this);
        this.j = (RecyclerView) findViewById(R.id.pdd_res_0x7f091c8f);
        this.t = new com.xunmeng.pinduoduo.app_favorite_mall.c.d.d(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.widget.recommend_entrance.a

            /* renamed from: a  reason: collision with root package name */
            private final RecommendEntranceViewV2 f7474a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f7474a.i(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7474a = this;
            }
        }, this.j);
        View findViewById = findViewById(R.id.pdd_res_0x7f09107d);
        this.k = findViewById;
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.widget.recommend_entrance.b

            /* renamed from: a  reason: collision with root package name */
            private final RecommendEntranceViewV2 f7475a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f7475a.h(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7475a = this;
            }
        });
        this.l = (TextView) findViewById(R.id.pdd_res_0x7f091689);
        this.m = findViewById(R.id.pdd_res_0x7f091687);
        this.n = findViewById(R.id.pdd_res_0x7f091688);
        this.o = findViewById(R.id.root);
        View findViewById2 = findViewById(R.id.pdd_res_0x7f091686);
        this.s = findViewById2;
        findViewById2.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.widget.recommend_entrance.c

            /* renamed from: a  reason: collision with root package name */
            private final RecommendEntranceViewV2 f7476a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f7476a.g(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7476a = this;
            }
        });
        this.p = findViewById(R.id.pdd_res_0x7f090344);
        this.r = (TextView) findViewById(R.id.pdd_res_0x7f0910f7);
        this.q = findViewById(R.id.pdd_res_0x7f091685);
        this.u = (ImageView) findViewById(R.id.pdd_res_0x7f090944);
    }

    @Override // com.xunmeng.pinduoduo.app_favorite_mall.widget.recommend_entrance.AbstractRecommendEntranceView
    public void d(v vVar, com.xunmeng.pinduoduo.app_favorite_mall.entity.a.a aVar, int i, boolean z, int i2) {
        super.d(vVar, aVar, i, z, i2);
        int a2 = com.xunmeng.pinduoduo.app_favorite_mall.widget.d.a(aVar, i, z, i2);
        this.t.bindData((com.xunmeng.pinduoduo.app_favorite_mall.entity.a.c) aVar);
        l.O(this.l, vVar.a());
        l.T(this.o, 0);
        this.r.setVisibility(8);
        l.T(this.q, 0);
        this.j.setVisibility(0);
        l.U(this.u, 8);
        if (a2 != 1) {
            if (a2 != 3) {
                if (a2 != 4) {
                    l.T(this.o, 8);
                    return;
                }
                l.T(this.n, 0);
                l.T(this.m, 0);
                w(false);
                return;
            }
            l.T(this.n, 8);
            l.T(this.m, 8);
            w(true);
            return;
        }
        l.T(this.q, 8);
        this.j.setVisibility(8);
        this.r.setVisibility(0);
        l.O(this.r, vVar.a());
        if (!TextUtils.isEmpty(vVar.b())) {
            l.U(this.u, 0);
            GlideUtils.with(getContext()).load(vVar.b()).into(this.u);
        } else {
            l.U(this.u, 8);
        }
        v();
    }

    public RecommendEntranceViewV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public RecommendEntranceViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RecommendEntranceViewV2(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(View view) {
        e(view);
    }
}
