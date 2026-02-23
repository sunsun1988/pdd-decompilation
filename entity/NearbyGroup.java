package com.xunmeng.pinduoduo.entity;

import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class NearbyGroup {
    public String bubble;
    private String goods_id;
    public List<GroupDetail> list;
    public long total;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class GroupDetail {
        public String avatar;
        public String group_order_id;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface NearByGroupContainer {
        boolean checkCustomNumber(int i);

        String getGoodsId();

        NearbyGroup getNearbyGroup();

        void setNearbyGroup(NearbyGroup nearbyGroup);
    }
}
