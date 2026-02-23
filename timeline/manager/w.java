package com.xunmeng.pinduoduo.timeline.manager;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class w {
    private int c;
    private int d;
    private String e;
    private Map<String, Integer> f = new ConcurrentHashMap();

    public int a(DynamicViewEntity dynamicViewEntity) {
        String str;
        DynamicTemplateEntity dynamicTemplateEntity;
        if (dynamicViewEntity != null && (dynamicTemplateEntity = dynamicViewEntity.getDynamicTemplateEntity()) != null) {
            str = g(dynamicTemplateEntity);
            if (TextUtils.isEmpty(str) && NewAppConfig.debuggable()) {
                throw new NullPointerException("DynamicViewTypeManager find null key for view type");
            }
        } else {
            str = null;
        }
        return b(str);
    }

    public w(int i, int i2) {
        this.d = i;
        this.c = i + (i2 <= 0 ? 50 : i2);
        this.e = String.valueOf(System.identityHashCode(this));
    }

    private String g(DynamicTemplateEntity dynamicTemplateEntity) {
        String templateContent = dynamicTemplateEntity.getTemplateContent();
        if (!TextUtils.isEmpty(templateContent)) {
            return String.valueOf(com.xunmeng.pinduoduo.basekit.util.q.c(templateContent));
        }
        return null;
    }

    public int b(String str) {
        if (TextUtils.isEmpty(str)) {
            str = this.e;
        }
        Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f, str);
        if (num != null) {
            return com.xunmeng.pinduoduo.aop_defensor.p.b(num);
        }
        int i = this.d + 1;
        this.d = i;
        int i2 = this.c;
        if (i >= i2) {
            this.d = i2;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, str, Integer.valueOf(this.d));
        return this.d;
    }
}
