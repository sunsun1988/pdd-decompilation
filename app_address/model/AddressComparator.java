package com.xunmeng.pinduoduo.app_address.model;

import com.xunmeng.pinduoduo.entity.AddressEntity;
import java.io.Serializable;
import java.util.Comparator;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class AddressComparator implements Serializable, Comparator<AddressEntity> {
    @Override // java.util.Comparator
    public int compare(AddressEntity addressEntity, AddressEntity addressEntity2) {
        if (addressEntity == addressEntity2) {
            return 0;
        }
        if (addressEntity == null) {
            return -1;
        }
        if (addressEntity2 == null) {
            return 1;
        }
        if (addressEntity.getIs_top() == addressEntity2.getIs_top()) {
            long top_time = addressEntity.getTop_time();
            long top_time2 = addressEntity2.getTop_time();
            if (addressEntity.getIs_top() != 1) {
                if (top_time > top_time2) {
                    return -1;
                }
                if (top_time < top_time2) {
                    return 1;
                }
                long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(addressEntity.getAddress_id());
                long b2 = com.xunmeng.pinduoduo.basekit.commonutil.b.b(addressEntity2.getAddress_id());
                if (b < b2) {
                    return -1;
                }
                return b == b2 ? 0 : 1;
            } else if (top_time > top_time2) {
                return -1;
            } else {
                return top_time == top_time2 ? 0 : 1;
            }
        } else if (addressEntity.getIs_top() == 1) {
            return -1;
        } else {
            return 1;
        }
    }
}
