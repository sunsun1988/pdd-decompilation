package com.xunmeng.pinduoduo.timeline.entity;

import com.xunmeng.pinduoduo.basekit.util.q;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class InterestTag {
    public List<String> labelIds;
    public int medalNum;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        InterestTag interestTag = (InterestTag) obj;
        if (this.medalNum != interestTag.medalNum) {
            return false;
        }
        return q.a(this.labelIds, interestTag.labelIds);
    }

    public int hashCode() {
        int i;
        List<String> list = this.labelIds;
        if (list != null) {
            i = list.hashCode();
        } else {
            i = 0;
        }
        return (i * 31) + this.medalNum;
    }

    public InterestTag(List<String> list, int i) {
        this.labelIds = list;
        this.medalNum = i;
    }
}
