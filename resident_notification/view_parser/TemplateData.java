package com.xunmeng.pinduoduo.resident_notification.view_parser;

import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class TemplateData {
    @SerializedName("attributes")
    private TemplateAttributes attributes;
    @SerializedName("elements")
    private List<PaintElement> elements;
    @SerializedName("name")
    private String name;

    public List<PaintElement> getElements() {
        List<PaintElement> list = this.elements;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public TemplateAttributes getAttributes() {
        return this.attributes;
    }

    public String getName() {
        return this.name;
    }
}
