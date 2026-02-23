package com.xunmeng.pinduoduo.timeline.widget;

import android.content.Context;
import android.net.Uri;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import com.google.gson.JsonObject;
import com.google.gson.g;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.rich.emoji.EmojiEditText;
import com.xunmeng.pinduoduo.timeline.extension.friends.TimelineFriend;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class AtEditText extends EmojiEditText {
    private int atTextColor;
    private List<b> mRangeArrayList;
    private int maxFriendNameLen;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private class a extends InputConnectionWrapper {
        private EditText b;

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean deleteSurroundingText(int i, int i2) {
            if (i == 1 && i2 == 0) {
                return sendKeyEvent(new KeyEvent(0, 67)) && sendKeyEvent(new KeyEvent(1, 67));
            }
            return super.deleteSurroundingText(i, i2);
        }

        a(InputConnection inputConnection, boolean z, AtEditText atEditText) {
            super(inputConnection, z);
            this.b = atEditText;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean sendKeyEvent(KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 67) {
                int selectionStart = this.b.getSelectionStart();
                b rangeOfClosestMentionString = AtEditText.this.getRangeOfClosestMentionString(selectionStart, this.b.getSelectionEnd());
                if (rangeOfClosestMentionString != null && selectionStart != rangeOfClosestMentionString.f25052a) {
                    setSelection(rangeOfClosestMentionString.b, rangeOfClosestMentionString.f25052a);
                }
            }
            return super.sendKeyEvent(keyEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f25052a;
        public int b;
        public TimelineFriend c;

        boolean d(int i, int i2) {
            int i3 = this.f25052a;
            if ((i > i3 && i < this.b) || (i2 > i3 && i2 < this.b)) {
                return true;
            }
            return false;
        }

        boolean e(int i, int i2) {
            if (this.f25052a <= i && this.b >= i2) {
                return true;
            }
            return false;
        }

        int f(int i) {
            int i2 = this.f25052a;
            int i3 = this.b;
            if ((i - i2) - (i3 - i) >= 0) {
                return i3;
            }
            return i2;
        }

        b(int i, int i2, TimelineFriend timelineFriend) {
            this.f25052a = i;
            this.b = i2;
            this.c = timelineFriend;
        }
    }

    private JsonObject getCommonText(String str) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", (Number) 1);
        jsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, str);
        return jsonObject;
    }

    private String getProfileUrl(String str) {
        return new Uri.Builder().path("timeline_user_profile.html").appendQueryParameter("other_scid", str).build().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b getRangeOfClosestMentionString(int i, int i2) {
        List<b> list = this.mRangeArrayList;
        if (list == null) {
            return null;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            b bVar = (b) V.next();
            if (bVar.e(i, i2)) {
                return bVar;
            }
        }
        return null;
    }

    private b getRangeOfNearbyMentionString(int i, int i2) {
        List<b> list = this.mRangeArrayList;
        if (list == null) {
            return null;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            b bVar = (b) V.next();
            if (bVar.d(i, i2)) {
                return bVar;
            }
        }
        return null;
    }

    private String getShortName(String str) {
        if (str != null && l.m(str) != 0) {
            if (l.m(str) > this.maxFriendNameLen) {
                return i.b(str, 0, this.maxFriendNameLen) + "...";
            }
            return str;
        }
        return com.pushsdk.a.d;
    }

    public void addAtFriendList(List<TimelineFriend> list) {
        if (list != null) {
            CollectionUtils.removeNull(list);
            if (l.u(list) > 0) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    addAtFriend((TimelineFriend) V.next());
                }
                updateRangeArrayList();
            }
        }
    }

    public g getAtFormatContent() {
        g gVar = new g();
        Editable text = getText();
        if (text == null) {
            return gVar;
        }
        int i = 0;
        int i2 = 0;
        while (i < l.u(this.mRangeArrayList)) {
            b bVar = (b) l.y(this.mRangeArrayList, i);
            if (bVar.f25052a > i2) {
                gVar.d(getCommonText(text.subSequence(i2, bVar.f25052a).toString()));
                i2 = bVar.f25052a;
            } else {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("type", (Number) 2);
                jsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, "@" + bVar.c.getDisplayName());
                jsonObject.addProperty("link_url", getProfileUrl(bVar.c.getScid()));
                jsonObject.addProperty("at_scid", bVar.c.getScid());
                jsonObject.addProperty("display_name", bVar.c.getDisplayName());
                gVar.d(jsonObject);
                i2 = bVar.b;
                i++;
            }
        }
        if (i2 < text.length()) {
            gVar.d(getCommonText(text.subSequence(i2, text.length()).toString()));
        }
        return gVar;
    }

    public void initShowDraft(g gVar) {
        if (gVar != null && gVar.f() != 0) {
            for (int i = 0; i < gVar.f(); i++) {
                JsonObject asJsonObject = gVar.g(i).getAsJsonObject();
                int g = com.xunmeng.pinduoduo.social.common.util.c.g(asJsonObject, "type");
                String e = com.xunmeng.pinduoduo.social.common.util.c.e(asJsonObject, LiveChatRichSpan.CONTENT_TYPE_CONTENT);
                String e2 = com.xunmeng.pinduoduo.social.common.util.c.e(asJsonObject, "at_scid");
                String e3 = com.xunmeng.pinduoduo.social.common.util.c.e(asJsonObject, "display_name");
                if (g == 2) {
                    if (!TextUtils.isEmpty(e2) && !TextUtils.isEmpty(e3)) {
                        TimelineFriend timelineFriend = new TimelineFriend();
                        timelineFriend.setScid(e2);
                        timelineFriend.setDisplayName(e3);
                        addAtFriend(timelineFriend);
                    }
                } else if (!TextUtils.isEmpty(e)) {
                    addContent(e);
                }
            }
            updateRangeArrayList();
        }
    }

    @Override // com.xunmeng.pinduoduo.rich.emoji.EmojiEditText, android.support.v7.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return new a(super.onCreateInputConnection(editorInfo), true, this);
    }

    public AtEditText(Context context) {
        super(context);
        this.atTextColor = -10521962;
        this.maxFriendNameLen = 4;
        this.mRangeArrayList = new ArrayList();
    }

    public AtEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.atTextColor = -10521962;
        this.maxFriendNameLen = 4;
        this.mRangeArrayList = new ArrayList();
    }

    public AtEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.atTextColor = -10521962;
        this.maxFriendNameLen = 4;
        this.mRangeArrayList = new ArrayList();
    }

    private void addAtFriend(TimelineFriend timelineFriend) {
        Editable text = getText();
        if (text != null) {
            int selectionStart = getSelectionStart();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String str = "@" + getShortName(timelineFriend.getDisplayName()) + " ";
            spannableStringBuilder.append((CharSequence) str);
            spannableStringBuilder.setSpan(new AtUiStyleSpan(this.atTextColor, timelineFriend), spannableStringBuilder.length() - l.m(str), spannableStringBuilder.length() - 1, 33);
            text.insert(selectionStart, spannableStringBuilder, 0, spannableStringBuilder.length());
        }
    }

    private void addContent(String str) {
        Editable text = getText();
        if (text != null) {
            text.insert(getSelectionStart(), str, 0, l.m(str));
        }
    }

    private void updateRangeArrayList() {
        List<b> list;
        AtUiStyleSpan[] atUiStyleSpanArr;
        Editable text = getText();
        if (text != null && (list = this.mRangeArrayList) != null) {
            list.clear();
            for (AtUiStyleSpan atUiStyleSpan : (AtUiStyleSpan[]) text.getSpans(0, text.length(), AtUiStyleSpan.class)) {
                int spanStart = text.getSpanStart(atUiStyleSpan);
                int spanEnd = text.getSpanEnd(atUiStyleSpan);
                TimelineFriend timelineFriend = atUiStyleSpan.f25053a;
                if (l.R(String.valueOf(text.charAt(spanStart)), "@") && timelineFriend != null) {
                    this.mRangeArrayList.add(new b(spanStart, spanEnd, timelineFriend));
                }
            }
        }
    }

    @Override // android.widget.TextView
    protected void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        PLog.logI("Pdd.AtEditText", "onSelectionChanged selStart: " + i + " selEnd: " + i2, "0");
        b rangeOfNearbyMentionString = getRangeOfNearbyMentionString(i, i2);
        if (rangeOfNearbyMentionString == null) {
            return;
        }
        if (i == i2) {
            setSelection(rangeOfNearbyMentionString.f(i));
            return;
        }
        if (i2 < rangeOfNearbyMentionString.b) {
            setSelection(i, rangeOfNearbyMentionString.b);
        }
        if (i > rangeOfNearbyMentionString.f25052a) {
            setSelection(rangeOfNearbyMentionString.f25052a, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.rich.emoji.EmojiEditText, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        PLog.logI("Pdd.AtEditText", "text is " + ((Object) charSequence) + ", start is " + i + ", lengthBefore is " + i2 + ", lengthAfter is " + i3, "0");
        updateRangeArrayList();
    }

    public void setAtTextColor(int i) {
        this.atTextColor = i;
    }

    public void setMaxFriendNameLen(int i) {
        this.maxFriendNameLen = i;
    }
}
