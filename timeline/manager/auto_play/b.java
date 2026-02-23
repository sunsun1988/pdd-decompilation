package com.xunmeng.pinduoduo.timeline.manager.auto_play;

import android.support.v7.widget.RecyclerView;
import android.util.Pair;
import com.xunmeng.pdd_av_foundation.playcontrol.control.IPlayController;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface b<T> {
    boolean a(int i);

    IPlayController b(RecyclerView.ViewHolder viewHolder);

    Pair<String, T> c(RecyclerView.ViewHolder viewHolder);

    void d(IPlayController iPlayController, T t);

    void e(RecyclerView.ViewHolder viewHolder);
}
