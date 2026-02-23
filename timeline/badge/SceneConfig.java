package com.xunmeng.pinduoduo.timeline.badge;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SceneConfig {
    @SerializedName("scene_cold_startup_interval_time")
    private long sceneColdStartupIntervalTime;
    @SerializedName("scene_page_back_interval_time")
    private long scenePageBackIntervalTime;
    @SerializedName("scene_refresh_interval_time")
    private long sceneRefreshIntervalTime;
    @SerializedName("scene_return_from_background_interval_time")
    private long sceneReturnFromBackgroundIntervalTime;
    @SerializedName("update_count_in_background_interval_time")
    private long updateCountInBackgroundIntervalTime;
    @SerializedName("update_scid_interval_time")
    private long updateScidIntervalTime = 86400000;
    @SerializedName("update_default_self_intro_interval_time")
    private long updateDefaultSelfIntroIntervalTime = 86400000;

    public String toString() {
        return "SceneConfig{sceneRefreshIntervalTime=" + this.sceneRefreshIntervalTime + ", sceneColdStartupIntervalTime=" + this.sceneColdStartupIntervalTime + ", sceneReturnFromBackgroundIntervalTime=" + this.sceneReturnFromBackgroundIntervalTime + ", scenePageBackIntervalTime=" + this.scenePageBackIntervalTime + ", updateScidIntervalTime=" + this.updateScidIntervalTime + '}';
    }

    public void setSceneColdStartupIntervalTime(long j) {
        this.sceneColdStartupIntervalTime = j;
    }

    public void setScenePageBackIntervalTime(long j) {
        this.scenePageBackIntervalTime = j;
    }

    public void setSceneRefreshIntervalTime(long j) {
        this.sceneRefreshIntervalTime = j;
    }

    public void setSceneReturnFromBackgroundIntervalTime(long j) {
        this.sceneReturnFromBackgroundIntervalTime = j;
    }

    public void setUpdateCountInBackgroundIntervalTime(long j) {
        this.updateCountInBackgroundIntervalTime = j;
    }

    public void setUpdateDefaultSelfIntroIntervalTime(long j) {
        this.updateDefaultSelfIntroIntervalTime = j;
    }

    public void setUpdateScidIntervalTime(long j) {
        this.updateScidIntervalTime = j;
    }

    public long getSceneColdStartupIntervalTime() {
        return this.sceneColdStartupIntervalTime;
    }

    public long getScenePageBackIntervalTime() {
        return this.scenePageBackIntervalTime;
    }

    public long getSceneRefreshIntervalTime() {
        return this.sceneRefreshIntervalTime;
    }

    public long getSceneReturnFromBackgroundIntervalTime() {
        return this.sceneReturnFromBackgroundIntervalTime;
    }

    public long getUpdateCountInBackgroundIntervalTime() {
        return this.updateCountInBackgroundIntervalTime;
    }

    public long getUpdateDefaultSelfIntroIntervalTime() {
        return this.updateDefaultSelfIntroIntervalTime;
    }

    public long getUpdateScidIntervalTime() {
        return this.updateScidIntervalTime;
    }
}
