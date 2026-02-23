package com.xunmeng.pinduoduo.goods.entity.comment;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PgcInfo {
    @SerializedName("avatar")
    private String avatar;
    @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)
    private String content;
    private StringBuilder contentDescription;
    @SerializedName("expert_categories_text")
    private String expertCategoriesText;
    @SerializedName("show_pgc_detail_text")
    private String forwardText;
    @SerializedName("picture_list")
    private List<PgcPicture> images;
    @SerializedName("detail_url")
    private String linkUrl;
    @SerializedName("nick_name")
    private String name;
    @SerializedName("id")
    private String pgcId;
    @SerializedName("pgc_module_text")
    private String pgcModuleText;
    @SerializedName("review_id")
    private String reviewId;
    @SerializedName("pgc_detail_title_text")
    private String titleText;
    @SerializedName("video_list")
    private List<Comment.VideoEntity> videos;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PgcInfo)) {
            return false;
        }
        PgcInfo pgcInfo = (PgcInfo) obj;
        String str = this.avatar;
        if (str == null ? pgcInfo.avatar != null : !l.R(str, pgcInfo.avatar)) {
            return false;
        }
        String str2 = this.name;
        if (str2 == null ? pgcInfo.name != null : !l.R(str2, pgcInfo.name)) {
            return false;
        }
        String str3 = this.forwardText;
        if (str3 == null ? pgcInfo.forwardText != null : !l.R(str3, pgcInfo.forwardText)) {
            return false;
        }
        String str4 = this.linkUrl;
        if (str4 == null ? pgcInfo.linkUrl != null : !l.R(str4, pgcInfo.linkUrl)) {
            return false;
        }
        String str5 = this.content;
        if (str5 == null ? pgcInfo.content != null : !l.R(str5, pgcInfo.content)) {
            return false;
        }
        String str6 = this.titleText;
        if (str6 == null ? pgcInfo.titleText != null : !l.R(str6, pgcInfo.titleText)) {
            return false;
        }
        List<PgcPicture> list = this.images;
        List<PgcPicture> list2 = pgcInfo.images;
        if (list != null) {
            return list.equals(list2);
        }
        return list2 == null;
    }

    public StringBuilder getContentDescription() {
        if (this.contentDescription == null) {
            this.contentDescription = new StringBuilder();
            if (!TextUtils.isEmpty(this.titleText)) {
                this.contentDescription.append(this.titleText);
            }
            if (!TextUtils.isEmpty(this.forwardText)) {
                this.contentDescription.append(this.forwardText);
            }
        }
        return this.contentDescription;
    }

    public String getImage(int i) {
        PgcPicture pgcPicture;
        List<PgcPicture> list = this.images;
        if (list == null || l.u(list) <= i || (pgcPicture = (PgcPicture) l.y(this.images, i)) == null) {
            return null;
        }
        return pgcPicture.getUrl();
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String str = this.avatar;
        int i7 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i8 = i * 31;
        String str2 = this.name;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i9 = (i8 + i2) * 31;
        String str3 = this.forwardText;
        if (str3 != null) {
            i3 = l.i(str3);
        } else {
            i3 = 0;
        }
        int i10 = (i9 + i3) * 31;
        String str4 = this.linkUrl;
        if (str4 != null) {
            i4 = l.i(str4);
        } else {
            i4 = 0;
        }
        int i11 = (i10 + i4) * 31;
        String str5 = this.content;
        if (str5 != null) {
            i5 = l.i(str5);
        } else {
            i5 = 0;
        }
        int i12 = (i11 + i5) * 31;
        String str6 = this.titleText;
        if (str6 != null) {
            i6 = l.i(str6);
        } else {
            i6 = 0;
        }
        int i13 = (i12 + i6) * 31;
        List<PgcPicture> list = this.images;
        if (list != null) {
            i7 = list.hashCode();
        }
        return i13 + i7;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getContent() {
        return this.content;
    }

    public String getExpertCategoriesText() {
        return this.expertCategoriesText;
    }

    public String getForwardText() {
        return this.forwardText;
    }

    public List<PgcPicture> getImages() {
        return this.images;
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    public String getName() {
        return this.name;
    }

    public String getPgcId() {
        return this.pgcId;
    }

    public String getPgcModuleText() {
        return this.pgcModuleText;
    }

    public String getReviewId() {
        return this.reviewId;
    }

    public String getTitleText() {
        return this.titleText;
    }

    public List<Comment.VideoEntity> getVideos() {
        return this.videos;
    }
}
