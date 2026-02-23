package com.xunmeng.pinduoduo.classification.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class TitleHeaderEntity implements h, Serializable {
    @Deprecated
    public static final int OPT_TYPE_BRAND_DISCOUNT = 1;
    private static final long serialVersionUID = 897562295045255992L;
    @SerializedName("icon_url")
    private String iconUrl;
    @SerializedName("link_text")
    private String linkText;
    @SerializedName("link_url")
    private String linkUrl;
    private transient int mTitlePos;
    private transient String mainOptId;
    @SerializedName("opt_id")
    private String optId;
    @SerializedName(alternate = {"banner_name"}, value = "opt_name")
    private String optName;
    @SerializedName("opt_type")
    private int optType;
    @SerializedName("refer_tab")
    private String referTab;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TitleHeaderEntity titleHeaderEntity = (TitleHeaderEntity) obj;
        return q.a(getOptId(), titleHeaderEntity.getOptId()) && q.a(getOptName(), titleHeaderEntity.getOptName());
    }

    public int hashCode() {
        return q.c(getOptId(), getOptName());
    }

    public static boolean isValidOptName(h hVar) {
        if (hVar == null) {
            return false;
        }
        return !TextUtils.isEmpty(hVar.getOptName());
    }

    public static TitleHeaderEntity newInstance(h hVar, int i, String str) {
        return new TitleHeaderEntity(hVar, i, str);
    }

    public TitleHeaderEntity(h hVar, int i, String str) {
        this.iconUrl = hVar.getIconUrl();
        this.linkUrl = hVar.getLinkUrl();
        this.linkText = hVar.getLinkText();
        this.optName = hVar.getOptName();
        this.optId = hVar.getOptId();
        this.optType = hVar.getOptType();
        this.referTab = hVar.getReferTab();
        this.mTitlePos = i;
        this.mainOptId = str;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setLinkText(String str) {
        this.linkText = str;
    }

    public void setMainOptId(String str) {
        this.mainOptId = str;
    }

    public void setOptId(String str) {
        this.optId = str;
    }

    public void setOptName(String str) {
        this.optName = str;
    }

    public void setReferTab(String str) {
        this.referTab = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setTitlePos(int i) {
        this.mTitlePos = i;
    }

    public TitleHeaderEntity() {
    }

    @Override // com.xunmeng.pinduoduo.classification.entity.h
    public String getIconUrl() {
        return this.iconUrl;
    }

    @Override // com.xunmeng.pinduoduo.classification.entity.h
    public String getLinkText() {
        return this.linkText;
    }

    @Override // com.xunmeng.pinduoduo.classification.entity.h
    public String getLinkUrl() {
        return this.linkUrl;
    }

    public String getMainOptId() {
        return this.mainOptId;
    }

    @Override // com.xunmeng.pinduoduo.classification.entity.h
    public String getOptId() {
        return this.optId;
    }

    @Override // com.xunmeng.pinduoduo.classification.entity.h
    public String getOptName() {
        return this.optName;
    }

    @Override // com.xunmeng.pinduoduo.classification.entity.h
    public int getOptType() {
        return this.optType;
    }

    @Override // com.xunmeng.pinduoduo.classification.entity.h
    public String getReferTab() {
        return this.referTab;
    }

    public int getTitlePos() {
        return this.mTitlePos;
    }
}
