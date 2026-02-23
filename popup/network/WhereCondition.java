package com.xunmeng.pinduoduo.popup.network;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class WhereCondition {
    private static final String TAG = "UniPopup.WhereCondition";
    @SerializedName("pop_ways")
    public Set<Integer> channels;
    @SerializedName("modules")
    public List<String> modules;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        private List<String> e;
        private Set<Integer> f;

        public a a(int i) {
            this.f = new HashSet(Collections.singletonList(Integer.valueOf(i)));
            return this;
        }

        public WhereCondition d() {
            WhereCondition whereCondition = new WhereCondition();
            whereCondition.modules = this.e;
            whereCondition.channels = this.f;
            return whereCondition;
        }

        public a b(Set<Integer> set) {
            this.f = set;
            return this;
        }

        public a c(List<String> list) {
            this.e = list;
            return this;
        }
    }

    public boolean inWhereCondition(PopupEntity popupEntity) {
        List<String> list = this.modules;
        if (list != null && !list.contains(popupEntity.getModuleId())) {
            return false;
        }
        Set<Integer> set = this.channels;
        if (set != null) {
            return set.contains(Integer.valueOf(popupEntity.getChannel()));
        }
        return true;
    }
}
