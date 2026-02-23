package com.xunmeng.pinduoduo.ui.widget.helper;

import android.graphics.Canvas;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SimpleExtendItemCallback extends ItemTouchHelperExtension.Callback {
    @Override // com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.Callback
    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
        if (f2 != 0.0f && f == 0.0f) {
            super.onChildDraw(canvas, recyclerView, viewHolder, f, f2, i, z);
        }
        if (viewHolder != null && (viewHolder instanceof IExtendHolder)) {
            IExtendHolder iExtendHolder = (IExtendHolder) viewHolder;
            float f3 = -iExtendHolder.getActionWidth();
            if (f < f3) {
                f = f3;
            }
            View normalView = iExtendHolder.getNormalView();
            if (normalView != null) {
                normalView.setTranslationX(f);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.Callback
    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof IExtendHolder) {
            return makeMovementFlags(0, 4);
        }
        return makeMovementFlags(0, 0);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.Callback
    public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        View normalView;
        super.clearView(recyclerView, viewHolder);
        if (viewHolder != null && (viewHolder instanceof IExtendHolder) && (normalView = ((IExtendHolder) viewHolder).getNormalView()) != null) {
            normalView.setTranslationX(0.0f);
        }
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.Callback
    public void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.Callback
    public boolean isLongPressDragEnabled() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.helper.ItemTouchHelperExtension.Callback
    public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        return false;
    }
}
