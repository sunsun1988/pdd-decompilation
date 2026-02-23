package com.xunmeng.pinduoduo.notificationbox.entity;

import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PushCoupon {
    private String discount;
    private List<String> tags;

    public PushCoupon(String str, List<String> list) {
        this.discount = str;
        this.tags = list;
    }

    public void setDiscount(String str) {
        this.discount = str;
    }

    public void setTags(List<String> list) {
        this.tags = list;
    }

    public PushCoupon() {
    }

    public String getDiscount() {
        return this.discount;
    }

    public List<String> getTags() {
        return this.tags;
    }
}
