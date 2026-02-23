package com.xunmeng.pinduoduo.app_dynamic_view.c;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.q;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private int f7276a;
    private int d;
    private String e;
    private android.support.v4.util.a<String, Integer> f = new android.support.v4.util.a<>();

    public int b(DynamicViewEntity dynamicViewEntity) {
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
        return c(str);
    }

    public a(int i, int i2) {
        this.d = i;
        this.f7276a = i + (i2 <= 0 ? 50 : i2);
        this.e = String.valueOf(System.identityHashCode(this));
    }

    private String g(DynamicTemplateEntity dynamicTemplateEntity) {
        String templateContent = dynamicTemplateEntity.getTemplateContent();
        if (!TextUtils.isEmpty(templateContent)) {
            return String.valueOf(q.c(templateContent));
        }
        return null;
    }

    public int c(String str) {
        if (TextUtils.isEmpty(str)) {
            str = this.e;
        }
        Integer num = this.f.get(str);
        if (num != null) {
            return p.b(num);
        }
        int i = this.d + 1;
        this.d = i;
        int i2 = this.f7276a;
        if (i >= i2) {
            this.d = i2;
        }
        this.f.put(str, Integer.valueOf(this.d));
        return this.d;
    }
}
