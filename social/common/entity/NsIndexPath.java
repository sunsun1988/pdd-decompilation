package com.xunmeng.pinduoduo.social.common.entity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NsIndexPath {
    int rowPos;
    int sectionPos;

    public static NsIndexPath patchIndexPath(int i, int i2) {
        NsIndexPath nsIndexPath = new NsIndexPath();
        nsIndexPath.setSectionPos(i);
        nsIndexPath.setRowPos(i2);
        return nsIndexPath;
    }

    public void setRowPos(int i) {
        this.rowPos = i;
    }

    public void setSectionPos(int i) {
        this.sectionPos = i;
    }

    public int getRowPos() {
        return this.rowPos;
    }

    public int getSectionPos() {
        return this.sectionPos;
    }
}
