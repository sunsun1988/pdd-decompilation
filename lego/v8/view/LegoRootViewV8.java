package com.xunmeng.pinduoduo.lego.v8.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.lego.v8.core.al;
import com.xunmeng.pinduoduo.lego.v8.core.x;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.view.yoga.YogaFlexLayout;
import com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LegoRootViewV8 extends YogaLayoutV8 {
    private x d;
    private h e;

    public LegoRootViewV8(Context context) {
        this(context, null);
    }

    public LegoRootViewV8(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void b(Node node) {
        c(this.d.d(node));
    }

    public void c(com.xunmeng.pinduoduo.lego.v8.component.a aVar) {
        if (aVar instanceof com.xunmeng.pinduoduo.lego.v8.component.f) {
            setClipChildren(false);
        }
        if (aVar != null) {
            View view = aVar.getView();
            if (view.getParent() == null) {
                if (getChildCount() != 0) {
                    removeAllViews();
                }
                YogaFlexLayout.a cacheLayoutParams = aVar.getCacheLayoutParams();
                f(cacheLayoutParams);
                addView(view, cacheLayoutParams);
                return;
            }
            requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8, com.xunmeng.pinduoduo.lego.v8.view.yoga.YogaFlexLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.ab) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams instanceof YogaFlexLayout.a) {
                        YogaFlexLayout.a aVar = (YogaFlexLayout.a) layoutParams;
                        int intValue = aVar.f16982a.get(49, Float.valueOf(0.0f)).intValue();
                        int intValue2 = aVar.f16982a.get(52, Float.valueOf(0.0f)).intValue();
                        childAt.layout(intValue, intValue2, childAt.getMeasuredWidth() + intValue, childAt.getMeasuredHeight() + intValue2);
                    }
                }
            }
            return;
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.ab) {
            int childCount = getChildCount();
            measureChildren(i, i2);
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt.getVisibility() != 8) {
                    YogaFlexLayout.a aVar = (YogaFlexLayout.a) childAt.getLayoutParams();
                    i3 = Math.max(i3, aVar.f16982a.get(49, Float.valueOf(0.0f)).intValue() + childAt.getMeasuredWidth());
                    i4 = Math.max(i4, aVar.f16982a.get(52, Float.valueOf(0.0f)).intValue() + childAt.getMeasuredHeight());
                }
            }
            setMeasuredDimension(resolveSizeAndState(Math.max(i3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, 0), resolveSizeAndState(Math.max(i4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, 0));
            return;
        }
        super.onMeasure(i, i2);
    }

    public void setLegoContext(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        this.d.b(cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8
    public com.facebook.yoga.i v() {
        if (this.ab) {
            return new com.xunmeng.pinduoduo.lego.v8.yoga.a();
        }
        return super.v();
    }

    public LegoRootViewV8(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        al alVar = new al();
        this.d = alVar;
        alVar.a(com.xunmeng.pinduoduo.lego.v8.core.c.cS(context).b());
    }

    private LegoRootViewV8(Context context, AttributeSet attributeSet, int i, com.xunmeng.pinduoduo.lego.v8.core.c cVar, boolean z) {
        super(context, attributeSet, i, z);
        al alVar = new al();
        this.d = alVar;
        alVar.a(cVar);
    }

    public static LegoRootViewV8 a(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        return new LegoRootViewV8(cVar.bI(), null, 0, cVar, cVar.cU());
    }

    private void f(YogaFlexLayout.a aVar) {
        if (!aVar.g()) {
            aVar.e(55, "100%");
        }
        if (!aVar.h()) {
            aVar.e(20, "100%");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h hVar = this.e;
        if (hVar != null) {
            hVar.a(this);
        }
    }

    public x getLegoManager() {
        return this.d;
    }
}
