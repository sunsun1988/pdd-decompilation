package com.xunmeng.pinduoduo.timeline.entity;

import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class FriendScrolledTrackable extends Trackable<Friend> {
    private int idx;

    public FriendScrolledTrackable(Friend friend, int i) {
        super(friend);
        setIdx(i);
    }

    private void setIdx(int i) {
        this.idx = i;
    }

    public int getIdx() {
        return this.idx;
    }
}
