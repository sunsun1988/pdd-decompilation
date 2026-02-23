package com.xunmeng.pinduoduo.chat.biz.emotion.view.panel;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EmotionTabLayout extends LinearLayout {
    private static final int h = ScreenUtil.dip2px(10.0f);
    private static final int i = ScreenUtil.dip2px(10.0f);
    private static final int j = ScreenUtil.dip2px(44.0f);
    private static final int k = ScreenUtil.dip2px(44.0f);
    private static final int l = ScreenUtil.dip2px(12.0f);
    private static final int m = ScreenUtil.dip2px(4.0f);
    private static final int n = ScreenUtil.dip2px(8.0f);
    private static final int o = ScreenUtil.dip2px(8.0f);
    private int d;
    private int e;
    private int f;
    private a g;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a(int i);
    }

    public EmotionTabLayout(Context context) {
        this(context, null);
    }

    public EmotionTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(int i2, int i3) {
        this.d = i2;
        this.e = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view) {
        a aVar = this.g;
        if (aVar != null) {
            aVar.a(p.b((Integer) view.getTag(R.id.pdd_res_0x7f09161e)));
        }
    }

    public EmotionTabLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f = -1;
        setOrientation(0);
    }

    public void b(List<com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a> list) {
        removeAllViews();
        setBackgroundColor(this.d);
        setPadding(l, 0, m, n);
        for (int i2 = 0; i2 < l.u(list); i2++) {
            ImageView imageView = new ImageView(getContext());
            int i3 = h;
            int i4 = i;
            imageView.setPadding(i3, i4, i3, i4);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(k, j);
            marginLayoutParams.setMargins(0, 0, o, 0);
            imageView.setTag(R.id.pdd_res_0x7f09161e, Integer.valueOf(i2));
            imageView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.view.panel.b

                /* renamed from: a  reason: collision with root package name */
                private final EmotionTabLayout f9184a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f9184a.c(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9184a = this;
                }
            });
            GlideUtils.with(getContext()).load(((com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a) l.y(list, i2)).c()).dontAnimate().into(imageView);
            addView(imageView, marginLayoutParams);
        }
    }

    public void setSelected(int i2) {
        View childAt;
        if (i2 < getChildCount() && i2 >= 0) {
            int i3 = this.f;
            if (i3 >= 0 && i3 < getChildCount() && (childAt = getChildAt(this.f)) != null) {
                childAt.setBackgroundColor(0);
            }
            View childAt2 = getChildAt(i2);
            if (childAt2 != null) {
                v.e(childAt2, this.e, ScreenUtil.dip2px(6.0f));
            }
            this.f = i2;
        }
    }

    public void setItemClickListener(a aVar) {
        this.g = aVar;
    }
}
