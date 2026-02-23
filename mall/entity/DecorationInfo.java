package com.xunmeng.pinduoduo.mall.entity;

import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class DecorationInfo implements Serializable {
    private DecorationContent decorationList;
    private boolean isDecorated;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class DecorationContent implements Serializable {
        private String backgroudImage;

        public void setBackgroudImage(String str) {
            this.backgroudImage = str;
        }

        public String getBackgroudImage() {
            return this.backgroudImage;
        }
    }

    public void setDecorated(boolean z) {
        this.isDecorated = z;
    }

    public void setDecoration(DecorationContent decorationContent) {
        this.decorationList = decorationContent;
    }

    public DecorationContent getDecoration() {
        return this.decorationList;
    }

    public boolean isDecorated() {
        return this.isDecorated;
    }
}
