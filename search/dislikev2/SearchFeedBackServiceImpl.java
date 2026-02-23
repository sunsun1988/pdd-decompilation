package com.xunmeng.pinduoduo.search.dislikev2;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.interfaces.ISearchFeedBackService;
import com.xunmeng.pinduoduo.search.s.j;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchFeedBackServiceImpl implements ISearchFeedBackService {
    public static com.android.efix.a efixTag;

    @Override // com.xunmeng.pinduoduo.interfaces.ISearchFeedBackService
    public boolean getDislikeV2Style() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 22691);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        String stringValue = AbTest.getStringValue("ab_search_dislike_v2_69000", "0");
        return l.R("1", stringValue) || l.R("2", stringValue);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.ISearchFeedBackService
    public String getSearchResultRouterUrl(String str, String str2, String str3) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, str3}, this, efixTag, false, 22699);
        if (c.f1422a) {
            return (String) c.b;
        }
        return j.m(str, str2, str3);
    }
}
