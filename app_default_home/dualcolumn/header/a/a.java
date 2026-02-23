package com.xunmeng.pinduoduo.app_default_home.dualcolumn.header.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.q;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends com.xunmeng.pinduoduo.app_dynamic_view.c.a {
    public int a(DynamicViewEntity dynamicViewEntity, boolean z, int i) {
        String str;
        DynamicTemplateEntity dynamicTemplateEntity;
        if (dynamicViewEntity != null && (dynamicTemplateEntity = dynamicViewEntity.getDynamicTemplateEntity()) != null) {
            str = d(dynamicTemplateEntity, z, i);
            if (TextUtils.isEmpty(str) && NewAppConfig.debuggable()) {
                throw new NullPointerException("DynamicViewTypeManager find null key for view type");
            }
        } else {
            str = null;
        }
        return c(str);
    }

    private String d(DynamicTemplateEntity dynamicTemplateEntity, boolean z, int i) {
        String str;
        String templateContent = dynamicTemplateEntity.getTemplateContent();
        if (!TextUtils.isEmpty(templateContent)) {
            StringBuilder sb = new StringBuilder();
            sb.append(q.c(templateContent));
            sb.append("_");
            if (z) {
                str = "1";
            } else {
                str = "0";
            }
            sb.append(str);
            sb.append("_");
            sb.append(i);
            return sb.toString();
        }
        return null;
    }

    public a(int i, int i2) {
        super(i, i2);
    }
}
