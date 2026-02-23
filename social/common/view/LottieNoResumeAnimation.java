package com.xunmeng.pinduoduo.social.common.view;

import android.content.Context;
import android.util.AttributeSet;
import com.airbnb.lottie.LottieAnimationView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LottieNoResumeAnimation extends LottieAnimationView {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        if (isAnimating()) {
            setFrame((int) getMaxFrame());
            cancelAnimation();
        }
        super.onDetachedFromWindow();
    }

    public LottieNoResumeAnimation(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public LottieNoResumeAnimation(Context context) {
        super(context);
    }

    public LottieNoResumeAnimation(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
