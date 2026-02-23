package com.xunmeng.pinduoduo.timeline.redenvelope.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.timeline.redenvelope.view.QuickCommentLayout;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class QuickCommentLayout extends LinearLayout {
    private BounceScrollView e;
    private LinearLayout f;
    private a g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private List<String> n;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(String str);
    }

    public QuickCommentLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(List<String> list) {
        b(list, false);
    }

    private void r() {
        BounceScrollView bounceScrollView = this.e;
        if (bounceScrollView != null) {
            bounceScrollView.scrollTo(0, 0);
        }
    }

    public View getFirstView() {
        if (this.f.getChildCount() > 0) {
            return this.f.getChildAt(0);
        }
        return null;
    }

    public View getLastView() {
        if (this.f.getChildCount() > 0) {
            LinearLayout linearLayout = this.f;
            return linearLayout.getChildAt(linearLayout.getChildCount() - 1);
        }
        return null;
    }

    public QuickCommentLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = new ArrayList();
        o(context, attributeSet, i);
        p(context);
    }

    private void o(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.ck, i, 0);
        this.m = obtainStyledAttributes.getResourceId(1, 0);
        this.h = obtainStyledAttributes.getDimensionPixelSize(3, 0);
        this.i = obtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.j = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.k = obtainStyledAttributes.getDimensionPixelSize(5, 0);
        this.l = obtainStyledAttributes.getDimensionPixelSize(2, ScreenUtil.dip2px(6.0f));
        obtainStyledAttributes.recycle();
        if (this.m == 0) {
            this.m = R.layout.pdd_res_0x7f0c06db;
        }
    }

    private void p(Context context) {
        q(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0693, this));
    }

    private void q(View view) {
        this.e = (BounceScrollView) view.findViewById(R.id.pdd_res_0x7f090779);
        this.f = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f7f);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.getPaint().setColor(0);
        shapeDrawable.setIntrinsicWidth(this.l);
        this.f.setShowDividers(2);
        this.f.setDividerDrawable(shapeDrawable);
    }

    public void b(List<String> list, boolean z) {
        if (!x.a(getContext())) {
            return;
        }
        if (z) {
            r();
        }
        this.f.setPadding(this.h, 0, this.i, 0);
        if (this.n.equals(list)) {
            return;
        }
        this.n.clear();
        this.f.removeAllViews();
        if (list != null && l.u(list) > 0) {
            this.n.addAll(list);
            setVisibility(0);
            for (int i = 0; i < l.u(list); i++) {
                final String str = (String) l.y(list, i);
                TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(this.m, (ViewGroup) this.f, false);
                if (i == 0 && this.j > 0) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).setMargins(this.j, 0, 0, 0);
                } else if (l.u(list) - 1 == i && this.k > 0) {
                    ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).setMargins(0, 0, this.k, 0);
                }
                g.a(str).c().q(textView);
                textView.setOnClickListener(new View.OnClickListener(this, str) { // from class: com.xunmeng.pinduoduo.timeline.redenvelope.view.c

                    /* renamed from: a  reason: collision with root package name */
                    private final QuickCommentLayout f24477a;
                    private final String b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f24477a.c(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24477a = this;
                        this.b = str;
                    }
                });
                this.f.addView(textView);
            }
            return;
        }
        setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(final String str, View view) {
        if (aa.a()) {
            return;
        }
        f.c(this.g).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(str) { // from class: com.xunmeng.pinduoduo.timeline.redenvelope.view.d
            private final String b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((QuickCommentLayout.a) obj).a(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = str;
            }
        });
    }

    public void setItemRes(int i) {
        this.m = i;
    }

    public void setTagClickListener(a aVar) {
        this.g = aVar;
    }
}
