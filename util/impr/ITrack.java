package com.xunmeng.pinduoduo.util.impr;

import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface ITrack {
    List<Trackable> findTrackables(List<Integer> list);

    void track(List<Trackable> list);

    void trackEnd(List<Trackable> list);
}
