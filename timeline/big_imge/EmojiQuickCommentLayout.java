package com.xunmeng.pinduoduo.timeline.big_imge;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.timeline.big_imge.EmojiQuickCommentLayout;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class EmojiQuickCommentLayout extends LinearLayout {
    private LinearLayout e;
    private a f;
    private int g;
    private int h;
    private int i;
    private int j;
    private List<String> k;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(String str, int i);
    }

    public EmojiQuickCommentLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(final String str, final TextView textView, View view) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(str, textView) { // from class: com.xunmeng.pinduoduo.timeline.big_imge.c
            private final String b;
            private final TextView c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((EmojiQuickCommentLayout.a) obj).a(this.b, p.b((Integer) this.c.getTag()));
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = str;
                this.c = textView;
            }
        });
    }

    public EmojiQuickCommentLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.k = new ArrayList();
        l(context, attributeSet, i);
        m(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean b(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    view.setAlpha(1.0f);
                    return false;
                }
                return false;
            }
            view.setAlpha(1.0f);
            return false;
        }
        view.setAlpha(0.5f);
        return false;
    }

    private void l(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.aC, i, 0);
        this.j = obtainStyledAttributes.getResourceId(0, 0);
        this.g = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.h = obtainStyledAttributes.getDimensionPixelSize(3, 0);
        this.i = obtainStyledAttributes.getDimensionPixelSize(1, ScreenUtil.dip2px(6.0f));
        obtainStyledAttributes.recycle();
        if (this.j == 0) {
            this.j = R.layout.pdd_res_0x7f0c063c;
        }
    }

    private void m(Context context) {
        n(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0686, this));
    }

    private void n(View view) {
        this.e = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e3f);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.getPaint().setColor(0);
        shapeDrawable.setIntrinsicWidth(this.i);
        this.e.setShowDividers(2);
        this.e.setDividerDrawable(shapeDrawable);
    }

    public void a(List<String> list) {
        if (!x.a(getContext())) {
            return;
        }
        this.e.setPadding(this.g, 0, this.h, 0);
        if (this.k.equals(list)) {
            return;
        }
        this.k.clear();
        this.e.removeAllViews();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            this.k.addAll(list);
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
                final String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                final TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(this.j, (ViewGroup) this.e, false);
                com.xunmeng.pinduoduo.rich.g.a(str).a(com.xunmeng.pinduoduo.rich.d.m().q(28)).q(textView);
                textView.setOnClickListener(new View.OnClickListener(this, str, textView) { // from class: com.xunmeng.pinduoduo.timeline.big_imge.a

                    /* renamed from: a  reason: collision with root package name */
                    private final EmojiQuickCommentLayout f23011a;
                    private final String b;
                    private final TextView c;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f23011a.c(this.b, this.c, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f23011a = this;
                        this.b = str;
                        this.c = textView;
                    }
                });
                textView.setOnTouchListener(b.f23012a);
                textView.setTag(Integer.valueOf(i));
                this.e.addView(textView);
            }
            return;
        }
        setVisibility(8);
    }

    public void setEmojiClickListener(a aVar) {
        this.f = aVar;
    }
}
