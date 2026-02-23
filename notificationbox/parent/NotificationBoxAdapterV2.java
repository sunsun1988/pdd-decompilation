package com.xunmeng.pinduoduo.notificationbox.parent;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.android.efix.a;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.notificationbox.a.b;
import com.xunmeng.pinduoduo.notificationbox.a.c;
import com.xunmeng.pinduoduo.notificationbox.a.i;
import com.xunmeng.pinduoduo.notificationbox.au;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NotificationBoxAdapterV2 extends AbsBoxMsgAdapter {
    public static a efixTag;
    private com.xunmeng.pinduoduo.notificationbox.a.a currentBinder;
    private c tool;
    private i viewTypeAllocate;

    @Override // com.xunmeng.pinduoduo.notificationbox.parent.AbsBoxMsgAdapter, android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int d;
        e c = d.c(new Object[]{new Integer(i)}, this, efixTag, false, 22527);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int itemViewType = super.getItemViewType(i);
        com.xunmeng.pinduoduo.notificationbox.a.a d2 = this.tool.d(itemViewType);
        this.currentBinder = d2;
        if (d2 != null && (d = d2.d((NotificationItem) l.y(this.list, i), this.viewTypeAllocate)) > 0) {
            return d;
        }
        return itemViewType;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (d.c(new Object[]{viewHolder, new Integer(i)}, this, efixTag, false, 22525).f1422a) {
            return;
        }
        if (this.currentBinder != null && (viewHolder instanceof b) && i >= 0 && i < l.u(this.list)) {
            b bVar = (b) viewHolder;
            bVar.e((NotificationItem) l.y(this.list, i), this.currentBinder.f18373a);
            this.currentBinder.c(bVar, (NotificationItem) l.y(this.list, i));
        }
        recordFirstBind();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        e c = d.c(new Object[]{viewGroup, new Integer(i)}, this, efixTag, false, 22526);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        com.xunmeng.pinduoduo.notificationbox.a.a aVar = this.currentBinder;
        if (aVar == null) {
            aVar = this.tool.d(i);
        }
        if (aVar != null) {
            return aVar.b(LayoutInflater.from(viewGroup.getContext()), viewGroup);
        }
        return onCreateEmptyHolder(viewGroup);
    }

    public NotificationBoxAdapterV2(au auVar) {
        super(auVar);
        this.tool = new c();
        this.viewTypeAllocate = new i();
        this.tool.b();
        Iterator V = l.V(this.tool.c());
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.notificationbox.a.a) V.next()).f18373a = auVar;
        }
    }
}
