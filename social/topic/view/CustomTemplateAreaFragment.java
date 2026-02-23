package com.xunmeng.pinduoduo.social.topic.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleFrameLayout;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class CustomTemplateAreaFragment extends FlexibleFrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private boolean f22686a;
    private a b;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(View view);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 1) {
            if (this.f22686a) {
                a aVar = this.b;
                if (aVar != null) {
                    aVar.a(this);
                }
                return true;
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public CustomTemplateAreaFragment(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setOnInterceptListener(a aVar) {
        this.b = aVar;
    }

    public void setRelay(boolean z) {
        this.f22686a = z;
    }

    public CustomTemplateAreaFragment(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
