package com.xunmeng.pinduoduo.timeline.remindlist.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.social.common.entity.Medal;
import com.xunmeng.pinduoduo.social.common.entity.User;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class RemindAdditionModule {
    @SerializedName("application_cell_new_style")
    private boolean applicationCellNewStyle;
    @SerializedName("button_text")
    private String buttonText;
    @SerializedName("cell_type")
    private String cellType;
    private transient boolean expand;
    @SerializedName("friend_list")
    private List<User> friendList;
    @SerializedName("like_list")
    private List<Remind> likeList;
    @SerializedName("medal_list")
    private List<Medal> medalList;
    public transient boolean replyAlready;
    private String text;
    private String title;
    private List<RemindAdditionUser> users;

    public List<Remind> getLikeList() {
        if (this.likeList == null) {
            this.likeList = new ArrayList(0);
        }
        return this.likeList;
    }

    public List<Medal> getMedalList() {
        if (this.medalList == null) {
            this.medalList = new ArrayList(0);
        }
        return this.medalList;
    }

    public List<RemindAdditionUser> getUsers() {
        if (this.users == null) {
            this.users = new ArrayList(0);
        }
        return this.users;
    }

    public void setApplicationCellNewStyle(boolean z) {
        this.applicationCellNewStyle = z;
    }

    public void setButtonText(String str) {
        this.buttonText = str;
    }

    public void setCellType(String str) {
        this.cellType = str;
    }

    public void setExpand(boolean z) {
        this.expand = z;
    }

    public void setFriendList(List<User> list) {
        this.friendList = list;
    }

    public void setLikeList(List<Remind> list) {
        this.likeList = list;
    }

    public void setMedalList(List<Medal> list) {
        this.medalList = list;
    }

    public void setReplyAlready(boolean z) {
        this.replyAlready = z;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUsers(List<RemindAdditionUser> list) {
        this.users = list;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public String getCellType() {
        return this.cellType;
    }

    public List<User> getFriendList() {
        return this.friendList;
    }

    public String getText() {
        return this.text;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isApplicationCellNewStyle() {
        return this.applicationCellNewStyle;
    }

    public boolean isExpand() {
        return this.expand;
    }

    public boolean isReplyAlready() {
        return this.replyAlready;
    }
}
