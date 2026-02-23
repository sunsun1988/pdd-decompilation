package com.xunmeng.pinduoduo.web_network_tool.rule;

import com.xunmeng.pinduoduo.web_network_tool.c;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface WebNetToolRuleControl {
    boolean shouldInterceptByTitan(c cVar, String str, String str2);

    boolean shouldInterceptResourceTypeByTitan(String str);

    boolean shouldReload(c cVar);

    boolean shouldUseLongLink(c cVar);
}
