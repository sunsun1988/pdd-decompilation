package com.xunmeng.pinduoduo.pddmap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface MapChangeListener {
    void onRegionDidChange(boolean z);

    void onRegionIsChanging();

    void onRegionWillChange(boolean z);

    void onViewComplete();

    void onViewStart();
}
