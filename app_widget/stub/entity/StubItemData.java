package com.xunmeng.pinduoduo.app_widget.stub.entity;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class StubItemData extends StubItem {
    private int carouselType;
    @SerializedName("click_action_data")
    private com.xunmeng.pinduoduo.app_widget.stub.a.a clickAction;
    private String cornerEffect;
    @SerializedName("dynamic_extra_data")
    private JsonObject dynamicExtraData;
    private int effectFrequency;
    private int effectTimes;
    private int effectType;
    @SerializedName("ext_info")
    private a extInfo;
    @SerializedName("forbid_jump")
    private int forbidJump;
    private boolean hideAfterClick;
    @SerializedName("jump_url")
    private String jumpUrl;
    @SerializedName("last_refresh_time")
    private long lastRefTime;
    @SerializedName("operate_type")
    private String op;
    private int padding;
    private int scrollDuration;
    private String skipSplash;
    private int specialJump;
    private StubCornerMark stubCornerMark;
    @SerializedName("template_list")
    private List<Object> stubScrollInfos;
    @SerializedName("template_data")
    private TemplateEntity templateEntity;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        @SerializedName("rsrc_id")

        /* renamed from: a  reason: collision with root package name */
        public String f8057a;
        @SerializedName("data_identity")
        public String b;
        @SerializedName("client_tracker_data")
        public String c;
        @SerializedName("rsrc_biz_name_expand")
        public String d;
        @SerializedName("rsrc_request_id")
        public String e;
        @SerializedName("special_jump")
        public int f;
        @SerializedName("pull_up_lego_template_url")
        public String g;
        @SerializedName("splash_screen_scene")
        public String h;
        @SerializedName("cache_info")
        public JsonObject i;
    }

    public StubItemData(StubInfo stubInfo, String str, String str2) {
        super(stubInfo, str, str2);
    }

    public StubItemData(StubInfo stubInfo) {
        super(stubInfo);
    }

    public void setCarouselType(int i) {
        this.carouselType = i;
    }

    public void setCornerEffect(String str) {
        this.cornerEffect = str;
    }

    public void setEffectFrequency(int i) {
        this.effectFrequency = i;
    }

    public void setEffectTimes(int i) {
        this.effectTimes = i;
    }

    public void setEffectType(int i) {
        this.effectType = i;
    }

    public void setHideAfterClick(boolean z) {
        this.hideAfterClick = z;
    }

    public void setPadding(int i) {
        this.padding = i;
    }

    public void setScrollDuration(int i) {
        this.scrollDuration = i;
    }

    public void setSkipSplash(String str) {
        this.skipSplash = str;
    }

    public void setSpecialJump(int i) {
        this.specialJump = i;
    }

    public void setStubCornerMark(StubCornerMark stubCornerMark) {
        this.stubCornerMark = stubCornerMark;
    }

    public int getCarouselType() {
        return this.carouselType;
    }

    public com.xunmeng.pinduoduo.app_widget.stub.a.a getClickAction() {
        return this.clickAction;
    }

    public String getCornerEffect() {
        return this.cornerEffect;
    }

    public JsonObject getDynamicExtraData() {
        return this.dynamicExtraData;
    }

    public int getEffectFrequency() {
        return this.effectFrequency;
    }

    public int getEffectTimes() {
        return this.effectTimes;
    }

    public int getEffectType() {
        return this.effectType;
    }

    public a getExtInfo() {
        return this.extInfo;
    }

    public int getForbidJump() {
        return this.forbidJump;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public long getLastRefTime() {
        return this.lastRefTime;
    }

    public String getOp() {
        return this.op;
    }

    public int getPadding() {
        return this.padding;
    }

    public int getScrollDuration() {
        return this.scrollDuration;
    }

    public String getSkipSplash() {
        return this.skipSplash;
    }

    public int getSpecialJump() {
        return this.specialJump;
    }

    public StubCornerMark getStubCornerMark() {
        return this.stubCornerMark;
    }

    public List<Object> getStubScrollInfos() {
        return this.stubScrollInfos;
    }

    public TemplateEntity getTemplateEntity() {
        return this.templateEntity;
    }

    public boolean isHideAfterClick() {
        return this.hideAfterClick;
    }
}
