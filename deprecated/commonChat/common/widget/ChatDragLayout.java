package com.xunmeng.pinduoduo.deprecated.commonChat.common.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ChatDragLayout extends FrameLayout {
    private float deltaX;
    private float deltaY;
    private FrameLayout dragLayoutBackground;
    private boolean isAnim;
    private float mRootTranslationX;
    private float mRootTranslationY;
    private float mRootX;
    private float mRootY;
    private float mScale;
    private boolean mTracking;
    private OnDragListener onDragListener;
    private boolean supportDrag;
    private float validDeltaY;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface OnDragListener {
        void dragDown(float f, float f2, float f3);

        void endDrag();

        void onDragging(float f, float f2);

        boolean supportDrag();
    }

    private void setViewDefault(boolean z) {
        if (z && !this.isAnim) {
            this.isAnim = true;
            animate().alpha(1.0f).translationY(0.0f).translationX(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).setListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.deprecated.commonChat.common.widget.ChatDragLayout.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    ChatDragLayout.this.isAnim = false;
                }
            }).start();
            FrameLayout frameLayout = this.dragLayoutBackground;
            if (frameLayout != null) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(frameLayout, AnimationItem.TYPE_ALPHA, this.mScale, 1.0f);
                ofFloat.setDuration(150L);
                ofFloat.start();
                return;
            }
            return;
        }
        setAlpha(1.0f);
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        setScaleX(1.0f);
        setScaleY(1.0f);
        this.mScale = 1.0f;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.onDragListener == null) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            boolean z = true;
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 5 && this.supportDrag && this.mScale < 1.0f) {
                        float translationY = getTranslationY();
                        if (this.mTracking) {
                            this.mTracking = false;
                            if (translationY > 240.0f) {
                                this.onDragListener.dragDown(this.mScale, getTranslationX(), getTranslationY());
                            }
                        }
                        this.onDragListener.endDrag();
                        if (translationY >= 0.0f) {
                            z = false;
                        }
                        setViewDefault(z);
                        this.supportDrag = false;
                    }
                } else if (this.supportDrag && motionEvent.getPointerCount() == 1) {
                    this.deltaX = motionEvent.getRawX() - this.mRootX;
                    float rawY = motionEvent.getRawY() - this.mRootY;
                    this.deltaY = rawY;
                    if (this.mTracking || (rawY > this.validDeltaY && Math.abs(this.deltaX) < Math.abs(this.deltaY) / 2.0f)) {
                        this.mTracking = true;
                        setTranslationY(this.mRootTranslationY + this.deltaY);
                        setTranslationX(this.mRootTranslationX + this.deltaX);
                        float abs = 1.0f - (Math.abs(this.deltaY) / 2400.0f);
                        this.mScale = abs;
                        if (Float.compare(abs, 0.33f) < 0) {
                            this.mScale = 0.33f;
                        }
                        setScaleX(this.mScale);
                        setScaleY(this.mScale);
                        this.onDragListener.onDragging(this.mScale, this.deltaY);
                        return true;
                    }
                } else {
                    this.supportDrag = false;
                }
            } else if (this.supportDrag) {
                float translationY2 = getTranslationY();
                if (this.mTracking) {
                    this.mTracking = false;
                    if (translationY2 > 240.0f) {
                        this.onDragListener.dragDown(this.mScale, getTranslationX(), getTranslationY());
                    }
                }
                this.onDragListener.endDrag();
                if (translationY2 >= 0.0f) {
                    z = false;
                }
                setViewDefault(z);
            }
        } else {
            this.mRootX = motionEvent.getRawX();
            this.mRootY = motionEvent.getRawY();
            this.mRootTranslationX = getTranslationX();
            this.mRootTranslationY = getTranslationY();
            this.supportDrag = this.onDragListener.supportDrag();
        }
        return false;
    }

    public ChatDragLayout(Context context) {
        super(context);
        init(context);
    }

    public ChatDragLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public ChatDragLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    private void init(Context context) {
        this.validDeltaY = ViewConfiguration.get(context).getScaledTouchSlop() * 2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        boolean z = true;
        if (actionMasked != 1) {
            if (actionMasked == 2 && this.supportDrag) {
                this.deltaX = motionEvent.getRawX() - this.mRootX;
                float rawY = motionEvent.getRawY() - this.mRootY;
                this.deltaY = rawY;
                if (this.mTracking || (rawY > this.validDeltaY && Math.abs(this.deltaX) < Math.abs(this.deltaY) / 2.0f)) {
                    this.mTracking = true;
                    setTranslationY(this.mRootTranslationY + this.deltaY);
                    setTranslationX(this.mRootTranslationX + this.deltaX);
                    float abs = 1.0f - (Math.abs(this.deltaY) / 2400.0f);
                    this.mScale = abs;
                    if (Float.compare(abs, 0.33f) < 0) {
                        this.mScale = 0.33f;
                    }
                    setScaleX(this.mScale);
                    setScaleY(this.mScale);
                    this.onDragListener.onDragging(this.mScale, this.deltaY);
                }
            }
        } else if (this.supportDrag) {
            float translationY = getTranslationY();
            if (this.mTracking) {
                this.mTracking = false;
                if (translationY > 240.0f) {
                    this.onDragListener.dragDown(this.mScale, getTranslationX(), getTranslationY());
                }
            }
            this.onDragListener.endDrag();
            if (translationY >= 0.0f) {
                z = false;
            }
            setViewDefault(z);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setDragLayoutBackground(FrameLayout frameLayout) {
        this.dragLayoutBackground = frameLayout;
    }

    public void setOnDragListener(OnDragListener onDragListener) {
        this.onDragListener = onDragListener;
    }

    public FrameLayout getDragLayoutBackground() {
        return this.dragLayoutBackground;
    }
}
