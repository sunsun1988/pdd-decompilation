package com.xunmeng.pinduoduo.sharecomment.entity;

import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.service.a.b;
import com.xunmeng.pinduoduo.goods.service.a.c;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class GroupFriendsResponse {
    @SerializedName("friend_list")
    private List<a> f;
    @SerializedName("has_more")
    private boolean g;
    @SerializedName("vid_json")
    private String h;
    @SerializedName("group_order_id")
    private String i;
    @SerializedName("share_comment_top_text")
    private List<ShareCommentText> j;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GroupFriendsResponse groupFriendsResponse = (GroupFriendsResponse) obj;
        List<a> a2 = a();
        if (a2 != null ? a2.equals(groupFriendsResponse.a()) : groupFriendsResponse.a() == null) {
            return b() == groupFriendsResponse.b() && TextUtils.equals(c(), groupFriendsResponse.c()) && TextUtils.equals(d(), groupFriendsResponse.d());
        }
        return false;
    }

    public int hashCode() {
        int i;
        String str = this.i;
        int i2 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.h;
        if (str2 != null) {
            i2 = l.i(str2);
        }
        return i3 + i2;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class ShareCommentText implements b.a {
        public static com.android.efix.a efixTag;
        @SerializedName("color")
        private String color;
        @SerializedName("txt")
        private String txt;

        @Override // com.xunmeng.pinduoduo.goods.service.a.b.a
        public int getRichTxtSize() {
            e c = d.c(new Object[0], this, efixTag, false, 12050);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            return c.a(this);
        }

        public void setColor(String str) {
            this.color = str;
        }

        public void setTxt(String str) {
            this.txt = str;
        }

        public String getColor() {
            return this.color;
        }

        @Override // com.xunmeng.pinduoduo.goods.service.a.b.a
        public String getRichColor() {
            return this.color;
        }

        @Override // com.xunmeng.pinduoduo.goods.service.a.b.a
        public String getRichTxt() {
            return this.txt;
        }

        public String getTxt() {
            return this.txt;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f20823a;
        @SerializedName(LiveChatRichSpan.CONTENT_TYPE_NICKNAME)
        private String i;
        @SerializedName("avatar")
        private String j;
        @SerializedName("amount")
        private int k;
        @SerializedName("offset")
        private int l;
        @SerializedName("uin")
        private String m;
        @SerializedName("status")
        private int n;

        public boolean equals(Object obj) {
            e c = d.c(new Object[]{obj}, this, f20823a, false, 12051);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return d() == aVar.d() && e() == aVar.e() && TextUtils.equals(b(), aVar.b()) && TextUtils.equals(c(), aVar.c()) && TextUtils.equals(f(), aVar.f());
        }

        public int hashCode() {
            int i;
            e c = d.c(new Object[0], this, f20823a, false, 12052);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            String str = this.m;
            if (str != null) {
                i = l.i(str);
            } else {
                i = 0;
            }
            int i2 = i * 31;
            String str2 = this.i;
            return i2 + (str2 != null ? l.i(str2) : 0);
        }

        public void h(int i) {
            this.n = i;
        }

        public String b() {
            return this.i;
        }

        public String c() {
            return this.j;
        }

        public int d() {
            return this.k;
        }

        public int e() {
            return this.l;
        }

        public String f() {
            return this.m;
        }

        public int g() {
            return this.n;
        }
    }

    public List<a> a() {
        return this.f;
    }

    public boolean b() {
        return this.g;
    }

    public String c() {
        return this.h;
    }

    public String d() {
        return this.i;
    }

    public List<ShareCommentText> e() {
        return this.j;
    }
}
