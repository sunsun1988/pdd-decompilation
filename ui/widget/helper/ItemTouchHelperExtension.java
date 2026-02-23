package com.xunmeng.pinduoduo.ui.widget.helper;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.support.v4.view.d;
import android.support.v4.view.j;
import android.support.v4.view.t;
import android.support.v4.view.u;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.a.b;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchUIUtilImpl;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ItemTouchHelperExtension extends RecyclerView.ItemDecoration implements RecyclerView.g {
    private static final boolean DEBUG = false;
    Callback mCallback;
    private List<Integer> mDistances;
    private long mDragScrollStartTimeInMs;
    float mDx;
    float mDy;
    private d mGestureDetector;
    float mInitialTouchX;
    float mInitialTouchY;
    float mMaxSwipeVelocity;
    private RecyclerView mRecyclerView;
    int mSelectedFlags;
    float mSelectedStartX;
    float mSelectedStartY;
    private int mSlop;
    private List<RecyclerView.ViewHolder> mSwapTargets;
    float mSwipeEscapeVelocity;
    private Rect mTmpRect;
    private VelocityTracker mVelocityTracker;
    final List<View> mPendingCleanup = new ArrayList();
    private final float[] mTmpPosition = new float[2];
    RecyclerView.ViewHolder mSelected = null;
    RecyclerView.ViewHolder mPreOpened = null;
    RecyclerView.ViewHolder mNowOpening = null;
    int mActivePointerId = -1;
    int mActionState = 0;
    List<RecoverAnimation> mRecoverAnimations = new ArrayList();
    private final Runnable mScrollRunnable = new Runnable() { // from class: com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.1
        @Override // java.lang.Runnable
        public void run() {
            if (ItemTouchHelperExtension.this.mSelected != null && ItemTouchHelperExtension.this.scrollIfNecessary()) {
                if (ItemTouchHelperExtension.this.mSelected != null) {
                    ItemTouchHelperExtension itemTouchHelperExtension = ItemTouchHelperExtension.this;
                    itemTouchHelperExtension.moveIfNecessary(itemTouchHelperExtension.mSelected);
                }
                ItemTouchHelperExtension.this.mRecyclerView.removeCallbacks(ItemTouchHelperExtension.this.mScrollRunnable);
                u.m(ItemTouchHelperExtension.this.mRecyclerView, this);
            }
        }
    };
    private RecyclerView.c mChildDrawingOrderCallback = null;
    private View mOverdrawChild = null;
    private int mOverdrawChildPosition = -1;
    private final RecyclerView.i mOnItemTouchListener = new RecyclerView.i() { // from class: com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.2
        boolean mClick = false;
        float mLastX = 0.0f;
        boolean mIsClickRemove = false;

        @Override // android.support.v7.widget.RecyclerView.i
        public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            boolean z;
            int c;
            ItemTouchHelperExtension.this.mGestureDetector.a(motionEvent);
            int a2 = j.a(motionEvent);
            if (a2 == 0) {
                ItemTouchHelperExtension.this.mActivePointerId = j.d(motionEvent, 0);
                ItemTouchHelperExtension.this.mInitialTouchX = motionEvent.getX();
                ItemTouchHelperExtension.this.mInitialTouchY = motionEvent.getY();
                this.mClick = true;
                this.mIsClickRemove = false;
                this.mLastX = motionEvent.getX();
                ItemTouchHelperExtension.this.obtainVelocityTracker();
                if (ItemTouchHelperExtension.this.mSelected == null) {
                    RecoverAnimation findAnimation = ItemTouchHelperExtension.this.findAnimation(motionEvent);
                    if (findAnimation != null) {
                        ItemTouchHelperExtension.this.mInitialTouchX -= findAnimation.mX;
                        ItemTouchHelperExtension.this.mInitialTouchY -= findAnimation.mY;
                        ItemTouchHelperExtension.this.endRecoverAnimation(findAnimation.mViewHolder, true);
                        if (ItemTouchHelperExtension.this.mPendingCleanup.remove(findAnimation.mViewHolder.itemView)) {
                            ItemTouchHelperExtension.this.mCallback.clearView(ItemTouchHelperExtension.this.mRecyclerView, findAnimation.mViewHolder);
                        }
                        ItemTouchHelperExtension.this.select(findAnimation.mViewHolder, findAnimation.mActionState);
                        ItemTouchHelperExtension itemTouchHelperExtension = ItemTouchHelperExtension.this;
                        itemTouchHelperExtension.updateDxDy(motionEvent, itemTouchHelperExtension.mSelectedFlags, 0);
                        this.mIsClickRemove = true;
                    }
                    if (ItemTouchHelperExtension.this.mNowOpening != null && !this.mIsClickRemove) {
                        this.mClick = false;
                        ItemTouchHelperExtension.this.closeOpenedPreItem();
                        return true;
                    }
                }
            } else if (a2 != 3 && a2 != 1) {
                if (ItemTouchHelperExtension.this.mActivePointerId != -1 && (c = j.c(motionEvent, ItemTouchHelperExtension.this.mActivePointerId)) >= 0) {
                    ItemTouchHelperExtension.this.checkSelectForSwipe(a2, motionEvent, c);
                }
            } else {
                ItemTouchHelperExtension.this.mActivePointerId = -1;
                if (this.mClick && a2 == 1) {
                    ItemTouchHelperExtension itemTouchHelperExtension2 = ItemTouchHelperExtension.this;
                    float rawX = motionEvent.getRawX();
                    float rawY = motionEvent.getRawY();
                    if (ItemTouchHelperExtension.this.mNowOpening == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    itemTouchHelperExtension2.doChildClickEvent(rawX, rawY, z);
                }
                ItemTouchHelperExtension.this.select(null, 0);
            }
            if (ItemTouchHelperExtension.this.mVelocityTracker != null) {
                ItemTouchHelperExtension.this.mVelocityTracker.addMovement(motionEvent);
            }
            if (ItemTouchHelperExtension.this.mSelected == null && (this.mIsClickRemove || ItemTouchHelperExtension.this.mNowOpening == null)) {
                return false;
            }
            return true;
        }

        @Override // android.support.v7.widget.RecyclerView.i
        public void onRequestDisallowInterceptTouchEvent(boolean z) {
            if (!z) {
                return;
            }
            ItemTouchHelperExtension.this.select(null, 0);
        }

        @Override // android.support.v7.widget.RecyclerView.i
        public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            ItemTouchHelperExtension.this.mGestureDetector.a(motionEvent);
            if (ItemTouchHelperExtension.this.mVelocityTracker != null) {
                ItemTouchHelperExtension.this.mVelocityTracker.addMovement(motionEvent);
            }
            if (ItemTouchHelperExtension.this.mActivePointerId == -1) {
                return;
            }
            int a2 = j.a(motionEvent);
            int c = j.c(motionEvent, ItemTouchHelperExtension.this.mActivePointerId);
            if (c >= 0) {
                ItemTouchHelperExtension.this.checkSelectForSwipe(a2, motionEvent, c);
            }
            RecyclerView.ViewHolder viewHolder = ItemTouchHelperExtension.this.mSelected;
            if (viewHolder == null) {
                return;
            }
            boolean z = true;
            int i = 1;
            if (a2 != 1) {
                if (a2 != 2) {
                    if (a2 != 3) {
                        if (a2 != 6) {
                            this.mClick = false;
                            return;
                        }
                        this.mClick = false;
                        int b = j.b(motionEvent);
                        if (j.d(motionEvent, b) == ItemTouchHelperExtension.this.mActivePointerId) {
                            if (b != 0) {
                                i = 0;
                            }
                            ItemTouchHelperExtension.this.mActivePointerId = j.d(motionEvent, i);
                            ItemTouchHelperExtension itemTouchHelperExtension = ItemTouchHelperExtension.this;
                            itemTouchHelperExtension.updateDxDy(motionEvent, itemTouchHelperExtension.mSelectedFlags, b);
                            return;
                        }
                        return;
                    } else if (ItemTouchHelperExtension.this.mVelocityTracker != null) {
                        ItemTouchHelperExtension.this.mVelocityTracker.clear();
                    }
                } else if (c >= 0) {
                    ItemTouchHelperExtension itemTouchHelperExtension2 = ItemTouchHelperExtension.this;
                    itemTouchHelperExtension2.updateDxDy(motionEvent, itemTouchHelperExtension2.mSelectedFlags, c);
                    if (Math.abs(motionEvent.getX() - this.mLastX) > ItemTouchHelperExtension.this.mSlop) {
                        this.mClick = false;
                    }
                    this.mLastX = motionEvent.getX();
                    ItemTouchHelperExtension.this.moveIfNecessary(viewHolder);
                    ItemTouchHelperExtension.this.mRecyclerView.removeCallbacks(ItemTouchHelperExtension.this.mScrollRunnable);
                    ItemTouchHelperExtension.this.mScrollRunnable.run();
                    ItemTouchHelperExtension.this.mRecyclerView.invalidate();
                    return;
                } else {
                    return;
                }
            }
            if (this.mClick && (ItemTouchHelperExtension.this.mNowOpening == null || this.mIsClickRemove)) {
                ItemTouchHelperExtension itemTouchHelperExtension3 = ItemTouchHelperExtension.this;
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                if (ItemTouchHelperExtension.this.mNowOpening != null) {
                    z = false;
                }
                itemTouchHelperExtension3.doChildClickEvent(rawX, rawY, z);
            }
            this.mClick = false;
            ItemTouchHelperExtension.this.select(null, 0);
            ItemTouchHelperExtension.this.mActivePointerId = -1;
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static abstract class Callback {
        private static final Interpolator sDragScrollInterpolator = new Interpolator() { // from class: com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.Callback.1
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f * f * f * f * f;
            }
        };
        private static final Interpolator sDragViewScrollCapInterpolator = new Interpolator() { // from class: com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.Callback.2
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
        private static final b sUICallback;
        private int mCachedMaxScrollSpeed = -1;

        /* JADX INFO: Access modifiers changed from: private */
        public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, List<RecoverAnimation> list, int i, float f, float f2) {
            int u = l.u(list);
            for (int i2 = 0; i2 < u; i2++) {
                RecoverAnimation recoverAnimation = (RecoverAnimation) l.y(list, i2);
                recoverAnimation.update();
                int save = canvas.save();
                onChildDraw(canvas, recyclerView, recoverAnimation.mViewHolder, recoverAnimation.mX, recoverAnimation.mY, recoverAnimation.mActionState, false);
                canvas.restoreToCount(save);
            }
            if (viewHolder != null) {
                int save2 = canvas.save();
                onChildDraw(canvas, recyclerView, viewHolder, f, f2, i, true);
                canvas.restoreToCount(save2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, List<RecoverAnimation> list, int i, float f, float f2) {
            int u = l.u(list);
            boolean z = false;
            for (int i2 = 0; i2 < u; i2++) {
                RecoverAnimation recoverAnimation = (RecoverAnimation) l.y(list, i2);
                int save = canvas.save();
                onChildDrawOver(canvas, recyclerView, recoverAnimation.mViewHolder, recoverAnimation.mX, recoverAnimation.mY, recoverAnimation.mActionState, false);
                canvas.restoreToCount(save);
            }
            if (viewHolder != null) {
                int save2 = canvas.save();
                onChildDrawOver(canvas, recyclerView, viewHolder, f, f2, i, true);
                canvas.restoreToCount(save2);
            }
            for (int i3 = u - 1; i3 >= 0; i3--) {
                RecoverAnimation recoverAnimation2 = (RecoverAnimation) l.y(list, i3);
                if (recoverAnimation2.mEnded && !recoverAnimation2.mIsPendingCleanup) {
                    list.remove(i3);
                } else if (!recoverAnimation2.mEnded) {
                    z = true;
                }
            }
            if (z) {
                recyclerView.invalidate();
            }
        }

        public RecyclerView.ViewHolder chooseDropTarget(RecyclerView.ViewHolder viewHolder, List<RecyclerView.ViewHolder> list, int i, int i2) {
            int bottom;
            int abs;
            int top;
            int abs2;
            int left;
            int abs3;
            int right;
            int abs4;
            int width = i + viewHolder.itemView.getWidth();
            int height = i2 + viewHolder.itemView.getHeight();
            int left2 = i - viewHolder.itemView.getLeft();
            int top2 = i2 - viewHolder.itemView.getTop();
            int u = l.u(list);
            RecyclerView.ViewHolder viewHolder2 = null;
            int i3 = -1;
            for (int i4 = 0; i4 < u; i4++) {
                RecyclerView.ViewHolder viewHolder3 = (RecyclerView.ViewHolder) l.y(list, i4);
                if (left2 > 0 && (right = viewHolder3.itemView.getRight() - width) < 0 && viewHolder3.itemView.getRight() > viewHolder.itemView.getRight() && (abs4 = Math.abs(right)) > i3) {
                    viewHolder2 = viewHolder3;
                    i3 = abs4;
                }
                if (left2 < 0 && (left = viewHolder3.itemView.getLeft() - i) > 0 && viewHolder3.itemView.getLeft() < viewHolder.itemView.getLeft() && (abs3 = Math.abs(left)) > i3) {
                    viewHolder2 = viewHolder3;
                    i3 = abs3;
                }
                if (top2 < 0 && (top = viewHolder3.itemView.getTop() - i2) > 0 && viewHolder3.itemView.getTop() < viewHolder.itemView.getTop() && (abs2 = Math.abs(top)) > i3) {
                    viewHolder2 = viewHolder3;
                    i3 = abs2;
                }
                if (top2 > 0 && (bottom = viewHolder3.itemView.getBottom() - height) < 0 && viewHolder3.itemView.getBottom() > viewHolder.itemView.getBottom() && (abs = Math.abs(bottom)) > i3) {
                    viewHolder2 = viewHolder3;
                    i3 = abs;
                }
            }
            return viewHolder2;
        }

        public abstract int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder);

        public abstract boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2);

        public abstract void onSwiped(RecyclerView.ViewHolder viewHolder, int i);

        static {
            if (Build.VERSION.SDK_INT >= 21) {
                sUICallback = new ItemTouchUIUtilImpl.Lollipop();
            } else {
                sUICallback = new ItemTouchUIUtilImpl.Honeycomb();
            }
        }

        private int getMaxDragScroll(RecyclerView recyclerView) {
            if (this.mCachedMaxScrollSpeed == -1) {
                this.mCachedMaxScrollSpeed = recyclerView.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f08008d);
            }
            return this.mCachedMaxScrollSpeed;
        }

        public static int makeFlag(int i, int i2) {
            return i2 << (i * 8);
        }

        public static int makeMovementFlags(int i, int i2) {
            int makeFlag = makeFlag(0, i2 | i);
            return makeFlag(2, i) | makeFlag(1, i2) | makeFlag;
        }

        public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            sUICallback.clearView(viewHolder.itemView);
        }

        public View getItemFrontView(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder == null) {
                return null;
            }
            if ((viewHolder.itemView instanceof ViewGroup) && ((ViewGroup) viewHolder.itemView).getChildCount() > 1) {
                ViewGroup viewGroup = (ViewGroup) viewHolder.itemView;
                return viewGroup.getChildAt(viewGroup.getChildCount() - 1);
            }
            return viewHolder.itemView;
        }

        public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
            sUICallback.onDraw(canvas, recyclerView, viewHolder.itemView, f, f2, i, z);
        }

        public void onChildDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
            sUICallback.onDrawOver(canvas, recyclerView, viewHolder.itemView, f, f2, i, z);
        }

        public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
            if (viewHolder != null) {
                sUICallback.onSelected(viewHolder.itemView);
            }
        }

        public static int convertToRelativeDirection(int i, int i2) {
            int i3;
            int i4 = i & 789516;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (i4 ^ (-1));
            if (i2 == 0) {
                i3 = i4 << 2;
            } else {
                int i6 = i4 << 1;
                i5 |= (-789517) & i6;
                i3 = (i6 & 789516) << 2;
            }
            return i5 | i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean hasDragFlag(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            if ((getAbsoluteMovementFlags(recyclerView, viewHolder) & 16711680) != 0) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean hasSwipeFlag(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            if ((getAbsoluteMovementFlags(recyclerView, viewHolder) & 65280) != 0) {
                return true;
            }
            return false;
        }

        public int convertToAbsoluteDirection(int i, int i2) {
            int i3;
            int i4 = i & 3158064;
            if (i4 == 0) {
                return i;
            }
            int i5 = i & (i4 ^ (-1));
            if (i2 == 0) {
                i3 = i4 >> 2;
            } else {
                int i6 = i4 >> 1;
                i5 |= (-3158065) & i6;
                i3 = (i6 & 3158064) >> 2;
            }
            return i5 | i3;
        }

        final int getAbsoluteMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            return convertToAbsoluteDirection(getMovementFlags(recyclerView, viewHolder), u.t(recyclerView));
        }

        public long getAnimationDuration(RecyclerView recyclerView, int i, float f, float f2) {
            RecyclerView.e itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator == null) {
                if (i == 8) {
                    return 200L;
                }
                return 250L;
            } else if (i == 8) {
                return itemAnimator.getMoveDuration();
            } else {
                return itemAnimator.getRemoveDuration();
            }
        }

        public int interpolateOutOfBoundsScroll(RecyclerView recyclerView, int i, int i2, int i3, long j) {
            float f = 1.0f;
            int signum = (int) (((int) Math.signum(i2)) * getMaxDragScroll(recyclerView) * sDragViewScrollCapInterpolator.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)));
            if (j <= 2000) {
                f = ((float) j) / 2000.0f;
            }
            int interpolation = (int) (signum * sDragScrollInterpolator.getInterpolation(f));
            if (interpolation == 0) {
                if (i2 > 0) {
                    return 1;
                }
                return -1;
            }
            return interpolation;
        }

        public void onMoved(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, int i, RecyclerView.ViewHolder viewHolder2, int i2, int i3, int i4) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager == null) {
                return;
            }
            if (layoutManager instanceof ViewDropHandler) {
                ((ViewDropHandler) layoutManager).prepareForDrop(viewHolder.itemView, viewHolder2.itemView, i3, i4);
                return;
            }
            if (layoutManager.canScrollHorizontally()) {
                if (layoutManager.getDecoratedLeft(viewHolder2.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.scrollToPosition(i2);
                }
                if (layoutManager.getDecoratedRight(viewHolder2.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.scrollToPosition(i2);
                }
            }
            if (layoutManager.canScrollVertically()) {
                if (layoutManager.getDecoratedTop(viewHolder2.itemView) <= recyclerView.getPaddingTop()) {
                    recyclerView.scrollToPosition(i2);
                }
                if (layoutManager.getDecoratedBottom(viewHolder2.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.scrollToPosition(i2);
                }
            }
        }

        public float getMoveThreshold(RecyclerView.ViewHolder viewHolder) {
            return 0.5f;
        }

        public float getSwipeEscapeVelocity(float f) {
            return f;
        }

        public float getSwipeThreshold(RecyclerView.ViewHolder viewHolder) {
            return 0.5f;
        }

        public float getSwipeVelocityThreshold(float f) {
            return f;
        }

        public static b getDefaultUIUtil() {
            return sUICallback;
        }

        public int getBoundingBoxMargin() {
            return 0;
        }

        public boolean isItemViewSwipeEnabled() {
            return true;
        }

        public boolean isLongPressDragEnabled() {
            return true;
        }

        public boolean canDropOver(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public class ItemTouchHelperGestureListener extends GestureDetector.SimpleOnGestureListener {
        private ItemTouchHelperGestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View findChildView = ItemTouchHelperExtension.this.findChildView(motionEvent);
            if (findChildView != null) {
                RecyclerView.ViewHolder viewHolder = null;
                if (ItemTouchHelperExtension.this.mRecyclerView != null) {
                    viewHolder = ItemTouchHelperExtension.this.mRecyclerView.getChildViewHolder(findChildView);
                }
                if (viewHolder != null && ItemTouchHelperExtension.this.mCallback.hasDragFlag(ItemTouchHelperExtension.this.mRecyclerView, viewHolder) && j.d(motionEvent, 0) == ItemTouchHelperExtension.this.mActivePointerId) {
                    int c = j.c(motionEvent, ItemTouchHelperExtension.this.mActivePointerId);
                    float e = j.e(motionEvent, c);
                    float f = j.f(motionEvent, c);
                    ItemTouchHelperExtension.this.mInitialTouchX = e;
                    ItemTouchHelperExtension.this.mInitialTouchY = f;
                    ItemTouchHelperExtension itemTouchHelperExtension = ItemTouchHelperExtension.this;
                    itemTouchHelperExtension.mDy = 0.0f;
                    itemTouchHelperExtension.mDx = 0.0f;
                    if (ItemTouchHelperExtension.this.mCallback.isLongPressDragEnabled()) {
                        ItemTouchHelperExtension.this.select(viewHolder, 2);
                    }
                }
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnContextClickListener
        public boolean onContextClick(MotionEvent motionEvent) {
            return super.onContextClick(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public class RecoverAnimation implements Animator.AnimatorListener {
        final int mActionState;
        private final int mAnimationType;
        private float mFraction;
        public boolean mIsPendingCleanup;
        final float mStartDx;
        final float mStartDy;
        final float mTargetX;
        final float mTargetY;
        private final ValueAnimator mValueAnimator;
        final RecyclerView.ViewHolder mViewHolder;
        float mX;
        float mY;
        boolean mOverridden = false;
        private boolean mEnded = false;

        public void cancel() {
            this.mValueAnimator.cancel();
        }

        public float getHitY() {
            return this.mViewHolder.itemView.getY() + this.mY;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            setFraction(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.mEnded) {
                this.mViewHolder.setIsRecyclable(true);
            }
            this.mEnded = true;
        }

        public void setDuration(long j) {
            this.mValueAnimator.setDuration(j);
        }

        public void start() {
            this.mViewHolder.setIsRecyclable(false);
            this.mValueAnimator.start();
        }

        public void update() {
            float f = this.mStartDx;
            float f2 = this.mTargetX;
            if (f == f2) {
                this.mX = u.A(this.mViewHolder.itemView);
            } else {
                this.mX = f + (this.mFraction * (f2 - f));
            }
            float f3 = this.mStartDy;
            float f4 = this.mTargetY;
            if (f3 == f4) {
                this.mY = u.B(this.mViewHolder.itemView);
            } else {
                this.mY = f3 + (this.mFraction * (f4 - f3));
            }
        }

        public RecoverAnimation(RecyclerView.ViewHolder viewHolder, int i, int i2, float f, float f2, float f3, float f4) {
            this.mActionState = i2;
            this.mAnimationType = i;
            this.mViewHolder = viewHolder;
            this.mStartDx = f;
            this.mStartDy = f2;
            this.mTargetX = f3;
            this.mTargetY = f4;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.mValueAnimator = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.RecoverAnimation.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    RecoverAnimation.this.setFraction(valueAnimator.getAnimatedFraction());
                }
            });
            ofFloat.setTarget(viewHolder.itemView);
            ofFloat.addListener(this);
            setFraction(0.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        public void setFraction(float f) {
            this.mFraction = f;
        }

        public float getHitX() {
            return this.mX;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface ViewDropHandler {
        void prepareForDrop(View view, View view2, int i, int i2);
    }

    private View findConsumeView(ViewGroup viewGroup, float f, float f2) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof ViewGroup) && childAt.getVisibility() == 0) {
                View findConsumeView = findConsumeView((ViewGroup) childAt, f, f2);
                if (findConsumeView != null) {
                    return findConsumeView;
                }
            } else if (isInBoundsClickable((int) f, (int) f2, childAt)) {
                return childAt;
            }
        }
        if (isInBoundsClickable((int) f, (int) f2, viewGroup)) {
            return viewGroup;
        }
        return null;
    }

    private boolean isInBoundsClickable(int i, int i2, View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        if (!new Rect(l.b(iArr, 0), l.b(iArr, 1), l.b(iArr, 0) + view.getWidth(), l.b(iArr, 1) + view.getHeight()).contains(i, i2) || !u.aj(view) || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        float f;
        float f2;
        this.mOverdrawChildPosition = -1;
        if (this.mSelected != null) {
            getSelectedDxDy(this.mTmpPosition);
            float d = l.d(this.mTmpPosition, 0);
            f2 = l.d(this.mTmpPosition, 1);
            f = d;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        this.mCallback.onDraw(canvas, recyclerView, this.mSelected, this.mRecoverAnimations, this.mActionState, f, f2);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static abstract class SimpleCallback extends Callback {
        private int mDefaultDragDirs;
        private int mDefaultSwipeDirs;

        public SimpleCallback(int i, int i2) {
            this.mDefaultSwipeDirs = i2;
            this.mDefaultDragDirs = i;
        }

        @Override // com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.Callback
        public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            return makeMovementFlags(getDragDirs(recyclerView, viewHolder), getSwipeDirs(recyclerView, viewHolder));
        }

        public int getDragDirs(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            return this.mDefaultDragDirs;
        }

        public int getSwipeDirs(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            return this.mDefaultSwipeDirs;
        }

        public void setDefaultDragDirs(int i) {
            this.mDefaultDragDirs = i;
        }

        public void setDefaultSwipeDirs(int i) {
            this.mDefaultSwipeDirs = i;
        }
    }

    private void addChildDrawingOrderCallback() {
        if (Build.VERSION.SDK_INT >= 21) {
            return;
        }
        if (this.mChildDrawingOrderCallback == null) {
            this.mChildDrawingOrderCallback = new RecyclerView.c() { // from class: com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.7
                @Override // android.support.v7.widget.RecyclerView.c
                public int onGetChildDrawingOrder(int i, int i2) {
                    if (ItemTouchHelperExtension.this.mOverdrawChild == null) {
                        return i2;
                    }
                    int i3 = ItemTouchHelperExtension.this.mOverdrawChildPosition;
                    if (i3 == -1) {
                        if (ItemTouchHelperExtension.this.mRecyclerView != null) {
                            i3 = ItemTouchHelperExtension.this.mRecyclerView.indexOfChild(ItemTouchHelperExtension.this.mOverdrawChild);
                        }
                        ItemTouchHelperExtension.this.mOverdrawChildPosition = i3;
                    }
                    if (i2 == i - 1) {
                        return i3;
                    }
                    if (i2 >= i3) {
                        return i2 + 1;
                    }
                    return i2;
                }
            };
        }
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setChildDrawingOrderCallback(this.mChildDrawingOrderCallback);
        }
    }

    private int checkHorizontalSwipe(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        if ((i & 12) != 0) {
            int i3 = 8;
            if (this.mDx > 0.0f) {
                i2 = 8;
            } else {
                i2 = 4;
            }
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null && this.mActivePointerId > -1) {
                velocityTracker.computeCurrentVelocity(1000, this.mCallback.getSwipeVelocityThreshold(this.mMaxSwipeVelocity));
                float a2 = t.a(this.mVelocityTracker, this.mActivePointerId);
                float b = t.b(this.mVelocityTracker, this.mActivePointerId);
                if (a2 <= 0.0f) {
                    i3 = 4;
                }
                float abs = Math.abs(a2);
                if ((i3 & i) != 0 && i2 == i3 && abs >= this.mCallback.getSwipeEscapeVelocity(this.mSwipeEscapeVelocity) && abs > Math.abs(b)) {
                    return i3;
                }
            }
            float width = this.mRecyclerView.getWidth() * this.mCallback.getSwipeThreshold(viewHolder);
            if ((i & i2) != 0 && Math.abs(this.mDx) > width) {
                return i2;
            }
            return 0;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkSelectForSwipe(int i, MotionEvent motionEvent, int i2) {
        RecyclerView.ViewHolder findSwipedView;
        int absoluteMovementFlags;
        if (this.mSelected != null || i != 2 || this.mActionState == 2 || !this.mCallback.isItemViewSwipeEnabled() || this.mRecyclerView.getScrollState() == 1 || (findSwipedView = findSwipedView(motionEvent)) == null || (absoluteMovementFlags = (this.mCallback.getAbsoluteMovementFlags(this.mRecyclerView, findSwipedView) & 65280) >> 8) == 0) {
            return false;
        }
        float e = j.e(motionEvent, i2);
        float f = j.f(motionEvent, i2);
        float f2 = e - this.mInitialTouchX;
        float f3 = f - this.mInitialTouchY;
        float abs = Math.abs(f2);
        float abs2 = Math.abs(f3);
        int i3 = this.mSlop;
        if (abs < i3 && abs2 < i3) {
            return false;
        }
        if (abs > abs2) {
            if (f2 < 0.0f && (absoluteMovementFlags & 4) == 0) {
                return false;
            }
            if (f2 > 0.0f && (absoluteMovementFlags & 8) == 0) {
                return false;
            }
        } else if (f3 < 0.0f && (absoluteMovementFlags & 1) == 0) {
            return false;
        } else {
            if (f3 > 0.0f && (absoluteMovementFlags & 2) == 0) {
                return false;
            }
        }
        this.mDy = 0.0f;
        this.mDx = 0.0f;
        this.mActivePointerId = j.d(motionEvent, 0);
        select(findSwipedView, 1);
        RecyclerView.ViewHolder viewHolder = this.mPreOpened;
        if (viewHolder != null && viewHolder != findSwipedView && findSwipedView != null) {
            closeOpenedPreItem();
        }
        return true;
    }

    private int checkVerticalSwipe(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        if ((i & 3) != 0) {
            int i3 = 2;
            float f = 0.0f;
            if (this.mDy > 0.0f) {
                i2 = 2;
            } else {
                i2 = 1;
            }
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null && this.mActivePointerId > -1) {
                velocityTracker.computeCurrentVelocity(1000, this.mCallback.getSwipeVelocityThreshold(this.mMaxSwipeVelocity));
                float a2 = t.a(this.mVelocityTracker, this.mActivePointerId);
                float b = t.b(this.mVelocityTracker, this.mActivePointerId);
                if (b <= 0.0f) {
                    i3 = 1;
                }
                float abs = Math.abs(b);
                if ((i3 & i) != 0 && i3 == i2 && abs >= this.mCallback.getSwipeEscapeVelocity(this.mSwipeEscapeVelocity) && abs > Math.abs(a2)) {
                    return i3;
                }
            }
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                f = recyclerView.getHeight() * this.mCallback.getSwipeThreshold(viewHolder);
            }
            if ((i & i2) != 0 && Math.abs(this.mDy) > f) {
                return i2;
            }
            return 0;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeOpenedPreItem() {
        View itemFrontView = this.mCallback.getItemFrontView(this.mPreOpened);
        if (this.mPreOpened != null && itemFrontView != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(itemFrontView, "translationX", itemFrontView.getTranslationX(), 0.0f);
            ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    if (ItemTouchHelperExtension.this.mPreOpened != null) {
                        ItemTouchHelperExtension.this.mCallback.clearView(ItemTouchHelperExtension.this.mRecyclerView, ItemTouchHelperExtension.this.mPreOpened);
                    }
                    if (ItemTouchHelperExtension.this.mPreOpened != null) {
                        ItemTouchHelperExtension.this.mPendingCleanup.remove(ItemTouchHelperExtension.this.mPreOpened.itemView);
                    }
                    ItemTouchHelperExtension itemTouchHelperExtension = ItemTouchHelperExtension.this;
                    itemTouchHelperExtension.endRecoverAnimation(itemTouchHelperExtension.mPreOpened, true);
                    ItemTouchHelperExtension itemTouchHelperExtension2 = ItemTouchHelperExtension.this;
                    itemTouchHelperExtension2.mPreOpened = itemTouchHelperExtension2.mSelected;
                    ItemTouchHelperExtension.this.mNowOpening = null;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                }
            });
            ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            ofFloat.start();
        }
    }

    private void destroyCallbacks() {
        this.mRecyclerView.removeItemDecoration(this);
        this.mRecyclerView.removeOnItemTouchListener(this.mOnItemTouchListener);
        this.mRecyclerView.removeOnChildAttachStateChangeListener(this);
        int u = l.u(this.mRecoverAnimations);
        while (true) {
            u--;
            if (u >= 0) {
                this.mCallback.clearView(this.mRecyclerView, ((RecoverAnimation) l.y(this.mRecoverAnimations, 0)).mViewHolder);
                this.mNowOpening = null;
            } else {
                this.mRecoverAnimations.clear();
                this.mOverdrawChild = null;
                this.mOverdrawChildPosition = -1;
                releaseVelocityTracker();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doChildClickEvent(float f, float f2, boolean z) {
        RecyclerView.ViewHolder viewHolder = this.mSelected;
        if (viewHolder == null) {
            return;
        }
        View view = viewHolder.itemView;
        if (view instanceof ViewGroup) {
            view = findConsumeView((ViewGroup) view, f, f2);
        }
        if (view != null) {
            view.setTag(Boolean.valueOf(z));
            view.performClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int endRecoverAnimation(RecyclerView.ViewHolder viewHolder, boolean z) {
        for (int u = l.u(this.mRecoverAnimations) - 1; u >= 0; u--) {
            RecoverAnimation recoverAnimation = (RecoverAnimation) l.y(this.mRecoverAnimations, u);
            if (recoverAnimation.mViewHolder == viewHolder) {
                recoverAnimation.mOverridden |= z;
                if (!recoverAnimation.mEnded) {
                    recoverAnimation.cancel();
                }
                this.mRecoverAnimations.remove(u);
                return recoverAnimation.mAnimationType;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RecoverAnimation findAnimation(MotionEvent motionEvent) {
        if (this.mRecoverAnimations.isEmpty()) {
            return null;
        }
        View findChildView = findChildView(motionEvent);
        for (int u = l.u(this.mRecoverAnimations) - 1; u >= 0; u--) {
            RecoverAnimation recoverAnimation = (RecoverAnimation) l.y(this.mRecoverAnimations, u);
            if (recoverAnimation.mViewHolder.itemView == findChildView) {
                return recoverAnimation;
            }
        }
        return null;
    }

    private List<RecyclerView.ViewHolder> findSwapTargets(RecyclerView.ViewHolder viewHolder) {
        RecyclerView.ViewHolder viewHolder2 = viewHolder;
        List<RecyclerView.ViewHolder> list = this.mSwapTargets;
        if (list == null) {
            this.mSwapTargets = new ArrayList();
            this.mDistances = new ArrayList();
        } else {
            list.clear();
            this.mDistances.clear();
        }
        int boundingBoxMargin = this.mCallback.getBoundingBoxMargin();
        int round = Math.round(this.mSelectedStartX + this.mDx) - boundingBoxMargin;
        int round2 = Math.round(this.mSelectedStartY + this.mDy) - boundingBoxMargin;
        int i = boundingBoxMargin * 2;
        int width = viewHolder2.itemView.getWidth() + round + i;
        int height = viewHolder2.itemView.getHeight() + round2 + i;
        int i2 = (round + width) / 2;
        int i3 = (round2 + height) / 2;
        RecyclerView.LayoutManager layoutManager = null;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if (layoutManager == null) {
            return this.mSwapTargets;
        }
        int childCount = layoutManager.getChildCount();
        int i4 = 0;
        while (i4 < childCount) {
            View childAt = layoutManager.getChildAt(i4);
            if (childAt != null && childAt != viewHolder2.itemView && childAt.getBottom() >= round2 && childAt.getTop() <= height && childAt.getRight() >= round && childAt.getLeft() <= width) {
                RecyclerView.ViewHolder childViewHolder = this.mRecyclerView.getChildViewHolder(childAt);
                if (this.mCallback.canDropOver(this.mRecyclerView, this.mSelected, childViewHolder)) {
                    int abs = Math.abs(i2 - ((childAt.getLeft() + childAt.getRight()) / 2));
                    int abs2 = Math.abs(i3 - ((childAt.getTop() + childAt.getBottom()) / 2));
                    int i5 = (abs * abs) + (abs2 * abs2);
                    int u = l.u(this.mSwapTargets);
                    int i6 = 0;
                    for (int i7 = 0; i7 < u && i5 > p.b((Integer) l.y(this.mDistances, i7)); i7++) {
                        i6++;
                    }
                    l.C(this.mSwapTargets, i6, childViewHolder);
                    l.C(this.mDistances, i6, Integer.valueOf(i5));
                }
            }
            i4++;
            viewHolder2 = viewHolder;
        }
        return this.mSwapTargets;
    }

    private RecyclerView.ViewHolder findSwipedView(MotionEvent motionEvent) {
        RecyclerView.LayoutManager layoutManager;
        int i;
        View findChildView;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager == null || (i = this.mActivePointerId) == -1) {
            return null;
        }
        int c = j.c(motionEvent, i);
        float abs = Math.abs(j.e(motionEvent, c) - this.mInitialTouchX);
        float abs2 = Math.abs(j.f(motionEvent, c) - this.mInitialTouchY);
        int i2 = this.mSlop;
        if (abs < i2 && abs2 < i2) {
            return null;
        }
        if (abs > abs2 && layoutManager.canScrollHorizontally()) {
            return null;
        }
        if ((abs2 > abs && layoutManager.canScrollVertically()) || (findChildView = findChildView(motionEvent)) == null) {
            return null;
        }
        return this.mRecyclerView.getChildViewHolder(findChildView);
    }

    private void getSelectedDxDy(float[] fArr) {
        if ((this.mSelectedFlags & 12) != 0) {
            fArr[0] = (this.mSelectedStartX + this.mDx) - this.mSelected.itemView.getLeft();
        } else {
            fArr[0] = u.A(this.mSelected.itemView);
        }
        if ((this.mSelectedFlags & 3) != 0) {
            fArr[1] = (this.mSelectedStartY + this.mDy) - this.mSelected.itemView.getTop();
        } else {
            fArr[1] = u.B(this.mSelected.itemView);
        }
    }

    private float getSwipeWidth() {
        RecyclerView.ViewHolder viewHolder = this.mSelected;
        if (viewHolder instanceof Extension) {
            return ((Extension) viewHolder).getActionWidth();
        }
        return this.mRecyclerView.getWidth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasRunningRecoverAnim() {
        int u = l.u(this.mRecoverAnimations);
        for (int i = 0; i < u; i++) {
            if (!((RecoverAnimation) l.y(this.mRecoverAnimations, i)).mEnded) {
                return true;
            }
        }
        return false;
    }

    private static boolean hitTest(View view, float f, float f2, float f3, float f4) {
        if (f >= f3 && f <= f3 + view.getWidth() && f2 >= f4 && f2 <= f4 + view.getHeight()) {
            return true;
        }
        return false;
    }

    private void initGestureDetector() {
        if (this.mGestureDetector != null) {
            return;
        }
        this.mGestureDetector = new d(this.mRecyclerView.getContext(), new ItemTouchHelperGestureListener());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveIfNecessary(RecyclerView.ViewHolder viewHolder) {
        RecyclerView recyclerView = this.mRecyclerView;
        if ((recyclerView != null && recyclerView.isLayoutRequested()) || this.mActionState != 2) {
            return;
        }
        float moveThreshold = this.mCallback.getMoveThreshold(viewHolder);
        int i = (int) (this.mSelectedStartX + this.mDx);
        int i2 = (int) (this.mSelectedStartY + this.mDy);
        if (Math.abs(i2 - viewHolder.itemView.getTop()) < viewHolder.itemView.getHeight() * moveThreshold && Math.abs(i - viewHolder.itemView.getLeft()) < viewHolder.itemView.getWidth() * moveThreshold) {
            return;
        }
        List<RecyclerView.ViewHolder> findSwapTargets = findSwapTargets(viewHolder);
        if (l.u(findSwapTargets) == 0) {
            return;
        }
        RecyclerView.ViewHolder chooseDropTarget = this.mCallback.chooseDropTarget(viewHolder, findSwapTargets, i, i2);
        if (chooseDropTarget == null) {
            this.mSwapTargets.clear();
            this.mDistances.clear();
            return;
        }
        int adapterPosition = chooseDropTarget.getAdapterPosition();
        int adapterPosition2 = viewHolder.getAdapterPosition();
        if (this.mCallback.onMove(this.mRecyclerView, viewHolder, chooseDropTarget)) {
            this.mCallback.onMoved(this.mRecyclerView, viewHolder, adapterPosition2, chooseDropTarget, adapterPosition, i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void obtainVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.mVelocityTracker = VelocityTracker.obtain();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postDispatchSwipe(final RecoverAnimation recoverAnimation, final int i) {
        this.mRecyclerView.post(new Runnable() { // from class: com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.6
            @Override // java.lang.Runnable
            public void run() {
                if (ItemTouchHelperExtension.this.mRecyclerView != null && ItemTouchHelperExtension.this.mRecyclerView.isAttachedToWindow() && !recoverAnimation.mOverridden && recoverAnimation.mViewHolder.getAdapterPosition() != -1) {
                    RecyclerView.e itemAnimator = ItemTouchHelperExtension.this.mRecyclerView.getItemAnimator();
                    if ((itemAnimator == null || !itemAnimator.isRunning(null)) && !ItemTouchHelperExtension.this.hasRunningRecoverAnim()) {
                        ItemTouchHelperExtension.this.mCallback.onSwiped(recoverAnimation.mViewHolder, i);
                    } else {
                        ItemTouchHelperExtension.this.mRecyclerView.post(this);
                    }
                }
            }
        });
    }

    private void releaseVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeChildDrawingOrderCallbackIfNecessary(View view) {
        RecyclerView recyclerView;
        if (view == this.mOverdrawChild) {
            this.mOverdrawChild = null;
            if (this.mChildDrawingOrderCallback != null && (recyclerView = this.mRecyclerView) != null) {
                recyclerView.setChildDrawingOrderCallback(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c4, code lost:
        if (r1 > 0) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0103 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean scrollIfNecessary() {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.scrollIfNecessary():boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void select(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        RecyclerView.LayoutManager layoutManager;
        boolean z2;
        RecyclerView.ViewHolder viewHolder2;
        int swipeIfNecessary;
        float signum;
        float f;
        int i2;
        if (viewHolder == this.mSelected && i == this.mActionState) {
            return;
        }
        this.mDragScrollStartTimeInMs = Long.MIN_VALUE;
        int i3 = this.mActionState;
        endRecoverAnimation(viewHolder, true);
        this.mActionState = i;
        if (i == 2) {
            this.mOverdrawChild = viewHolder.itemView;
            addChildDrawingOrderCallback();
        }
        int i4 = (1 << ((i * 8) + 8)) - 1;
        final RecyclerView.ViewHolder viewHolder3 = this.mSelected;
        if (viewHolder3 != null) {
            if (viewHolder3.itemView.getParent() != null) {
                if (i3 == 2) {
                    swipeIfNecessary = 0;
                } else {
                    swipeIfNecessary = swipeIfNecessary(viewHolder3);
                }
                releaseVelocityTracker();
                if (swipeIfNecessary != 1 && swipeIfNecessary != 2) {
                    if (swipeIfNecessary != 4 && swipeIfNecessary != 8 && swipeIfNecessary != 16 && swipeIfNecessary != 32) {
                        f = 0.0f;
                    } else {
                        f = Math.signum(this.mDx) * getSwipeWidth();
                    }
                    signum = 0.0f;
                } else {
                    signum = Math.signum(this.mDy) * this.mRecyclerView.getHeight();
                    f = 0.0f;
                }
                if (i3 == 2) {
                    i2 = 8;
                } else if (swipeIfNecessary > 0) {
                    i2 = 2;
                } else {
                    i2 = 4;
                }
                getSelectedDxDy(this.mTmpPosition);
                float d = l.d(this.mTmpPosition, 0);
                float d2 = l.d(this.mTmpPosition, 1);
                final int i5 = swipeIfNecessary;
                viewHolder2 = null;
                RecoverAnimation recoverAnimation = new RecoverAnimation(viewHolder3, i2, i3, d, d2, f, signum) { // from class: com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.5
                    @Override // com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.RecoverAnimation, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (this.mOverridden) {
                            return;
                        }
                        if (i5 <= 0) {
                            ItemTouchHelperExtension.this.mCallback.clearView(ItemTouchHelperExtension.this.mRecyclerView, viewHolder3);
                            ItemTouchHelperExtension.this.mNowOpening = null;
                        } else {
                            ItemTouchHelperExtension.this.mPendingCleanup.add(viewHolder3.itemView);
                            ItemTouchHelperExtension.this.mPreOpened = viewHolder3;
                            ItemTouchHelperExtension.this.mNowOpening = viewHolder3;
                            this.mIsPendingCleanup = true;
                            ItemTouchHelperExtension.this.postDispatchSwipe(this, i5);
                        }
                        if (ItemTouchHelperExtension.this.mOverdrawChild == viewHolder3.itemView) {
                            ItemTouchHelperExtension.this.removeChildDrawingOrderCallbackIfNecessary(viewHolder3.itemView);
                        }
                    }
                };
                recoverAnimation.setDuration(this.mCallback.getAnimationDuration(this.mRecyclerView, i2, f - d, signum - d2));
                this.mRecoverAnimations.add(recoverAnimation);
                recoverAnimation.start();
                z = true;
            } else {
                viewHolder2 = null;
                removeChildDrawingOrderCallbackIfNecessary(viewHolder3.itemView);
                this.mCallback.clearView(this.mRecyclerView, viewHolder3);
                this.mNowOpening = null;
                z = false;
            }
            this.mSelected = viewHolder2;
        } else {
            z = false;
        }
        if (viewHolder != null) {
            this.mSelectedFlags = (this.mCallback.getAbsoluteMovementFlags(this.mRecyclerView, viewHolder) & i4) >> (this.mActionState * 8);
            this.mSelectedStartX = viewHolder.itemView.getLeft();
            this.mSelectedStartY = viewHolder.itemView.getTop();
            this.mSelected = viewHolder;
            if (i == 2) {
                viewHolder.itemView.performHapticFeedback(0);
            }
            if (i == 1) {
                this.mNowOpening = this.mSelected;
            }
        }
        ViewParent parent = this.mRecyclerView.getParent();
        if (parent != null) {
            if (this.mSelected != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            parent.requestDisallowInterceptTouchEvent(z2);
        }
        if (!z && (layoutManager = this.mRecyclerView.getLayoutManager()) != null) {
            layoutManager.requestSimpleAnimationsInNextLayout();
        }
        this.mCallback.onSelectedChanged(this.mSelected, this.mActionState);
        this.mRecyclerView.invalidate();
    }

    private void setupCallbacks() {
        this.mSlop = ViewConfiguration.get(this.mRecyclerView.getContext()).getScaledTouchSlop();
        this.mRecyclerView.addItemDecoration(this);
        this.mRecyclerView.addOnItemTouchListener(this.mOnItemTouchListener);
        this.mRecyclerView.addOnChildAttachStateChangeListener(this);
        initGestureDetector();
    }

    private int swipeIfNecessary(RecyclerView.ViewHolder viewHolder) {
        if (this.mActionState == 2) {
            return 0;
        }
        int movementFlags = this.mCallback.getMovementFlags(this.mRecyclerView, viewHolder);
        int convertToAbsoluteDirection = (this.mCallback.convertToAbsoluteDirection(movementFlags, u.t(this.mRecyclerView)) & 65280) >> 8;
        if (convertToAbsoluteDirection == 0) {
            return 0;
        }
        int i = (movementFlags & 65280) >> 8;
        if (Math.abs(this.mDx) > Math.abs(this.mDy)) {
            int checkHorizontalSwipe = checkHorizontalSwipe(viewHolder, convertToAbsoluteDirection);
            if (checkHorizontalSwipe > 0) {
                if ((i & checkHorizontalSwipe) == 0) {
                    return Callback.convertToRelativeDirection(checkHorizontalSwipe, u.t(this.mRecyclerView));
                }
                return checkHorizontalSwipe;
            }
            int checkVerticalSwipe = checkVerticalSwipe(viewHolder, convertToAbsoluteDirection);
            if (checkVerticalSwipe > 0) {
                return checkVerticalSwipe;
            }
        } else {
            int checkVerticalSwipe2 = checkVerticalSwipe(viewHolder, convertToAbsoluteDirection);
            if (checkVerticalSwipe2 > 0) {
                return checkVerticalSwipe2;
            }
            int checkHorizontalSwipe2 = checkHorizontalSwipe(viewHolder, convertToAbsoluteDirection);
            if (checkHorizontalSwipe2 > 0) {
                if ((i & checkHorizontalSwipe2) == 0) {
                    return Callback.convertToRelativeDirection(checkHorizontalSwipe2, u.t(this.mRecyclerView));
                }
                return checkHorizontalSwipe2;
            }
        }
        return 0;
    }

    public void attachToRecyclerView(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            destroyCallbacks();
        }
        this.mRecyclerView = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.mSwipeEscapeVelocity = resources.getDimension(R.dimen.pdd_res_0x7f08008f);
            this.mMaxSwipeVelocity = resources.getDimension(R.dimen.pdd_res_0x7f08008e);
            setupCallbacks();
            this.mRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.4
                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView3, int i) {
                    super.onScrollStateChanged(recyclerView3, i);
                    if (i == 1 && ItemTouchHelperExtension.this.mPreOpened != null) {
                        ItemTouchHelperExtension.this.closeOpenedPreItem();
                    }
                }
            });
        }
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        float f;
        float f2;
        if (this.mSelected != null) {
            getSelectedDxDy(this.mTmpPosition);
            float d = l.d(this.mTmpPosition, 0);
            f2 = l.d(this.mTmpPosition, 1);
            f = d;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        this.mCallback.onDrawOver(canvas, recyclerView, this.mSelected, this.mRecoverAnimations, this.mActionState, f, f2);
    }

    public void startDrag(RecyclerView.ViewHolder viewHolder) {
        if (!this.mCallback.hasDragFlag(this.mRecyclerView, viewHolder)) {
            Log.e("ItemTouchHelper", "Start drag has been called but swiping is not enabled");
        } else if (viewHolder.itemView.getParent() != this.mRecyclerView) {
            Log.e("ItemTouchHelper", "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
        } else {
            obtainVelocityTracker();
            this.mDy = 0.0f;
            this.mDx = 0.0f;
            select(viewHolder, 2);
        }
    }

    public void startSwipe(RecyclerView.ViewHolder viewHolder) {
        if (!this.mCallback.hasSwipeFlag(this.mRecyclerView, viewHolder)) {
            Log.e("ItemTouchHelper", "Start swipe has been called but dragging is not enabled");
        } else if (viewHolder.itemView.getParent() != this.mRecyclerView) {
            Log.e("ItemTouchHelper", "Start swipe has been called with a view holder which is not a child of the RecyclerView controlled by this ItemTouchHelper.");
        } else {
            obtainVelocityTracker();
            this.mDy = 0.0f;
            this.mDx = 0.0f;
            select(viewHolder, 1);
        }
    }

    public ItemTouchHelperExtension(Callback callback) {
        this.mCallback = callback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View findChildView(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        RecyclerView.ViewHolder viewHolder = this.mSelected;
        if (viewHolder != null) {
            View view = viewHolder.itemView;
            if (hitTest(view, x, y, this.mSelectedStartX + this.mDx, this.mSelectedStartY + this.mDy)) {
                return view;
            }
        }
        for (int u = l.u(this.mRecoverAnimations) - 1; u >= 0; u--) {
            RecoverAnimation recoverAnimation = (RecoverAnimation) l.y(this.mRecoverAnimations, u);
            View view2 = recoverAnimation.mViewHolder.itemView;
            if (hitTest(view2, x, y, recoverAnimation.getHitX(), recoverAnimation.getHitY())) {
                return view2;
            }
        }
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.findChildViewUnder(x, y);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDxDy(MotionEvent motionEvent, int i, int i2) {
        float x = motionEvent.getX(i2);
        float y = motionEvent.getY(i2);
        float f = x - this.mInitialTouchX;
        this.mDx = f;
        this.mDy = y - this.mInitialTouchY;
        if ((i & 4) == 0) {
            this.mDx = Math.max(0.0f, f);
        }
        if ((i & 8) == 0) {
            this.mDx = Math.min(0.0f, this.mDx);
        }
        if ((i & 1) == 0) {
            this.mDy = Math.max(0.0f, this.mDy);
        }
        if ((i & 2) == 0) {
            this.mDy = Math.min(0.0f, this.mDy);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.g
    public void onChildViewDetachedFromWindow(View view) {
        RecyclerView.ViewHolder viewHolder;
        removeChildDrawingOrderCallbackIfNecessary(view);
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            viewHolder = recyclerView.getChildViewHolder(view);
        } else {
            viewHolder = null;
        }
        if (viewHolder == null) {
            return;
        }
        RecyclerView.ViewHolder viewHolder2 = this.mSelected;
        if (viewHolder2 != null && viewHolder == viewHolder2) {
            select(null, 0);
            return;
        }
        endRecoverAnimation(viewHolder, false);
        if (this.mPendingCleanup.remove(viewHolder.itemView)) {
            this.mCallback.clearView(this.mRecyclerView, viewHolder);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        rect.setEmpty();
    }

    @Override // android.support.v7.widget.RecyclerView.g
    public void onChildViewAttachedToWindow(View view) {
    }
}
