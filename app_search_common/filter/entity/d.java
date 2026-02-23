package com.xunmeng.pinduoduo.app_search_common.filter.entity;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class d {
    private transient boolean selected = false;
    private transient boolean selectedTemporary = false;
    public transient boolean isCustom = false;
    public transient boolean fromMidHint = false;

    public abstract String getDisplayText();

    public abstract String getSearchFilterParam();

    public boolean commitSelected(boolean z) {
        if (z) {
            this.selected = this.selectedTemporary;
        } else {
            this.selectedTemporary = this.selected;
        }
        return this.selected;
    }

    public void setTemporarySelected(boolean z) {
        this.selectedTemporary = z;
    }

    public com.xunmeng.pinduoduo.app_search_common.entity.b getIconImage() {
        return null;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public boolean isTemporarySelected() {
        return this.selectedTemporary;
    }
}
