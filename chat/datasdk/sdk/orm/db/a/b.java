package com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.MsgSugarRecord;
import java.util.Collection;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface b {
    <T> int a(Class<T> cls, String str, String... strArr);

    <T> void b(Collection<T> collection);

    <T> void c(Collection<T> collection);

    <T> int d(Collection<T> collection);

    <T> T e(Class<T> cls, Long l);

    <T> List<T> f(Class<T> cls, String str, String[] strArr, String str2, String str3, String str4);

    boolean k(Long l, MsgSugarRecord msgSugarRecord);

    long m(MsgSugarRecord msgSugarRecord);

    long n(MsgSugarRecord msgSugarRecord);

    long o(Long l, MsgSugarRecord msgSugarRecord);
}
