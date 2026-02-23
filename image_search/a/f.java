package com.xunmeng.pinduoduo.image_search.a;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleFrameLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.image_search.entity.g;
import com.xunmeng.pinduoduo.util.aa;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f extends RecyclerView.Adapter<com.xunmeng.pinduoduo.image_search.d.e> implements View.OnClickListener, View.OnTouchListener {
    private List<com.xunmeng.pinduoduo.image_search.entity.g> f;
    private com.xunmeng.pinduoduo.app_search_common.d.g g;
    private final float h;
    private float i;
    private List<Float> j;
    private TextPaint k;

    private boolean m(g.a aVar) {
        if (aVar == null) {
            return false;
        }
        return (TextUtils.isEmpty(aVar.f16428a) && TextUtils.isEmpty(aVar.b)) ? false : true;
    }

    private void l(List<com.xunmeng.pinduoduo.image_search.entity.g> list) {
        String c;
        List<Float> list2 = this.j;
        if (list2 == null) {
            this.j = new ArrayList();
        } else {
            list2.clear();
        }
        if (this.k == null) {
            TextPaint textPaint = new TextPaint();
            this.k = textPaint;
            textPaint.setTextSize(com.xunmeng.pinduoduo.app_search_common.g.g.M);
        }
        int i = com.xunmeng.pinduoduo.app_search_common.g.g.i * 2;
        int i2 = 0;
        for (int i3 = 0; i3 < l.u(list); i3++) {
            com.xunmeng.pinduoduo.image_search.entity.g gVar = (com.xunmeng.pinduoduo.image_search.entity.g) l.y(list, i3);
            if (gVar.isSelected()) {
                c = gVar.a();
            } else {
                c = gVar.c();
            }
            float measureText = this.k.measureText(c);
            if (m(gVar.j())) {
                measureText += com.xunmeng.pinduoduo.app_search_common.g.g.b + com.xunmeng.pinduoduo.app_search_common.g.g.N;
            }
            float f = measureText + i;
            i2 = (int) (i2 + f);
            this.j.add(Float.valueOf(f));
        }
        float f2 = i2;
        float f3 = this.i;
        if (f2 < f3) {
            float u = (f3 - f2) / l.u(list);
            for (int i4 = 0; i4 < l.u(this.j); i4++) {
                List<Float> list3 = this.j;
                list3.set(i4, Float.valueOf(p.d((Float) l.y(list3, i4)) + u));
            }
        }
    }

    public void a(List<com.xunmeng.pinduoduo.image_search.entity.g> list) {
        this.f = list;
        this.i = this.h - ((l.u(list) + 1) * com.xunmeng.pinduoduo.app_search_common.g.g.j);
        l(list);
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: c */
    public void onBindViewHolder(com.xunmeng.pinduoduo.image_search.d.e eVar, int i) {
        com.xunmeng.pinduoduo.image_search.entity.g gVar;
        String c;
        List<com.xunmeng.pinduoduo.image_search.entity.g> list = this.f;
        if (list != null && l.u(list) != 0 && (gVar = (com.xunmeng.pinduoduo.image_search.entity.g) l.y(this.f, i)) != null) {
            boolean isSelected = gVar.isSelected();
            List<Float> list2 = this.j;
            if (list2 != null && i >= 0 && i < l.u(list2)) {
                eVar.itemView.getLayoutParams().width = (int) p.d((Float) l.y(this.j, i));
            }
            eVar.itemView.setTag(Integer.valueOf(i));
            eVar.itemView.setTag(R.id.pdd_res_0x7f090239, gVar);
            if (isSelected) {
                c = gVar.a();
            } else {
                c = gVar.c();
            }
            eVar.a(c, isSelected);
            n(eVar.b(), gVar, isSelected);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<com.xunmeng.pinduoduo.image_search.entity.g> list = this.f;
        if (list != null) {
            return l.u(list);
        }
        return 0;
    }

    public f(Context context) {
        this.h = ScreenUtil.getDisplayWidth(context);
    }

    private void n(final TextView textView, com.xunmeng.pinduoduo.image_search.entity.g gVar, boolean z) {
        g.a j = gVar.j();
        if (j == null) {
            textView.setCompoundDrawables(null, null, null, null);
            return;
        }
        String str = j.b;
        String str2 = j.f16428a;
        GlideUtils.Builder with = GlideUtils.with(textView.getContext());
        if (!z) {
            str = str2;
        }
        with.load(str).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.image_search.a.f.1
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z2) {
                textView.setCompoundDrawables(null, null, null, null);
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z2, boolean z3) {
                if (obj instanceof Drawable) {
                    Drawable drawable = (Drawable) obj;
                    drawable.setBounds(0, 0, com.xunmeng.pinduoduo.app_search_common.g.g.N, com.xunmeng.pinduoduo.app_search_common.g.g.N);
                    textView.setCompoundDrawables(drawable, null, null, null);
                    textView.setCompoundDrawablePadding(com.xunmeng.pinduoduo.app_search_common.g.g.b);
                }
                return false;
            }
        }).into(new EmptyTarget());
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: b */
    public com.xunmeng.pinduoduo.image_search.d.e onCreateViewHolder(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        FlexibleFrameLayout flexibleFrameLayout = new FlexibleFrameLayout(context);
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(ScreenUtil.dip2px(100.0f), com.xunmeng.pinduoduo.app_search_common.g.g.S);
        layoutParams.leftMargin = com.xunmeng.pinduoduo.app_search_common.g.g.h;
        layoutParams.rightMargin = com.xunmeng.pinduoduo.app_search_common.g.g.h;
        layoutParams.topMargin = com.xunmeng.pinduoduo.app_search_common.g.g.i;
        layoutParams.bottomMargin = com.xunmeng.pinduoduo.app_search_common.g.g.i;
        flexibleFrameLayout.getRender().ai(com.xunmeng.pinduoduo.app_search_common.g.g.N);
        flexibleFrameLayout.setLayoutParams(layoutParams);
        flexibleFrameLayout.setPadding(com.xunmeng.pinduoduo.app_search_common.g.g.i, 0, com.xunmeng.pinduoduo.app_search_common.g.g.i, 0);
        FlexibleTextView flexibleTextView = new FlexibleTextView(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        flexibleTextView.setTextSize(1, 13.0f);
        flexibleTextView.setGravity(17);
        flexibleTextView.setMaxLines(1);
        flexibleTextView.setEllipsize(TextUtils.TruncateAt.END);
        flexibleTextView.setIncludeFontPadding(false);
        flexibleTextView.setLayoutParams(layoutParams2);
        flexibleFrameLayout.setOnTouchListener(this);
        flexibleFrameLayout.setOnClickListener(this);
        flexibleFrameLayout.addView(flexibleTextView);
        return new com.xunmeng.pinduoduo.image_search.d.e(flexibleFrameLayout, flexibleTextView);
    }

    public void d(View view, com.xunmeng.pinduoduo.image_search.entity.g gVar) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z = !gVar.isSelected();
        if (view instanceof FlexibleFrameLayout) {
            FlexibleFrameLayout flexibleFrameLayout = (FlexibleFrameLayout) view;
            com.xunmeng.pinduoduo.amui.flexibleview.a.a render = flexibleFrameLayout.getRender();
            if (z) {
                i = -264972;
            } else {
                i = -460552;
            }
            render.T(i);
            if (z) {
                i2 = -201236;
            } else {
                i2 = -1315861;
            }
            render.V(i2);
            if (flexibleFrameLayout.getChildCount() > 0) {
                View childAt = flexibleFrameLayout.getChildAt(0);
                if (childAt instanceof FlexibleTextView) {
                    com.xunmeng.pinduoduo.amui.flexibleview.a.b render2 = ((FlexibleTextView) childAt).getRender();
                    int i5 = -2085340;
                    if (z) {
                        i3 = -2085340;
                    } else {
                        i3 = -13092549;
                    }
                    render2.aI(i3);
                    if (z) {
                        i4 = -3858924;
                    } else {
                        i4 = -10987173;
                    }
                    render2.aJ(i4);
                    if (!z) {
                        i5 = -13092549;
                    }
                    render2.aK(i5);
                    n((TextView) childAt, gVar, z);
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.xunmeng.pinduoduo.app_search_common.d.g gVar;
        if (!aa.a()) {
            Object tag = view.getTag();
            if ((tag instanceof Integer) && (gVar = this.g) != null) {
                gVar.a(p.b((Integer) tag));
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 1) {
            Object tag = view.getTag(R.id.pdd_res_0x7f090239);
            if (tag instanceof com.xunmeng.pinduoduo.image_search.entity.g) {
                d(view, (com.xunmeng.pinduoduo.image_search.entity.g) tag);
                return false;
            }
            return false;
        }
        return false;
    }

    public void e(com.xunmeng.pinduoduo.app_search_common.d.g gVar) {
        this.g = gVar;
    }
}
