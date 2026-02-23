package com.xunmeng.pinduoduo.number.api;

import com.xunmeng.router.GlobalService;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface PhoneNumberService extends GlobalService {
    c getFuzzyNumber(int i);

    void getFuzzyNumber(int i, b<c> bVar);

    List<String> getLocalNumber(int i);

    NumberStatus getStatus(int i);

    void init(int i);

    Map<String, String> oneKeyBind(int i, int i2);

    void oneKeyBind(int i, int i2, b<Map<String, String>> bVar);

    Map<String, String> oneKeyLogin(int i, int i2);

    void oneKeyLogin(int i, int i2, b<Map<String, String>> bVar);
}
