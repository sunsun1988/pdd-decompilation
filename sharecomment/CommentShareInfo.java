package com.xunmeng.pinduoduo.sharecomment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CommentShareInfo implements Serializable {
    private static final long serialVersionUID = -506518089037244553L;
    @SerializedName("desc")
    private String desc;
    @SerializedName("has_expert_community_url")
    private boolean hasExpertCommunityUrl;
    @SerializedName("has_share_invite_coupon")
    private boolean hasShareInviteCoupon;
    @SerializedName("options")
    private Options options;
    @SerializedName("share_url")
    private String shareUrl;
    @SerializedName("thumbnail")
    private String thumbnail;
    @SerializedName("title")
    private String title;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class Options implements Serializable {
        public static com.android.efix.a efixTag = null;
        private static final long serialVersionUID = -2974513608034260588L;
        @SerializedName("max_size")
        public int maxSize;
        @SerializedName("qr_size")
        public int qrSize;
    }

    public Options getOptions() {
        if (this.options == null) {
            this.options = new Options();
        }
        return this.options;
    }

    public void setHasShareInviteCoupon(boolean z) {
        this.hasShareInviteCoupon = z;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isHasExpertCommunityUrl() {
        return this.hasExpertCommunityUrl;
    }

    public boolean isHasShareInviteCoupon() {
        return this.hasShareInviteCoupon;
    }
}
