package com.xunmeng.pinduoduo.chat.api.entity.chat;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RichTextItem {
    private static List<String> types;
    @SerializedName("auto_exec")
    private int autoExec;
    private List<JsonObject> bottom_data_list;
    private ClickAction click_action;
    @SerializedName("comment_result")
    private int commentResult;
    private boolean complex_ver;
    private EnrichBlock enrich_block;
    @SerializedName("expire_hint")
    private String expireHint;
    private int hide;
    private String icon;
    @SerializedName("left_icon")
    private String leftIcon;
    private JsonObject lego_style_data;
    private String link_url;
    private List<CommentItem> list;
    private a place_holder;
    private String sub_text;
    private String text;
    private String text_color;
    @SerializedName("top_title")
    private String topTitle;
    private String type;
    private int version;
    @SerializedName("expire_time")
    private long expireTime = -1;
    private int commentSelected = -1;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f8956a;
        public String b;
        public ClickAction c;
        public a d;
    }

    static {
        ArrayList arrayList = new ArrayList(3);
        types = arrayList;
        if (arrayList != null) {
            arrayList.add(PayChannel.IconContentVO.TYPE_TEXT);
            types.add("menu_item");
            types.add("comment_item");
            types.add("robot_comment_item");
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_enable_middle_faq_rich_text_6540", true)) {
                types.add("menu_style_one");
            }
            if (AbTest.isTrue("ab_chat_enable_rich_text_lego_style_6840", true)) {
                types.add("lego_style");
            }
        }
    }

    public static boolean isSupportType(String str) {
        List<String> list = types;
        if (list != null) {
            return list.contains(str);
        }
        return false;
    }

    public EnrichBlock getEnrich_block() {
        if (this.enrich_block == null) {
            this.enrich_block = new EnrichBlock();
        }
        return this.enrich_block;
    }

    public List<CommentItem> getList() {
        List<CommentItem> list = this.list;
        if (list != null && l.u(list) > 0) {
            Iterator V = l.V(this.list);
            while (V.hasNext()) {
                if (V.next() == null) {
                    V.remove();
                }
            }
        }
        return this.list;
    }

    public String getText() {
        if (this.text == null) {
            this.text = com.pushsdk.a.d;
        }
        return this.text;
    }

    public boolean isHide() {
        int i;
        if (this.hide == 1 || (i = this.version) == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public boolean isValid() {
        if (!l.R(PayChannel.IconContentVO.TYPE_TEXT, this.type) && !l.R("menu_item", this.type)) {
            if (!l.R("comment_item", this.type)) {
                return true;
            }
            if (getList() != null && l.u(getList()) > 0) {
                return true;
            }
            return false;
        }
        return true ^ TextUtils.isEmpty(getText());
    }

    public void setAutoExec(int i) {
        this.autoExec = i;
    }

    public void setClick_action(ClickAction clickAction) {
        this.click_action = clickAction;
    }

    public void setCommentResult(int i) {
        this.commentResult = i;
    }

    public void setCommentSelected(int i) {
        this.commentSelected = i;
    }

    public void setExpireHint(String str) {
        this.expireHint = str;
    }

    public void setList(List<CommentItem> list) {
        this.list = list;
    }

    public void setPlaceHolder(a aVar) {
        this.place_holder = aVar;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public int getAutoExec() {
        return this.autoExec;
    }

    public ClickAction getClick_action() {
        return this.click_action;
    }

    public int getCommentResult() {
        return this.commentResult;
    }

    public int getCommentSelected() {
        return this.commentSelected;
    }

    public boolean getComplex_ver() {
        return this.complex_ver;
    }

    public String getExpireHint() {
        return this.expireHint;
    }

    public long getExpireTime() {
        return this.expireTime;
    }

    public String getIcon() {
        return this.icon;
    }

    public a getPlaceHolder() {
        return this.place_holder;
    }

    public String getSub_text() {
        return this.sub_text;
    }

    public String getText_color() {
        return this.text_color;
    }

    public String getType() {
        return this.type;
    }
}
