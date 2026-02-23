package com.xunmeng.pinduoduo.mall.entity;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;
import com.xunmeng.pinduoduo.mall.entity.Comment;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallCommentInfoEntity {
    @SerializedName("mall_comment_card_entrance_list")
    private List<ad> commentCardEntranceList;
    @SerializedName(alternate = {"result"}, value = "comment_result")
    private CommentResult mCommentResult;
    @SerializedName("label_result")
    private LabelResult mLabelResult;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class AppendEntity {
        @SerializedName("append_id")
        private String appendId;
        private transient String emptyCommentText;
        @SerializedName(CommentInfo.CARD_COMMENT)
        private String mAppendComment;
        @SerializedName("pictures")
        private List<Comment.PicturesEntity> mAppendPictures;
        @SerializedName("video")
        private Comment.VideoEntity mAppendVideo;
        @SerializedName("time_text")
        private String mTimeText;

        public List<Comment.PicturesEntity> getAppendPictures() {
            List<Comment.PicturesEntity> list = this.mAppendPictures;
            if (list == null) {
                return Collections.EMPTY_LIST;
            }
            return list;
        }

        public void setEmptyCommentText(String str) {
            this.emptyCommentText = str;
        }

        public void setTimeText(String str) {
            this.mTimeText = str;
        }

        public String getAppendComment() {
            return this.mAppendComment;
        }

        public String getAppendId() {
            return this.appendId;
        }

        public Comment.VideoEntity getAppendVideo() {
            return this.mAppendVideo;
        }

        public String getEmptyCommentText() {
            return this.emptyCommentText;
        }

        public String getTimeText() {
            return this.mTimeText;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class CommentEntity {
        @SerializedName("anonymous")
        private int anonymous;
        @SerializedName("append_num")
        private int appendNum;
        @SerializedName("appends")
        private List<AppendEntity> appends;
        @SerializedName(CommentInfo.CARD_COMMENT)
        private String comment;
        @SerializedName("mall_comment_tag_list")
        private List<MallCommentTag> commentTags;
        @SerializedName("comprehensive_dsr")
        private int comprehensiveDsr;
        @SerializedName("comprehensive_title")
        private String comprehensiveTitle;
        private JsonObject exps;
        @SerializedName("favor_count")
        private long favCount;
        @SerializedName("is_hit_sensitive")
        private boolean hitSensitive;
        @SerializedName("is_favored")
        private boolean isFavored;
        @SerializedName("is_show_review_interact_info")
        private Boolean isShowReviewInteractInfo;
        @SerializedName("link_url")
        private String linkUrl;
        @SerializedName("avatar")
        private String mAvatar;
        @SerializedName(alternate = {"pictures"}, value = "comment_pictures")
        private List<Comment.PicturesEntity> mCommentPictures;
        @SerializedName(alternate = {"video"}, value = "comment_video")
        private Comment.VideoEntity mCommentVideo;
        @SerializedName("goods_info")
        private GoodsEntity mGoodsInfo;
        @SerializedName("name")
        private String mName;
        @SerializedName("order_num_text")
        private String mOrderNumText;
        @SerializedName("sku_id")
        private String mSkuId;
        @SerializedName("time_text")
        private String mTime;
        @SerializedName("p_rec")
        private JsonElement pRec;
        @SerializedName("pgc_id")
        private String pgcId;
        private String processedName;
        @SerializedName("reply")
        private String reply;
        @SerializedName("reply_count")
        private long reviewCount;
        @SerializedName("review_id")
        private String reviewId;
        @SerializedName("specs")
        private String specs;
        @SerializedName("tag_tip")
        private a tagTip;
        @SerializedName("comment_title")
        private String titleDesc;
        @SerializedName("review_operate_status")
        private int reviewOperateStatus = -1;
        private int nameWidth = 0;
        private int height = 0;
        private int width = 0;
        private boolean isFavoring = false;
        private boolean isPause = false;
        private boolean isVideoImpred = false;
        private boolean isAppendVideoImpred = false;
        private transient List<AppendEntity> appendEntityList = new ArrayList();
        private transient boolean isShowMoreAddComment = false;
        public transient boolean isFromGoodsComment = false;
        public transient boolean enableTrackTag = false;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass() && (obj instanceof CommentEntity)) {
                CommentEntity commentEntity = (CommentEntity) obj;
                if (!TextUtils.isEmpty(this.reviewId)) {
                    return com.xunmeng.pinduoduo.aop_defensor.l.R(this.reviewId, commentEntity.reviewId);
                }
                if (!TextUtils.isEmpty(this.pgcId)) {
                    return com.xunmeng.pinduoduo.aop_defensor.l.R(this.pgcId, commentEntity.pgcId);
                }
            }
            return false;
        }

        public String getAvatar() {
            if (TextUtils.isEmpty(this.mAvatar)) {
                return com.pushsdk.a.d;
            }
            return this.mAvatar;
        }

        public int hashCode() {
            if (!TextUtils.isEmpty(this.reviewId)) {
                return com.xunmeng.pinduoduo.aop_defensor.l.i(this.reviewId);
            }
            if (!TextUtils.isEmpty(this.pgcId)) {
                return com.xunmeng.pinduoduo.aop_defensor.l.i(this.pgcId);
            }
            return 0;
        }

        public boolean notShowReply() {
            if (!this.hitSensitive && !Boolean.FALSE.equals(this.isShowReviewInteractInfo)) {
                return false;
            }
            return true;
        }

        public void setAppendEntityList(List<AppendEntity> list) {
            this.appendEntityList = list;
        }

        public void setAppendNum(int i) {
            this.appendNum = i;
        }

        public void setAppendVideoImpred(boolean z) {
            this.isAppendVideoImpred = z;
        }

        public void setAppends(List<AppendEntity> list) {
            this.appends = list;
        }

        public void setAvatar(String str) {
            this.mAvatar = str;
        }

        public void setCommentPictures(List<Comment.PicturesEntity> list) {
            this.mCommentPictures = list;
        }

        public void setComprehensiveDsr(int i) {
            this.comprehensiveDsr = i;
        }

        public void setExps(JsonObject jsonObject) {
            this.exps = jsonObject;
        }

        public void setFavCount(long j) {
            this.favCount = j;
        }

        public void setFavored(boolean z) {
            this.isFavored = z;
        }

        public void setFavoring(boolean z) {
            this.isFavoring = z;
        }

        public void setGoodsInfo(GoodsEntity goodsEntity) {
            this.mGoodsInfo = goodsEntity;
        }

        public void setHeight(int i) {
            this.height = i;
        }

        public void setHitSensitive(boolean z) {
            this.hitSensitive = z;
        }

        public void setName(String str) {
            this.mName = str;
        }

        public void setNameWidth(int i) {
            this.nameWidth = i;
        }

        public void setPause(boolean z) {
            this.isPause = z;
        }

        public void setProcessedName(String str) {
            this.processedName = str;
        }

        public void setReviewCount(long j) {
            this.reviewCount = j;
        }

        public void setReviewId(String str) {
            this.reviewId = str;
        }

        public void setReviewOperateStatus(int i) {
            this.reviewOperateStatus = i;
        }

        public void setShowMoreAddComment(boolean z) {
            this.isShowMoreAddComment = z;
        }

        public void setShowReviewInteractInfo(Boolean bool) {
            this.isShowReviewInteractInfo = bool;
        }

        public void setSpecs(String str) {
            this.specs = str;
        }

        public void setTime(String str) {
            this.mTime = str;
        }

        public void setVideoImpred(boolean z) {
            this.isVideoImpred = z;
        }

        public void setWidth(int i) {
            this.width = i;
        }

        public List<AppendEntity> getAppendEntityList() {
            return this.appendEntityList;
        }

        public List<AppendEntity> getAppendList() {
            return this.appends;
        }

        public int getAppendNum() {
            return this.appendNum;
        }

        public String getComment() {
            return this.comment;
        }

        public List<Comment.PicturesEntity> getCommentPictures() {
            return this.mCommentPictures;
        }

        public List<MallCommentTag> getCommentTags() {
            return this.commentTags;
        }

        public Comment.VideoEntity getCommentVideo() {
            return this.mCommentVideo;
        }

        public int getComprehensiveDsr() {
            return this.comprehensiveDsr;
        }

        public String getComprehensiveTitle() {
            return this.comprehensiveTitle;
        }

        public JsonObject getExps() {
            return this.exps;
        }

        public long getFavCount() {
            return this.favCount;
        }

        public GoodsEntity getGoodsInfo() {
            return this.mGoodsInfo;
        }

        public int getHeight() {
            return this.height;
        }

        public String getLinkUrl() {
            return this.linkUrl;
        }

        public String getName() {
            return this.mName;
        }

        public int getNameWidth() {
            return this.nameWidth;
        }

        public String getPgcId() {
            return this.pgcId;
        }

        public String getProcessedName() {
            return this.processedName;
        }

        public long getReviewCount() {
            return this.reviewCount;
        }

        public String getReviewId() {
            return this.reviewId;
        }

        public int getReviewOperateStatus() {
            return this.reviewOperateStatus;
        }

        public String getSpecs() {
            return this.specs;
        }

        public a getTagTip() {
            return this.tagTip;
        }

        public String getTime() {
            return this.mTime;
        }

        public String getTitleDesc() {
            return this.titleDesc;
        }

        public int getWidth() {
            return this.width;
        }

        public JsonElement getpRec() {
            return this.pRec;
        }

        public boolean isAppendVideoImpred() {
            return this.isAppendVideoImpred;
        }

        public boolean isFavored() {
            return this.isFavored;
        }

        public boolean isFavoring() {
            return this.isFavoring;
        }

        public boolean isHitSensitive() {
            return this.hitSensitive;
        }

        public boolean isPause() {
            return this.isPause;
        }

        public boolean isShowMoreAddComment() {
            return this.isShowMoreAddComment;
        }

        public boolean isVideoImpred() {
            return this.isVideoImpred;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class CommentResult {
        @SerializedName("cursor")
        private String cursor;
        @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)
        private List<CommentEntity> data;
        @SerializedName("exps")
        private JsonObject exps;
        @SerializedName("has_more")
        private boolean hasMore;
        @SerializedName("feed_mode_switch")
        private boolean isDoubleType;
        @SerializedName("review_picture_num")
        private int mReviewPictureNum;
        @SerializedName("mall_icon")
        private String mallIcon;
        @SerializedName("mall_name")
        private String mallName;
        @SerializedName("goods")
        private CommentRelatedInfo relatedInfo;
        @SerializedName("share_link")
        private String shareLink;

        public String getCursor() {
            if (TextUtils.isEmpty(this.cursor)) {
                return com.pushsdk.a.d;
            }
            return this.cursor;
        }

        public String getMallIcon() {
            if (TextUtils.isEmpty(this.mallIcon)) {
                return com.pushsdk.a.d;
            }
            return this.mallIcon;
        }

        public String getMallName() {
            if (TextUtils.isEmpty(this.mallName)) {
                return com.pushsdk.a.d;
            }
            return this.mallName;
        }

        public String getShareLink() {
            if (TextUtils.isEmpty(this.shareLink)) {
                return com.pushsdk.a.d;
            }
            return this.shareLink;
        }

        public List<CommentEntity> getCommentList() {
            return this.data;
        }

        public JsonObject getExps() {
            return this.exps;
        }

        public CommentRelatedInfo getRelatedInfo() {
            return this.relatedInfo;
        }

        public boolean isDoubleType() {
            return this.isDoubleType;
        }

        public boolean isHasMore() {
            return this.hasMore;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class GoodsEntity {
        @SerializedName("goods_status")
        private int goodsStatus;
        @SerializedName("goods_id")
        private String mGoodsId;
        @SerializedName("goods_name")
        private String mGoodsName;
        @SerializedName(alternate = {"link_url"}, value = "goods_url")
        private String mGoodsUrl;
        @SerializedName(alternate = {"hd_url"}, value = "pic_url")
        private String mPicUrl;
        @SerializedName("sales_tip")
        private String mSalesTip;
        @SerializedName("price")
        private String price;
        @SerializedName("price_type")
        public int priceType;

        public String getPicUrl() {
            if (TextUtils.isEmpty(this.mPicUrl)) {
                return com.pushsdk.a.d;
            }
            return this.mPicUrl;
        }

        public boolean isOnSale() {
            if (this.goodsStatus == 0) {
                return true;
            }
            return false;
        }

        public void setGoodsId(String str) {
            this.mGoodsId = str;
        }

        public void setGoodsUrl(String str) {
            this.mGoodsUrl = str;
        }

        public void setPicUrl(String str) {
            this.mPicUrl = str;
        }

        public void setPrice(String str) {
            this.price = str;
        }

        public String getGoodsId() {
            return this.mGoodsId;
        }

        public String getGoodsName() {
            return this.mGoodsName;
        }

        public String getGoodsUrl() {
            return this.mGoodsUrl;
        }

        public String getPrice() {
            return this.price;
        }

        public String getSalesTip() {
            return this.mSalesTip;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)

        /* renamed from: a  reason: collision with root package name */
        public String f17551a;
        @SerializedName("color")
        public String b;
        @SerializedName("font_size")
        public int c;
    }

    public List<ad> getCommentCardEntranceList() {
        List<ad> list = this.commentCardEntranceList;
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        return list;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class MallCommentTag {
        @SerializedName("link_url")
        private String linkUrl;
        @SerializedName("tag_type")
        private int tagType;
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        private String text;

        public void setLinkUrl(String str) {
            this.linkUrl = str;
        }

        public void setTagType(int i) {
            this.tagType = i;
        }

        public void setText(String str) {
            this.text = str;
        }

        public String getLinkUrl() {
            return this.linkUrl;
        }

        public int getTagType() {
            return this.tagType;
        }

        public String getText() {
            return this.text;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class CommentRelatedInfo {
        @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)
        private List<MallComRelatedGood> goods;
        @SerializedName("landing_url")
        private String linkUrl;
        @SerializedName("show_more")
        private boolean showMore;
        @SerializedName("title")
        private String title;

        public List<MallComRelatedGood> getGoods() {
            return this.goods;
        }

        public String getLinkUrl() {
            return this.linkUrl;
        }

        public String getTitle() {
            return this.title;
        }

        public boolean isShowMore() {
            return this.showMore;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class LabelResult {
        @SerializedName("exps")
        private JsonObject exps;
        @SerializedName("mall_labels")
        private List<LabelsEntity> mMalllabels;

        public JsonObject getExps() {
            return this.exps;
        }

        public List<LabelsEntity> getLabelList() {
            return this.mMalllabels;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class LabelsEntity {
        @SerializedName("iconfont")
        private int iconfont;
        @SerializedName("id")
        private String id;
        @SerializedName("back_color")
        private String mBackColor;
        @SerializedName("click_back_color")
        private String mClickBackColor;
        @SerializedName("click_text_color")
        private String mClickTextColor;
        @SerializedName("cluster_id")
        private int mClusterId;
        @SerializedName("label_type")
        private int mLabelType;
        @SerializedName("select_back_color")
        private String mSelectBackColor;
        @SerializedName("select_text_color")
        private String mSelectTextColor;
        @SerializedName("text_color")
        private String mTextColor;
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        private String text;

        public String getBackColor() {
            return this.mBackColor;
        }

        public String getClickBackColor() {
            return this.mClickBackColor;
        }

        public String getClickTextColor() {
            return this.mClickTextColor;
        }

        public int getIconfont() {
            return this.iconfont;
        }

        public String getId() {
            return this.id;
        }

        public int getLabelType() {
            return this.mLabelType;
        }

        public String getSelectBackColor() {
            return this.mSelectBackColor;
        }

        public String getSelectTextColor() {
            return this.mSelectTextColor;
        }

        public String getText() {
            return this.text;
        }

        public String getTextColor() {
            return this.mTextColor;
        }
    }

    public CommentResult getCommentResult() {
        return this.mCommentResult;
    }

    public LabelResult getLabelResult() {
        return this.mLabelResult;
    }
}
