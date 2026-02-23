package com.xunmeng.pinduoduo.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class IconTag {
    @SerializedName("click_notice")
    private String clickNotice;
    private int height;
    @Deprecated
    private long id = -1;
    @SerializedName("tag_series")
    private int tagSeries;
    private String url;
    private int width;

    public static List<IconTag> removeInValidIcon(List<IconTag> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                IconTag iconTag = (IconTag) V.next();
                if (validIconTag(iconTag)) {
                    arrayList.add(iconTag);
                }
            }
        }
        return arrayList;
    }

    public static boolean validIconTag(IconTag iconTag) {
        if (iconTag != null && !TextUtils.isEmpty(iconTag.getUrl()) && iconTag.getWidth() > 0 && iconTag.getHeight() > 0) {
            return true;
        }
        return false;
    }

    public int getHeightInDp() {
        return this.height / 3;
    }

    public int getWidthInDp() {
        return this.width / 3;
    }

    public void setClickNotice(String str) {
        this.clickNotice = str;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setTagSeries(int i) {
        this.tagSeries = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public String getClickNotice() {
        return this.clickNotice;
    }

    public int getHeight() {
        return this.height;
    }

    public long getId() {
        return this.id;
    }

    public int getTagSeries() {
        return this.tagSeries;
    }

    public String getUrl() {
        return this.url;
    }

    public int getWidth() {
        return this.width;
    }
}
