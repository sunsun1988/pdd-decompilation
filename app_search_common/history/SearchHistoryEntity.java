package com.xunmeng.pinduoduo.app_search_common.history;

import android.text.TextUtils;
import com.pushsdk.a;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SearchHistoryEntity {
    private final String queryText;
    private final String shownText;
    private final int type;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = this.shownText;
        String str2 = ((SearchHistoryEntity) obj).shownText;
        if (str != null) {
            return l.R(str, str2);
        }
        return str2 == null;
    }

    public SearchHistoryEntity(String str) {
        this(str, a.d, 1);
    }

    public String getQueryText() {
        if (TextUtils.isEmpty(this.queryText)) {
            return this.shownText;
        }
        return this.queryText;
    }

    public int hashCode() {
        String str = this.shownText;
        if (str != null) {
            return l.i(str);
        }
        return 0;
    }

    public boolean isMallQuery() {
        if (this.type == 2) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "SearchHistoryEntity{shownText='" + this.shownText + "', queryText='" + this.queryText + "', type=" + this.type + '}';
    }

    public SearchHistoryEntity(String str, String str2, int i) {
        this.shownText = str;
        this.queryText = str2;
        this.type = i;
    }

    public String getShownText() {
        return this.shownText;
    }

    public int getType() {
        return this.type;
    }
}
