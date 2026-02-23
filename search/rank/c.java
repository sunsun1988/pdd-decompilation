package com.xunmeng.pinduoduo.search.rank;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.search.r.af;
import com.xunmeng.pinduoduo.search.s.j;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class c extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.search.rank.a.a f20378a;
    public final ImpressionTracker b;
    public final BaseFragment c;
    private final TextView e;
    private final TextView f;
    private final TextView g;
    private final RecyclerView h;
    private final View i;
    private final d j;
    private final View.OnClickListener k;

    private void l(String str) {
        if (str != null && !str.isEmpty()) {
            l.T(this.i, 0);
            this.e.setVisibility(0);
            l.O(this.e, str);
            return;
        }
        l.T(this.i, 8);
        this.e.setVisibility(8);
    }

    private void m(String str) {
        if (str != null && !str.isEmpty()) {
            this.g.setVisibility(0);
            l.O(this.g, str);
            this.g.getPaint().setShader(new LinearGradient(0.0f, 0.0f, this.g.getPaint().getTextSize() * l.t(this.g.getText()), 0.0f, new int[]{h.a("#FF3247"), h.a("#FF6E22")}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            this.g.invalidate();
            return;
        }
        this.g.setVisibility(8);
    }

    public void d(com.xunmeng.pinduoduo.search.rank.a.a aVar) {
        int m;
        this.f20378a = aVar;
        if (aVar == null) {
            l.T(this.itemView, 8);
            return;
        }
        l.T(this.itemView, 0);
        String b = aVar.b();
        String c = aVar.c();
        if (b != null && !b.isEmpty()) {
            this.f.setVisibility(0);
            if (c == null) {
                m = 0;
            } else {
                m = l.m(c);
            }
            TextView textView = this.f;
            if (l.m(b) > m) {
                b = i.b(b, 0, l.m(b) - m);
            }
            l.O(textView, b);
        } else {
            this.f.setVisibility(8);
        }
        m(c);
        l(aVar.d());
        List<com.xunmeng.pinduoduo.search.rank.a.b> f = aVar.f();
        if (f != null && !f.isEmpty()) {
            this.h.setVisibility(0);
            this.j.b(f, this.k);
            return;
        }
        this.h.setVisibility(8);
    }

    public c(View view, BaseFragment baseFragment) {
        super(view);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.search.rank.c.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (c.this.f20378a != null) {
                    af.f(c.this.c).pageElSn(8450728).appendSafely("list_idx", (Object) Integer.valueOf(c.this.getAdapterPosition())).appendSafely("list_name", c.this.f20378a.b()).appendSafely("list_url", c.this.f20378a.e()).appendSafely("i_rec", (Object) c.this.f20378a.a()).click().track();
                    Context context = c.this.itemView.getContext();
                    if (context instanceof FragmentActivity) {
                        ((SuggestBackVisibleKeyBoardViewModel) ViewModelProviders.of((FragmentActivity) context).get(SuggestBackVisibleKeyBoardViewModel.class)).b(true);
                    }
                    j.c(context, RouterService.getInstance().url2ForwardProps(c.this.f20378a.e()), null);
                }
            }
        };
        this.k = onClickListener;
        this.c = baseFragment;
        View findViewById = view.findViewById(R.id.pdd_res_0x7f0903e7);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-402920482, -133134, -1, -1});
        gradientDrawable.setCornerRadius(ScreenUtil.dip2px(8.0f));
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(ScreenUtil.dip2px(1.0f), 16777215);
        gradientDrawable.setGradientType(0);
        findViewById.setBackgroundDrawable(gradientDrawable);
        GlideUtils.with(view.getContext()).load("https://im-emoticon.pinduoduo.com/emotion_pack/duoduoji01/pic_search/ /89b6304f-2d47-4fa3-bea0-e8af73fae94a.png.slim.png").into((ImageView) view.findViewById(R.id.pdd_res_0x7f0912db));
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f0912e2);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f0912e3);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f0912da);
        this.i = view.findViewById(R.id.pdd_res_0x7f09165d);
        view.findViewById(R.id.pdd_res_0x7f0902c5).setOnClickListener(onClickListener);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f090818);
        this.h = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 0, false));
        recyclerView.setHasFixedSize(true);
        d dVar = new d(baseFragment);
        this.j = dVar;
        recyclerView.setAdapter(dVar);
        this.b = new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView, dVar, dVar));
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.xunmeng.pinduoduo.search.rank.c.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view2) {
                if (!c.this.b.isStarted()) {
                    c.this.b.startTracking();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view2) {
                c.this.b.stopTracking();
            }
        });
    }
}
