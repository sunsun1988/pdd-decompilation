package com.xunmeng.pinduoduo.chat.chatBiz.conversation.a;

import android.support.v7.widget.RecyclerView;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.ui.widget.IFloatListAdapter;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a extends BaseLoadingListAdapter implements IFloatListAdapter, ITrack {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f10051a;

    public abstract void b();

    public abstract List<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e> c();

    public abstract f d();

    public abstract RecyclerView e();

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f10051a, false, 21317).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
