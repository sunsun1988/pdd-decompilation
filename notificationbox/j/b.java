package com.xunmeng.pinduoduo.notificationbox.j;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import com.xunmeng.pinduoduo.notificationbox.parent.AbsBoxMsgAdapter;
import com.xunmeng.pinduoduo.util.impr.DefaultOnScreenCalculator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends DefaultOnScreenCalculator {
    @Override // com.xunmeng.pinduoduo.util.impr.DefaultOnScreenCalculator, com.xunmeng.pinduoduo.util.impr.OnScreenCalculator
    public boolean isOnScreen(RecyclerView recyclerView, LinearLayoutManager linearLayoutManager, RecyclerView.Adapter adapter, int i) {
        boolean z;
        int min;
        int max;
        int width;
        List<NotificationItem> data;
        if ((adapter instanceof AbsBoxMsgAdapter) && (data = ((AbsBoxMsgAdapter) adapter).getData()) != null && i >= 0 && i < l.u(data) && ((NotificationItem) l.y(data, i)).hasSubArticles()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return super.isOnScreen(recyclerView, linearLayoutManager, adapter, i);
        }
        View findViewByPosition = linearLayoutManager.findViewByPosition(i);
        if (findViewByPosition == null || findViewByPosition.getWidth() == 0 || findViewByPosition.getHeight() == 0 || recyclerView.getWidth() == 0 || recyclerView.getHeight() == 0) {
            return false;
        }
        int orientation = linearLayoutManager.getOrientation();
        if (orientation != 0) {
            if (orientation != 1) {
                min = 0;
                max = 0;
                width = 0;
            } else {
                min = Math.min(recyclerView.getHeight(), findViewByPosition.getBottom());
                max = Math.max(0, findViewByPosition.getTop());
                width = findViewByPosition.getHeight();
            }
        } else {
            min = Math.min(recyclerView.getWidth(), findViewByPosition.getRight());
            max = Math.max(0, findViewByPosition.getLeft());
            width = findViewByPosition.getWidth();
        }
        if (((min - max) * 1.0f) / width >= 0.12f) {
            return true;
        }
        return false;
    }
}
