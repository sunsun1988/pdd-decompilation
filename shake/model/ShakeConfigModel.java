package com.xunmeng.pinduoduo.shake.model;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ShakeConfigModel {
    @SerializedName("shake_gif_bg")
    private String shakeGifBg;
    @SerializedName("shake_sound_url")
    private String shakeSoundUrl;
    @SerializedName("shake_gif")
    private String shakeGif = "https://pinduoduoimg.yangkeduo.com/mobile-subjects/2020-05-26/e76c83b6-d6ab-427c-93a8-e52c62b3d4b0.gif";
    @SerializedName("request_timeout")
    private long requestTimeout = VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT;
    @SerializedName("default_silence_period")
    private long defaultSilencePeriod = 1000;
    @SerializedName("shake_sensitivity")
    private int shakeSensitivity = 1;
    @SerializedName("error_content")
    private String errorContent = ImString.get(R.string.shake_popup_error_content);
    @SerializedName("error_button")
    private String errorButton = ImString.get(R.string.shake_popup_retry_later);
    @SerializedName("ack_popup_count")
    private int ackPopupCount = 5;
    @SerializedName("ack_check_timeout")
    private int ackCheckTimeout = 1000;
    @SerializedName("ack_check_frequency")
    private float ackCheckFrequency = 3.0f;
    @SerializedName("second_shake_gifs")
    private List<String> secondShakeGifs = new ArrayList();
    @SerializedName("ignore_queries")
    private List<String> ignoreQueries = new ArrayList();

    public void setAckCheckFrequency(float f) {
        this.ackCheckFrequency = f;
    }

    public void setAckCheckTimeout(int i) {
        this.ackCheckTimeout = i;
    }

    public void setAckPopupCount(int i) {
        this.ackPopupCount = i;
    }

    public void setDefaultSilencePeriod(long j) {
        this.defaultSilencePeriod = j;
    }

    public void setErrorButton(String str) {
        this.errorButton = str;
    }

    public void setErrorContent(String str) {
        this.errorContent = str;
    }

    public void setIgnoreQueries(List<String> list) {
        this.ignoreQueries = list;
    }

    public void setRequestTimeout(long j) {
        this.requestTimeout = j;
    }

    public void setSecondShakeGifs(List<String> list) {
        this.secondShakeGifs = list;
    }

    public void setShakeGif(String str) {
        this.shakeGif = str;
    }

    public void setShakeGifBg(String str) {
        this.shakeGifBg = str;
    }

    public void setShakeSensitivity(int i) {
        this.shakeSensitivity = i;
    }

    public void setShakeSoundUrl(String str) {
        this.shakeSoundUrl = str;
    }

    public float getAckCheckFrequency() {
        return this.ackCheckFrequency;
    }

    public int getAckCheckTimeout() {
        return this.ackCheckTimeout;
    }

    public int getAckPopupCount() {
        return this.ackPopupCount;
    }

    public long getDefaultSilencePeriod() {
        return this.defaultSilencePeriod;
    }

    public String getErrorButton() {
        return this.errorButton;
    }

    public String getErrorContent() {
        return this.errorContent;
    }

    public List<String> getIgnoreQueries() {
        return this.ignoreQueries;
    }

    public long getRequestTimeout() {
        return this.requestTimeout;
    }

    public List<String> getSecondShakeGifs() {
        return this.secondShakeGifs;
    }

    public String getShakeGif() {
        return this.shakeGif;
    }

    public String getShakeGifBg() {
        return this.shakeGifBg;
    }

    public int getShakeSensitivity() {
        return this.shakeSensitivity;
    }

    public String getShakeSoundUrl() {
        return this.shakeSoundUrl;
    }
}
