package com.xunmeng.pinduoduo.comment_base.music.model;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class VideoEditMusicListResponse {
    @SerializedName("exps")
    private Map exps;
    @SerializedName("has_more")
    public boolean hasMore;
    @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)
    private List<MusicModel> musicModelList;

    public Map getExps() {
        if (this.exps == null) {
            this.exps = new HashMap();
        }
        return this.exps;
    }

    public List<MusicModel> getMusicModelList() {
        if (this.musicModelList == null) {
            this.musicModelList = new ArrayList();
        }
        for (int i = 0; i < l.u(this.musicModelList); i++) {
            if (this.exps != null) {
                ((MusicModel) l.y(this.musicModelList, i)).setMusicExps(this.exps.toString());
            }
        }
        return this.musicModelList;
    }

    public void setExps(Map map) {
        this.exps = map;
    }

    public void setMusicModelList(List<MusicModel> list) {
        this.musicModelList = list;
    }
}
