package com.xunmeng.pinduoduo.search.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.BaseAdapter;
import com.xunmeng.pinduoduo.search.s.o;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchTagCloudLayout extends TagCloudLayout {
    private BaseAdapter b;
    private TagCloudLayout.TagItemClickListener c;
    private int d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(int i, View view) {
        TagCloudLayout.TagItemClickListener tagItemClickListener = this.c;
        if (tagItemClickListener != null) {
            tagItemClickListener.onItemClick(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout, com.xunmeng.pinduoduo.ui.widget.tags.ITagLayout
    public void drawLayout() {
        int count;
        View view;
        BaseAdapter baseAdapter = this.b;
        if (baseAdapter != null && (count = baseAdapter.getCount()) != 0) {
            int childCount = getChildCount();
            this.d = childCount;
            if (childCount > count) {
                removeViews(count, childCount - count);
            }
            for (final int i = 0; i < count; i++) {
                BaseAdapter baseAdapter2 = this.b;
                if (i < this.d) {
                    view = getChildAt(i);
                } else {
                    view = null;
                }
                View view2 = baseAdapter2.getView(i, view, this);
                view2.setOnClickListener(new View.OnClickListener(this, i) { // from class: com.xunmeng.pinduoduo.search.widgets.a

                    /* renamed from: a  reason: collision with root package name */
                    private final SearchTagCloudLayout f20505a;
                    private final int b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        this.f20505a.a(this.b, view3);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f20505a = this;
                        this.b = i;
                    }
                });
                if (i >= this.d) {
                    addView(view2);
                }
            }
            return;
        }
        removeAllViews();
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout
    public void setAdapter(BaseAdapter baseAdapter) {
        this.b = baseAdapter;
        super.setAdapter(baseAdapter);
    }

    public SearchTagCloudLayout(Context context) {
        super(context);
        this.d = 0;
    }

    public SearchTagCloudLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 0;
    }

    public SearchTagCloudLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int min;
        if (o.f()) {
            min = getChildCount();
        } else {
            min = Math.min(this.d, getChildCount());
        }
        for (int i5 = 0; i5 < min; i5++) {
            getChildAt(i5).layout(0, 0, 0, 0);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout
    public void setItemClickListener(TagCloudLayout.TagItemClickListener tagItemClickListener) {
        this.c = tagItemClickListener;
    }
}
