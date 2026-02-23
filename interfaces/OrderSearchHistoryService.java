package com.xunmeng.pinduoduo.interfaces;

import com.xunmeng.router.ModuleService;
import java.util.List;
import java.util.Observer;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface OrderSearchHistoryService extends ModuleService {
    void add(String str);

    void clear();

    List<String> get();

    boolean isFolded();

    void notifyOnMainThread();

    void readFromCache();

    void registerObserver(Observer observer);

    void setCacheKey(String str);

    void setFolded(boolean z);

    void setMaxHistorySize(int i);

    void unregisterObserver();
}
