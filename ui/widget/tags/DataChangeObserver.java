package com.xunmeng.pinduoduo.ui.widget.tags;

import android.database.DataSetObserver;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class DataChangeObserver extends DataSetObserver {
    private ITagLayout tagLayout;

    @Override // android.database.DataSetObserver
    public void onChanged() {
        this.tagLayout.drawLayout();
    }

    public DataChangeObserver(ITagLayout iTagLayout) {
        this.tagLayout = iTagLayout;
    }
}
