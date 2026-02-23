package com.xunmeng.pinduoduo.timeline.moment_feed.entity;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    @SerializedName("rec_cursor")

    /* renamed from: a  reason: collision with root package name */
    public JsonObject f23703a;
    @SerializedName("timeline_list")
    private List<C0906a> e;
    private transient List<Moment> f;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.moment_feed.entity.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0906a {
        @SerializedName("detail_timeline")

        /* renamed from: a  reason: collision with root package name */
        public Moment f23704a;
        @SerializedName("rec_track")
        public String b;

        public String toString() {
            return "MomentWrapper{moment=" + this.f23704a + ", recTrack='" + this.b + "'}";
        }
    }

    public void d(List<Moment> list) {
        this.f = list;
    }

    public List<C0906a> b() {
        return this.e;
    }

    public List<Moment> c() {
        return this.f;
    }
}
