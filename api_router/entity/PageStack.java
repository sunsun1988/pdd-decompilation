package com.xunmeng.pinduoduo.api_router.entity;

import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.a.a;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PageStack {
    public static final int KEY_PAGE_HASH = 3;
    public static final int KEY_PAGE_ID = 1;
    public static final int KEY_PAGE_MASK = 7;
    public static final int KEY_PAGE_ROUTE_PATH = 5;
    public static final int KEY_PAGE_SN = 6;
    public static final int KEY_PAGE_TITLE = 2;
    public static final int KEY_PAGE_TYPE = 0;
    public static final int KEY_PAGE_URL = 4;
    private String activityName;
    public long createTime;
    public boolean finished;
    public long hideTime;
    public String mBusinessTag;
    private boolean pageMask;
    private String pageSn;
    public int page_hash;
    public String page_id;
    public String page_title;
    public String page_type;
    public String page_url;
    private List<String> pathList;
    private transient SparseArray<PageStack> tabs;

    public boolean checkPageStrategy(String str, String str2, boolean z) {
        if (str == null && TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str2 != null && str2.startsWith("/")) {
            str2 = i.a(str2, 1);
        }
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(this.page_url)) {
            try {
                String path = Uri.parse(this.page_url).getPath();
                if (path != null && path.startsWith("/")) {
                    path = path.substring(1);
                }
                if (TextUtils.equals(path, str2)) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return !z && TextUtils.equals(this.page_type, str);
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof PageStack) && ((PageStack) obj).page_hash == this.page_hash;
    }

    public void setProperty(int i, int i2) {
        if (i == 3) {
            this.page_hash = i2;
        } else if (i == 7) {
            boolean z = true;
            if (i2 != 1) {
                z = false;
            }
            this.pageMask = z;
        }
    }

    public boolean checkPageStrategyPath(List<String> list) {
        List<String> list2 = this.pathList;
        if (list2 != null && list != null) {
            Iterator V = l.V(list2);
            while (V.hasNext()) {
                String str = (String) V.next();
                if (!TextUtils.isEmpty(str)) {
                    Iterator V2 = l.V(list);
                    while (V2.hasNext()) {
                        if (l.R(str, (String) V2.next())) {
                            return true;
                        }
                    }
                    continue;
                }
            }
        }
        return false;
    }

    public int getTabIndex(String str, String str2) {
        SparseArray<PageStack> sparseArray = this.tabs;
        if (sparseArray != null && sparseArray.size() != 0) {
            int size = this.tabs.size();
            for (int i = 0; i < size; i++) {
                PageStack valueAt = this.tabs.valueAt(i);
                if (valueAt != null && valueAt.checkPageStrategy(str, str2, false)) {
                    return i;
                }
            }
        }
        return 0;
    }

    public SparseArray<PageStack> putTab(int i, PageStack pageStack) {
        if (this.tabs == null) {
            this.tabs = new SparseArray<>();
        }
        this.tabs.put(i, pageStack);
        return this.tabs;
    }

    public void setProperty(int i, String str) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i == 6) {
                            if (str != null && !l.R(str, this.pageSn)) {
                                this.pageSn = str;
                                notifyUpdate();
                                return;
                            }
                            this.pageSn = str;
                            return;
                        }
                        return;
                    }
                    this.page_url = str;
                    return;
                }
                this.page_title = str;
                return;
            }
            this.page_id = str;
            return;
        }
        this.page_type = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PageStack {");
        sb.append("activityName='" + this.activityName + "', page_type='" + this.page_type + "', page_url='" + this.page_url + "', page_id='" + this.page_id + "', page_hash=" + this.page_hash);
        if (!TextUtils.isEmpty(this.page_title)) {
            sb.append(", page_title='");
            sb.append(this.page_title);
            sb.append('\'');
        }
        if (this.pathList != null) {
            sb.append(", pathList=");
            sb.append(this.pathList);
        }
        if (!TextUtils.isEmpty(this.pageSn)) {
            sb.append(", pageSn='");
            sb.append(this.pageSn);
            sb.append('\'');
        }
        if (this.tabs != null) {
            sb.append(", tabs=");
            sb.append(this.tabs);
        }
        sb.append(", pageMask=");
        sb.append(this.pageMask);
        sb.append("}");
        return sb.toString();
    }

    public boolean checkPageStrategy(String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.page_type)) {
            return TextUtils.equals(str, this.page_type);
        }
        return false;
    }

    public boolean checkPageStrategyPath(String str) {
        return checkPageStrategyPath(Collections.singletonList(str));
    }

    public void notifyUpdate() {
        a.a().h(this);
    }

    public String getActivityName() {
        return this.activityName;
    }

    public int getPageHash() {
        return this.page_hash;
    }

    public String getPageId() {
        return this.page_id;
    }

    public String getPageSn() {
        return this.pageSn;
    }

    public String getPageTitle() {
        return this.page_title;
    }

    public String getPageType() {
        return this.page_type;
    }

    public String getPageUrl() {
        return this.page_url;
    }

    public List<String> getPathList() {
        return this.pathList;
    }

    public SparseArray<PageStack> getTabs() {
        return this.tabs;
    }

    public int hashCode() {
        return this.page_hash;
    }

    public boolean isMask() {
        return this.pageMask;
    }

    public void setActivityName(String str) {
        this.activityName = str;
    }

    public void setPathList(List<String> list) {
        this.pathList = list;
    }

    public void setTabs(SparseArray<PageStack> sparseArray) {
        this.tabs = sparseArray;
    }
}
