package com.xunmeng.pinduoduo.deprecated.chat.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CommentInfo implements Serializable {
    public static final int ACTION_TYPE_COMMENT = 1;
    public static final int ACTION_TYPE_NOTE = 3;
    public static final int ACTION_TYPE_REASON = 2;
    public static final String CARD_COMMENT = "comment";
    public static final int COMMENT_GOOD = 0;
    public static final int HIDE_NOTE = 1;
    private static final long serialVersionUID = 262535040354927840L;
    @SerializedName("action_type")
    private int actionType = -1;
    private String card_type;
    private String from_csid;
    @SerializedName("is_hide_note")
    private int isHideNote;
    private boolean is_display;
    @SerializedName("note_text")
    private String noteText;
    private List<String> options;
    @SerializedName("reason_result")
    private List<Integer> reasonResult;
    private List<String> reasons;
    private List<Integer> result;

    public List<String> getOptions() {
        if (this.options == null) {
            this.options = new ArrayList(0);
        }
        return this.options;
    }

    public List<Integer> getReasonResult() {
        if (this.reasonResult == null) {
            this.reasonResult = new ArrayList(0);
        }
        return this.reasonResult;
    }

    public List<String> getReasons() {
        if (this.reasons == null) {
            this.reasons = new ArrayList(0);
        }
        return this.reasons;
    }

    public List<Integer> getResult() {
        if (this.result == null) {
            this.result = new ArrayList(0);
        }
        return this.result;
    }

    public void setActionType(int i) {
        this.actionType = i;
    }

    public void setCard_type(String str) {
        this.card_type = str;
    }

    public void setFrom_csid(String str) {
        this.from_csid = str;
    }

    public void setIsHideNote(int i) {
        this.isHideNote = i;
    }

    public void setIs_display(boolean z) {
        this.is_display = z;
    }

    public void setNoteText(String str) {
        this.noteText = str;
    }

    public void setOptions(List<String> list) {
        this.options = list;
    }

    public void setReasonResult(List<Integer> list) {
        this.reasonResult = list;
    }

    public void setReasons(List<String> list) {
        this.reasons = list;
    }

    public void setResult(List<Integer> list) {
        this.result = list;
    }

    public int getActionType() {
        return this.actionType;
    }

    public String getCard_type() {
        return this.card_type;
    }

    public String getFrom_csid() {
        return this.from_csid;
    }

    public int getIsHideNote() {
        return this.isHideNote;
    }

    public String getNoteText() {
        return this.noteText;
    }

    public boolean is_display() {
        return this.is_display;
    }
}
