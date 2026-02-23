package com.xunmeng.pinduoduo.social.topic.entity;

import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.timeline.extension.friends.TimelineFriend;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class CommentReadyResource {
    private List<TimelineFriend> atFriendList;
    private int commentLevel;
    private int currentY;
    private boolean initShowEmojiPanel;
    private boolean isKeyboardPop;
    private int lastLocationY;
    private com.xunmeng.pinduoduo.social.topic.interfaces.a locationFetchListener;
    private Comment parentComment;
    private Comment postComment;
    private Comment relayComment;
    private int scene;
    private boolean send;
    private boolean showMask;
    private int source;
    private TopicMoment topicMoment;
    private int viewLocationY;

    public boolean isRelayComment() {
        if (getPostComment() != null) {
            return true;
        }
        return false;
    }

    public CommentReadyResource setAtFriendList(List<TimelineFriend> list) {
        this.atFriendList = list;
        return this;
    }

    public CommentReadyResource setCommentLevel(int i) {
        this.commentLevel = i;
        return this;
    }

    public CommentReadyResource setCurrentY(int i) {
        this.currentY = i;
        return this;
    }

    public CommentReadyResource setInitShowEmojiPanel(boolean z) {
        this.initShowEmojiPanel = z;
        return this;
    }

    public CommentReadyResource setKeyboardPop(boolean z) {
        this.isKeyboardPop = z;
        return this;
    }

    public void setLastLocationY(int i) {
        this.lastLocationY = i;
    }

    public CommentReadyResource setLocationFetchListener(com.xunmeng.pinduoduo.social.topic.interfaces.a aVar) {
        this.locationFetchListener = aVar;
        return this;
    }

    public CommentReadyResource setParentComment(Comment comment) {
        this.parentComment = comment;
        return this;
    }

    public CommentReadyResource setPostComment(Comment comment) {
        this.postComment = comment;
        return this;
    }

    public CommentReadyResource setRelayComment(Comment comment) {
        this.relayComment = comment;
        return this;
    }

    public CommentReadyResource setScene(int i) {
        this.scene = i;
        return this;
    }

    public void setSend(boolean z) {
        this.send = z;
    }

    public CommentReadyResource setShowMask(boolean z) {
        this.showMask = z;
        return this;
    }

    public CommentReadyResource setSource(int i) {
        this.source = i;
        return this;
    }

    public CommentReadyResource setTopicMoment(TopicMoment topicMoment) {
        this.topicMoment = topicMoment;
        return this;
    }

    public CommentReadyResource setViewLocationY(int i) {
        this.viewLocationY = i;
        return this;
    }

    public List<TimelineFriend> getAtFriendList() {
        return this.atFriendList;
    }

    public int getCommentLevel() {
        return this.commentLevel;
    }

    public int getCurrentY() {
        return this.currentY;
    }

    public int getLastLocationY() {
        return this.lastLocationY;
    }

    public com.xunmeng.pinduoduo.social.topic.interfaces.a getLocationFetchListener() {
        return this.locationFetchListener;
    }

    public Comment getParentComment() {
        return this.parentComment;
    }

    public Comment getPostComment() {
        return this.postComment;
    }

    public Comment getRelayComment() {
        return this.relayComment;
    }

    public int getScene() {
        return this.scene;
    }

    public int getSource() {
        return this.source;
    }

    public TopicMoment getTopicMoment() {
        return this.topicMoment;
    }

    public int getViewLocationY() {
        return this.viewLocationY;
    }

    public boolean isInitShowEmojiPanel() {
        return this.initShowEmojiPanel;
    }

    public boolean isKeyboardPop() {
        return this.isKeyboardPop;
    }

    public boolean isSend() {
        return this.send;
    }

    public boolean isShowMask() {
        return this.showMask;
    }
}
