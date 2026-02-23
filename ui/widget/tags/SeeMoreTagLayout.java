package com.xunmeng.pinduoduo.ui.widget.tags;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SeeMoreTagLayout extends ViewGroup implements ITagLayout {
    protected List<TagRect> childRectList;
    protected List<TagRect> lastLineRects;
    protected SeeMoreAdapter mAdapter;
    protected int mExpandMaxLines;
    protected int mLineCount;
    protected int mLineSpacing;
    protected TagCloudLayout.TagItemClickListener mListener;
    protected int mMaxLines;
    protected DataChangeObserver mObserver;
    private boolean mScrolling;
    protected int mTagSpacing;
    protected boolean seeMore;
    protected int seeMoreIndex;
    protected boolean seeMoreVisibleAlways;
    private float touchDownY;
    protected View viewSeeMore;

    public void drawLayout() {
        this.seeMore = false;
        this.childRectList.clear();
        this.seeMoreIndex = -1;
        SeeMoreAdapter seeMoreAdapter = this.mAdapter;
        if (seeMoreAdapter != null && seeMoreAdapter.getCount() != 0) {
            removeAllViews();
            for (final int i = 0; i < this.mAdapter.getCount(); i++) {
                View view = this.mAdapter.getView(i, null, null);
                view.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.ui.widget.tags.SeeMoreTagLayout.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (SeeMoreTagLayout.this.mListener != null) {
                            SeeMoreTagLayout.this.mListener.onItemClick(i);
                        }
                    }
                });
                addView(view);
                this.childRectList.add(new TagRect());
            }
            if (getChildCount() > 0) {
                View seeMoreView = this.mAdapter.getSeeMoreView();
                this.viewSeeMore = seeMoreView;
                addView(seeMoreView);
                this.seeMore = true;
                return;
            }
            return;
        }
        removeAllViews();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        View view;
        int i8 = i3 - i;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        if (getChildCountExceptSeeMore() == 0) {
            i5 = 0;
        } else {
            i5 = 1;
        }
        this.mLineCount = i5;
        if (this.seeMore && (view = this.viewSeeMore) != null) {
            i6 = view.getMeasuredWidth();
            i7 = this.viewSeeMore.getMeasuredHeight();
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (this.seeMoreVisibleAlways && this.seeMoreIndex < 0 && this.mMaxLines == this.mExpandMaxLines) {
            this.seeMoreIndex = getChildCountExceptSeeMore() - 1;
        }
        int i9 = paddingLeft;
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCountExceptSeeMore(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                i10 = Math.max(measuredHeight, i10);
                if (this.seeMoreIndex == i11) {
                    if (i9 + measuredWidth + paddingRight > i8) {
                        paddingTop += this.mLineSpacing + i10;
                        this.mLineCount++;
                        i9 = paddingLeft;
                    }
                    childAt.layout(i9, paddingTop, i9 + measuredWidth, measuredHeight + paddingTop);
                    int i12 = i9 + measuredWidth + this.mTagSpacing;
                    if (i12 + i6 + paddingRight > i8) {
                        paddingTop += this.mLineSpacing + i10;
                        this.mLineCount++;
                    } else {
                        paddingLeft = i12;
                    }
                    View view2 = this.viewSeeMore;
                    if (view2 != null && i6 > 0 && i7 > 0) {
                        view2.layout(paddingLeft, paddingTop, i6 + paddingLeft, i7 + paddingTop);
                        return;
                    }
                    return;
                }
                if (i9 + measuredWidth + paddingRight > i8) {
                    int i13 = this.mLineCount;
                    if (i13 < this.mMaxLines) {
                        paddingTop += this.mLineSpacing + i10;
                        this.mLineCount = i13 + 1;
                        i9 = paddingLeft;
                        i10 = measuredHeight;
                    }
                }
                childAt.layout(i9, paddingTop, i9 + measuredWidth, measuredHeight + paddingTop);
                i9 += measuredWidth + this.mTagSpacing;
            }
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.LayoutParams(getContext(), attributeSet);
    }

    protected int getChildCountExceptSeeMore() {
        if (this.seeMore && this.viewSeeMore != null) {
            return getChildCount() - 1;
        }
        return getChildCount();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void init(Context context, AttributeSet attributeSet, int i) {
        TagCloudConfiguration tagCloudConfiguration = new TagCloudConfiguration(context, attributeSet);
        this.mLineSpacing = tagCloudConfiguration.getLineSpacing();
        this.mTagSpacing = tagCloudConfiguration.getTagSpacing();
        int maxLine = tagCloudConfiguration.getMaxLine();
        this.mMaxLines = maxLine;
        this.mExpandMaxLines = maxLine;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        View view;
        int i8 = i;
        int resolveSize = resolveSize(0, i8);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        if (getChildCountExceptSeeMore() == 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        if (this.seeMore && (view = this.viewSeeMore) != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            this.viewSeeMore.measure(getChildMeasureSpec(i8, paddingLeft + paddingRight, layoutParams.width), getChildMeasureSpec(i2, paddingTop + paddingBottom, layoutParams.height));
            i4 = this.viewSeeMore.getMeasuredWidth();
            i5 = this.viewSeeMore.getMeasuredHeight();
        } else {
            i4 = 0;
            i5 = 0;
        }
        int i9 = paddingLeft;
        int i10 = paddingTop;
        int i11 = 0;
        int i12 = 0;
        boolean z = false;
        while (i11 < getChildCountExceptSeeMore()) {
            View childAt = getChildAt(i11);
            TagRect tagRect = (TagRect) l.y(this.childRectList, i11);
            int i13 = i5;
            ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
            int i14 = i11;
            int i15 = paddingLeft;
            childAt.measure(getChildMeasureSpec(i8, paddingLeft + paddingRight, layoutParams2.width), getChildMeasureSpec(i2, paddingTop + paddingBottom, layoutParams2.height));
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredWidth = childAt.getMeasuredWidth();
            int max = Math.max(measuredHeight, i12);
            if (z) {
                tagRect.setExceed(true);
                i12 = max;
            } else {
                if (i9 + measuredWidth + paddingRight > resolveSize) {
                    if (i3 >= this.mMaxLines) {
                        tagRect.setExceed(true);
                        this.lastLineRects.clear();
                        int i16 = -1;
                        for (int i17 = 0; i17 < l.u(this.childRectList); i17++) {
                            TagRect tagRect2 = (TagRect) l.y(this.childRectList, i17);
                            if (tagRect2.getLine() == this.mMaxLines - 1) {
                                this.lastLineRects.add(tagRect2);
                                if (i16 == -1) {
                                    i16 = i17;
                                }
                            } else if (tagRect2.isExceed() || tagRect2.getLine() >= this.mMaxLines) {
                                break;
                            }
                        }
                        if (l.u(this.lastLineRects) > 0 && i16 != -1) {
                            int i18 = resolveSize - paddingRight;
                            i9 = i15;
                            for (int i19 = 0; i19 < l.u(this.lastLineRects); i19++) {
                                TagRect tagRect3 = (TagRect) l.y(this.lastLineRects, i19);
                                if (i9 + tagRect3.getWidth() + this.mTagSpacing + i4 > i18) {
                                    break;
                                }
                                this.seeMoreIndex = i16 + i19;
                                i9 += tagRect3.getWidth() + this.mTagSpacing;
                            }
                        }
                        i12 = max;
                        z = true;
                    } else {
                        i3++;
                        max = measuredHeight;
                        i7 = i10 + this.mLineSpacing + max;
                        i6 = i15;
                    }
                } else {
                    i6 = i9;
                    i7 = i10;
                }
                tagRect.setRect(i6, i7, i6 + measuredWidth, measuredHeight + i7);
                tagRect.setLine(i3 - 1);
                i9 = i6 + measuredWidth + this.mTagSpacing;
                i10 = i7;
                i12 = max;
            }
            i11 = i14 + 1;
            i8 = i;
            i5 = i13;
            paddingLeft = i15;
        }
        int i20 = i5;
        if (this.seeMoreVisibleAlways && this.mMaxLines == this.mExpandMaxLines && i9 + i4 + paddingRight > resolveSize) {
            i10 += this.mLineSpacing + Math.max(i12, i20);
        }
        setMeasuredDimension(resolveSize, resolveSize(0 + i10 + i12 + paddingBottom, i2));
    }

    public void setAdapter(SeeMoreAdapter seeMoreAdapter) {
        if (this.mAdapter == null) {
            this.mAdapter = seeMoreAdapter;
            if (this.mObserver == null) {
                DataChangeObserver dataChangeObserver = new DataChangeObserver(this);
                this.mObserver = dataChangeObserver;
                SeeMoreAdapter seeMoreAdapter2 = this.mAdapter;
                if (seeMoreAdapter2 != null) {
                    seeMoreAdapter2.registerDataSetObserver(dataChangeObserver);
                }
            }
            drawLayout();
        }
    }

    public SeeMoreTagLayout(Context context) {
        super(context);
        this.seeMoreVisibleAlways = false;
        this.seeMoreIndex = -1;
        this.childRectList = new ArrayList();
        this.lastLineRects = new LinkedList();
        this.mScrolling = false;
        init(context, null, 0);
    }

    public SeeMoreTagLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.seeMoreVisibleAlways = false;
        this.seeMoreIndex = -1;
        this.childRectList = new ArrayList();
        this.lastLineRects = new LinkedList();
        this.mScrolling = false;
        init(context, attributeSet, 0);
    }

    public SeeMoreTagLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.seeMoreVisibleAlways = false;
        this.seeMoreIndex = -1;
        this.childRectList = new ArrayList();
        this.lastLineRects = new LinkedList();
        this.mScrolling = false;
        init(context, attributeSet, i);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = false;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (Math.abs(this.touchDownY - motionEvent.getY()) >= ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                        z = true;
                    }
                    this.mScrolling = z;
                }
            } else {
                this.mScrolling = false;
            }
        } else {
            this.touchDownY = motionEvent.getY();
            this.mScrolling = false;
        }
        return this.mScrolling;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void setItemClickListener(TagCloudLayout.TagItemClickListener tagItemClickListener) {
        this.mListener = tagItemClickListener;
    }

    public void setMaxLines(int i) {
        this.mMaxLines = i;
    }

    public void setSeeMoreVisibility(boolean z) {
        this.seeMoreVisibleAlways = z;
    }

    public BaseAdapter getAdapter() {
        return this.mAdapter;
    }

    public int getLineCount() {
        return this.mLineCount;
    }

    public int getMaxLine() {
        return this.mMaxLines;
    }
}
