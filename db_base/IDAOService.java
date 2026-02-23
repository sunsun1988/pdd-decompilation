package com.xunmeng.pinduoduo.db_base;

import android.content.Context;
import com.xunmeng.router.ModuleService;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface IDAOService extends ModuleService {
    <T> T getDAO(Class<T> cls);

    <T> T getDAO(Class<T> cls, String str);

    <T> T getDAO(Class<T> cls, String str, boolean z, boolean z2);

    @Deprecated
    void init(Context context);

    void setDebugCatch(boolean z);
}
