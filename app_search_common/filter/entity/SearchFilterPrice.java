package com.xunmeng.pinduoduo.app_search_common.filter.entity;

import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SearchFilterPrice extends d {
    private static final long serialVersionUID = 822037256318215058L;
    private String desc;
    private long end;
    private long start;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchFilterPrice)) {
            return false;
        }
        SearchFilterPrice searchFilterPrice = (SearchFilterPrice) obj;
        return this.start == searchFilterPrice.start && this.end == searchFilterPrice.end;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
    public String getDisplayText() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.start);
        if (this.end == -1) {
            sb.append(ImString.getString((int) R.string.app_search_common_search_filter_text_default));
        } else {
            sb.append('-');
            sb.append(this.end);
        }
        return sb.toString();
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
    public String getSearchFilterParam() {
        if (this.isCustom) {
            return "price," + this.start + "," + this.end + ",custom";
        }
        return "price," + this.start + "," + this.end;
    }

    public int hashCode() {
        long j = this.start;
        long j2 = this.end;
        return (((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return "SearchFilterPrice{start=" + this.start + ", end=" + this.end + '}';
    }

    public SearchFilterPrice(long j, long j2) {
        this.start = j;
        this.end = j2;
    }

    public SearchFilterPrice(long j, long j2, String str) {
        this.start = j;
        this.end = j2;
        this.desc = str;
    }

    public SearchFilterPrice(boolean z) {
        this.isCustom = z;
        this.start = 0L;
        this.end = -1L;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setEnd(long j) {
        this.end = j;
    }

    public void setStart(long j) {
        this.start = j;
    }

    public SearchFilterPrice() {
    }

    public String getDesc() {
        return this.desc;
    }

    public long getEnd() {
        return this.end;
    }

    public long getStart() {
        return this.start;
    }
}
