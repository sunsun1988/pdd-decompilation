package com.xunmeng.pinduoduo.api_widget;

import android.appwidget.AppWidgetProvider;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class WidgetInfo {
    @SerializedName("biz")
    protected String biz;
    protected transient Class<? extends AppWidgetProvider> clz;
    @SerializedName("clz_name")
    protected String clzName;
    @SerializedName("span_x")
    protected int spanX;
    @SerializedName("span_y")
    protected int spanY;
    @SerializedName("widget_id")
    protected String widgetId;

    public WidgetInfo() {
        this.biz = null;
        this.widgetId = null;
        this.clzName = null;
        this.clz = null;
        this.spanX = 0;
        this.spanY = 0;
    }

    public WidgetInfo(String str, Class<? extends AppWidgetProvider> cls, int i, int i2) {
        this.biz = null;
        this.widgetId = null;
        this.clzName = null;
        this.clz = null;
        this.spanX = 0;
        this.spanY = 0;
        this.biz = null;
        this.widgetId = str;
        this.clzName = cls.getName();
        this.clz = cls;
        this.spanX = i;
        this.spanY = i2;
    }

    public WidgetInfo(String str, String str2, int i, int i2) {
        this.biz = null;
        this.widgetId = null;
        this.clzName = null;
        this.clz = null;
        this.spanX = 0;
        this.spanY = 0;
        this.biz = null;
        this.widgetId = str;
        this.clzName = str2;
        this.clz = null;
        this.spanX = i;
        this.spanY = i2;
    }

    public WidgetInfo(String str, String str2, Class<? extends AppWidgetProvider> cls, int i, int i2) {
        this.biz = null;
        this.widgetId = null;
        this.clzName = null;
        this.clz = null;
        this.spanX = 0;
        this.spanY = 0;
        this.biz = str;
        this.widgetId = str2;
        this.clzName = cls.getName();
        this.clz = cls;
        this.spanX = i;
        this.spanY = i2;
    }

    public WidgetInfo(String str, String str2, String str3, int i, int i2) {
        this.biz = null;
        this.widgetId = null;
        this.clzName = null;
        this.clz = null;
        this.spanX = 0;
        this.spanY = 0;
        this.biz = str;
        this.widgetId = str2;
        this.clzName = str3;
        this.clz = null;
        this.spanX = i;
        this.spanY = i2;
    }

    public void setBiz(String str) {
        this.biz = str;
    }

    public void setClz(Class<? extends AppWidgetProvider> cls) {
        this.clz = cls;
    }

    public void setClzName(String str) {
        this.clzName = str;
    }

    public void setSpanX(int i) {
        this.spanX = i;
    }

    public void setSpanY(int i) {
        this.spanY = i;
    }

    public void setWidgetId(String str) {
        this.widgetId = str;
    }

    public String getBiz() {
        return this.biz;
    }

    public Class<? extends AppWidgetProvider> getClz() {
        return this.clz;
    }

    public String getClzName() {
        return this.clzName;
    }

    public int getSpanX() {
        return this.spanX;
    }

    public int getSpanY() {
        return this.spanY;
    }

    public String getWidgetId() {
        return this.widgetId;
    }
}
