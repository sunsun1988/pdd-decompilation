package com.xunmeng.pinduoduo.arch.vita.client;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class QueryResp implements Serializable {
    private static final long serialVersionUID = 4529941730127890382L;
    @SerializedName("help_msg")
    private String helpMsg;
    @SerializedName("latest")
    private List<RemoteComponentInfo> latestComponents = new ArrayList();
    @SerializedName("indices")
    private List<OfflineIndexComponentInfo> indices = new ArrayList();
    @SerializedName("abandon_list")
    private List<String> abandonList = new ArrayList();

    public String toString() {
        return "QueryResp{latestComponents=" + this.latestComponents + ", indices=" + this.indices + ", abandonList=" + this.abandonList + ", helpMsg='" + this.helpMsg + "'}";
    }

    public void setAbandonList(List<String> list) {
        this.abandonList = list;
    }

    public void setHelpMsg(String str) {
        this.helpMsg = str;
    }

    public void setIndices(List<OfflineIndexComponentInfo> list) {
        this.indices = list;
    }

    public void setLatestComponents(List<RemoteComponentInfo> list) {
        this.latestComponents = list;
    }

    public List<String> getAbandonList() {
        return this.abandonList;
    }

    public String getHelpMsg() {
        return this.helpMsg;
    }

    public List<OfflineIndexComponentInfo> getIndices() {
        return this.indices;
    }

    public List<RemoteComponentInfo> getLatestComponents() {
        return this.latestComponents;
    }
}
