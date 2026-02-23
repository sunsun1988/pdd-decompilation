package com.xunmeng.pinduoduo.arch.vita.database.access;

import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface VitaAccessDao {
    public static final String TAG = "Vita.VitaAccessDao";

    List<VitaAccessInfo> getByCompId(String str);

    VitaAccessInfo getByCompIdVersion(String str, String str2);

    void insert(VitaAccessInfo vitaAccessInfo);

    void insertAll(List<VitaAccessInfo> list);

    List<VitaAccessInfo> loadAll();

    void updateAll(Set<com.xunmeng.pinduoduo.arch.vita.a.a> set);
}
