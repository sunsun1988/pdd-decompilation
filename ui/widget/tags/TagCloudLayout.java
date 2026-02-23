package com.xunmeng.pinduoduo.ui.widget.tags;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TagCloudLayout extends ViewGroup implements ITagLayout {
    private boolean disableItemClick;
    private BaseAdapter mAdapter;
    private int mContentAlign;
    private int mLayoutChildCount;
    protected int mLineCount;
    protected int mLineSpacing;
    private TagItemClickListener mListener;
    protected int mMaxLines;
    private DataChangeObserver mObserver;
    protected int mTagSpacing;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface TagItemClickListener {
        void onItemClick(int i);
    }

    private void onLayoutContentLeft(int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        if (getChildCount() == 0) {
            i5 = 0;
        } else {
            i5 = 1;
        }
        this.mLineCount = i5;
        this.mLayoutChildCount = 0;
        int i7 = paddingLeft;
        int i8 = 0;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                i8 = Math.max(measuredHeight, i8);
                if (i7 + measuredWidth + paddingRight > i6) {
                    int i10 = this.mLineCount;
                    if (i10 < this.mMaxLines) {
                        paddingTop += this.mLineSpacing + i8;
                        this.mLineCount = i10 + 1;
                        i7 = paddingLeft;
                        i8 = measuredHeight;
                    } else {
                        return;
                    }
                }
                childAt.layout(i7, paddingTop, i7 + measuredWidth, measuredHeight + paddingTop);
                i7 += measuredWidth + this.mTagSpacing;
                this.mLayoutChildCount++;
            }
        }
    }

    private void init(Context context, AttributeSet attributeSet, int i) {
        TagCloudConfiguration tagCloudConfiguration = new TagCloudConfiguration(context, attributeSet);
        this.mLineSpacing = tagCloudConfiguration.getLineSpacing();
        this.mTagSpacing = tagCloudConfiguration.getTagSpacing();
        this.mMaxLines = tagCloudConfiguration.getMaxLine();
        this.disableItemClick = tagCloudConfiguration.isDisableItemClick();
        if (l.R("center", tagCloudConfiguration.getContentAlign())) {
            this.mContentAlign = 1;
        } else if (l.R("right", tagCloudConfiguration.getContentAlign())) {
            this.mContentAlign = 2;
        } else {
            this.mContentAlign = 0;
        }
    }

    private void onLayoutContentCenterOrRight(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        LinkedList linkedList;
        int i6;
        int i7 = i3 - i;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        if (getChildCount() == 0) {
            i5 = 0;
        } else {
            i5 = 1;
        }
        this.mLineCount = i5;
        this.mLayoutChildCount = 0;
        SparseArray sparseArray = new SparseArray();
        int i8 = paddingLeft;
        int i9 = 0;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                i9 = Math.max(measuredHeight, i9);
                if (i8 + measuredWidth + paddingRight > i7) {
                    int i11 = this.mLineCount;
                    if (i11 >= this.mMaxLines) {
                        break;
                    }
                    this.mLineCount = i11 + 1;
                    i8 = paddingLeft;
                    i9 = measuredHeight;
                }
                i8 += measuredWidth + this.mTagSpacing;
                LinkedList linkedList2 = (LinkedList) sparseArray.get(this.mLineCount);
                if (linkedList2 == null) {
                    linkedList2 = new LinkedList();
                    sparseArray.put(this.mLineCount - 1, linkedList2);
                }
                linkedList2.add(childAt);
                sparseArray.put(this.mLineCount, linkedList2);
                this.mLayoutChildCount++;
            }
        }
        for (int i12 = 0; i12 < this.mLineCount && (linkedList = (LinkedList) sparseArray.get(i12)) != null && l.w(linkedList) != 0; i12++) {
            int w = (l.w(linkedList) - 1) * this.mTagSpacing;
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                w += ((View) it.next()).getMeasuredWidth();
            }
            if (z) {
                i6 = (i7 - w) / 2;
            } else {
                i6 = (i7 - w) - paddingRight;
            }
            int paddingTop = getPaddingTop() + ((this.mLineSpacing + i9) * i12);
            Iterator it2 = linkedList.iterator();
            int i13 = 0;
            int i14 = 0;
            while (it2.hasNext()) {
                View view = (View) it2.next();
                int i15 = (this.mTagSpacing * i13) + i6 + i14;
                view.layout(i15, paddingTop, view.getMeasuredWidth() + i15, paddingTop + i9);
                i14 += view.getMeasuredWidth();
                i13++;
            }
        }
    }

    public void drawLayout() {
        BaseAdapter baseAdapter = this.mAdapter;
        if (baseAdapter != null && baseAdapter.getCount() != 0) {
            removeAllViews();
            for (final int i = 0; i < this.mAdapter.getCount(); i++) {
                View view = this.mAdapter.getView(i, null, this);
                if (!this.disableItemClick) {
                    view.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            if (TagCloudLayout.this.mListener != null) {
                                TagCloudLayout.this.mListener.onItemClick(i);
                            }
                        }
                    });
                }
                addView(view);
            }
            return;
        }
        removeAllViews();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int i5 = this.mContentAlign;
        if (i5 != 1 && i5 != 2) {
            onLayoutContentLeft(i, i2, i3, i4);
            return;
        }
        if (i5 == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        onLayoutContentCenterOrRight(z2, i, i2, i3, i4);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int resolveSize = resolveSize(0, i);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        if (getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        int i4 = paddingLeft;
        int i5 = paddingTop;
        int i6 = 0;
        int i7 = 0;
        while (i6 < getChildCount()) {
            View childAt = getChildAt(i6);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            int i8 = paddingLeft;
            childAt.measure(getChildMeasureSpec(i, paddingLeft + paddingRight, layoutParams.width), getChildMeasureSpec(i2, paddingTop + paddingBottom, layoutParams.height));
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredWidth = childAt.getMeasuredWidth();
            i7 = Math.max(measuredHeight, i7);
            if (i4 + measuredWidth + paddingRight > resolveSize) {
                if (i3 < this.mMaxLines) {
                    i5 += this.mLineSpacing + i7;
                    i3++;
                    i4 = i8;
                } else {
                    i6++;
                    paddingLeft = i8;
                }
            } else {
                measuredHeight = i7;
            }
            i4 += measuredWidth + this.mTagSpacing;
            i7 = measuredHeight;
            i6++;
            paddingLeft = i8;
        }
        setMeasuredDimension(resolveSize, resolveSize(0 + i5 + i7 + paddingBottom, i2));
    }

    public void setAdapter(BaseAdapter baseAdapter) {
        if (this.mAdapter == null) {
            this.mAdapter = baseAdapter;
            if (this.mObserver == null) {
                DataChangeObserver dataChangeObserver = new DataChangeObserver(this);
                this.mObserver = dataChangeObserver;
                BaseAdapter baseAdapter2 = this.mAdapter;
                if (baseAdapter2 != null) {
                    baseAdapter2.registerDataSetObserver(dataChangeObserver);
                }
            }
            drawLayout();
        }
    }

    public void setTagCloudConfiguration(TagCloudConfiguration tagCloudConfiguration) {
        if (tagCloudConfiguration == null) {
            return;
        }
        this.mLineSpacing = tagCloudConfiguration.getLineSpacing();
        this.mTagSpacing = tagCloudConfiguration.getTagSpacing();
        this.mMaxLines = tagCloudConfiguration.getMaxLine();
        drawLayout();
    }

    public TagCloudLayout(Context context) {
        super(context);
        this.disableItemClick = false;
        init(context, null, 0);
    }

    public TagCloudLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.disableItemClick = false;
        init(context, attributeSet, 0);
    }

    public TagCloudLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.disableItemClick = false;
        init(context, attributeSet, i);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void setContentAlign(int i) {
        this.mContentAlign = i;
    }

    public void setDisableItemClick(boolean z) {
        this.disableItemClick = z;
    }

    public void setItemClickListener(TagItemClickListener tagItemClickListener) {
        this.mListener = tagItemClickListener;
    }

    public void setLineSpacing(int i) {
        this.mLineSpacing = i;
    }

    public void setMaxLines(int i) {
        this.mMaxLines = i;
    }

    public void setTagSpacing(int i) {
        this.mTagSpacing = i;
    }

    public BaseAdapter getAdapter() {
        return this.mAdapter;
    }

    public int getContentAlign() {
        return this.mContentAlign;
    }

    public int getLayoutChildCount() {
        return this.mLayoutChildCount;
    }

    public int getLineCount() {
        return this.mLineCount;
    }

    public int getMaxLines() {
        return this.mMaxLines;
    }
}
