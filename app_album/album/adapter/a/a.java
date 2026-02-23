package com.xunmeng.pinduoduo.app_album.album.adapter.a;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.app_album.album.a.d;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    private boolean f6849a;

    public a(boolean z) {
        this.f6849a = z;
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i;
        int i2;
        int i3;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            i = adapter.getItemCount();
        } else {
            i = 0;
        }
        if (this.f6849a) {
            i2 = d.d;
        } else {
            i2 = d.c;
        }
        if (childAdapterPosition == 0) {
            if (this.f6849a) {
                i2 = d.e;
            }
            rect.set(i2, 0, 0, 0);
        } else if (childAdapterPosition == i - 1) {
            if (this.f6849a) {
                i3 = d.e;
            } else {
                i3 = i2;
            }
            rect.set(i2, 0, i3, 0);
        } else {
            rect.set(i2, 0, 0, 0);
        }
    }
}
