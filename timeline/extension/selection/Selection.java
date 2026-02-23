package com.xunmeng.pinduoduo.timeline.extension.selection;

import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.timeline.extension.selection.Selection;
import com.xunmeng.pinduoduo.util.x;
import java.io.Serializable;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class Selection {
    private final Builder h;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public enum BizType {
        DEFAULT,
        CHAT_FORWARD,
        START_TO_CHAT,
        CHAT_SHARE_TIMELINE,
        CREATE_CHAT_GROUP,
        DELETE_CHAT_GROUP_MEMBER
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class Builder implements Serializable {
        String bizActionPath;
        String bizData;
        String callbackKeycode;
        List<SelectorCeilingModuleBuilder> ceilingModuleList;
        List<String> defaultSelectedScids;
        List<ExtraUserConfig> extraUserConfigList;
        List<String> filterOutScidList;
        boolean hideTitle;
        String limitedSelectedFriendsListStr;
        List<String> limitedSelectedScids;
        String mainTitle;
        String mainTitleRightTag;
        String messageName;
        String multiSubTitle;
        String multiTitle;
        String scene;
        String selectedFriends;
        List<String> selectedScids;
        boolean showGroupCreation;
        boolean showPxqTag;
        String singleSubTitle;
        String singleTitle;
        String tagHintUrl;
        boolean titleTag;
        int titleTagDeductType;
        String titleTagPrefix;
        int transType;
        String unCanceledSelectedFriends;
        List<String> unCanceledSelectedScids;
        BizType bizType = BizType.DEFAULT;
        SelectMode selectMode = SelectMode.ALL;
        ConfirmMode confirmMode = ConfirmMode.SET_RESULT;
        int maxCount = 10;
        int minCount = 0;
        boolean canSelectNone = true;
        ChatShowType chatType = ChatShowType.NONE;

        public static Builder get() {
            return new Builder();
        }

        public Selection build() {
            return new Selection(this);
        }

        public Builder setBizType(BizType bizType, String str) {
            this.bizType = bizType;
            this.bizData = str;
            return this;
        }

        public Builder setBizType(BizType bizType, JSONObject jSONObject) {
            this.bizType = bizType;
            this.bizData = String.valueOf(jSONObject);
            return this;
        }

        public Builder setMessageName(String str) {
            this.confirmMode = ConfirmMode.MESSAGE;
            this.messageName = str;
            return this;
        }

        private Builder() {
        }

        public Builder setSelectedFriends(List<?> list) {
            this.selectedFriends = JSONFormatUtils.toJson(list);
            return this;
        }

        public Builder setUnCanceledSelectedFriends(List<?> list) {
            this.unCanceledSelectedFriends = JSONFormatUtils.toJson(list);
            return this;
        }

        public Builder scene(String str) {
            this.scene = str;
            return this;
        }

        public Builder setBizActionPath(String str) {
            this.bizActionPath = str;
            return this;
        }

        public Builder setBizData(String str) {
            this.bizData = str;
            return this;
        }

        public Builder setBizType(BizType bizType) {
            this.bizType = bizType;
            return this;
        }

        void setCallbackKeycode(String str) {
            this.callbackKeycode = str;
        }

        public Builder setCanSelectNone(boolean z) {
            this.canSelectNone = z;
            return this;
        }

        public Builder setCeilingModuleList(List<SelectorCeilingModuleBuilder> list) {
            this.ceilingModuleList = list;
            return this;
        }

        public Builder setChatType(ChatShowType chatShowType) {
            this.chatType = chatShowType;
            return this;
        }

        public Builder setConfirmMode(ConfirmMode confirmMode) {
            this.confirmMode = confirmMode;
            return this;
        }

        public Builder setDefaultSelectedScids(List<String> list) {
            this.defaultSelectedScids = list;
            return this;
        }

        public Builder setExtraUserConfigList(List<ExtraUserConfig> list) {
            this.extraUserConfigList = list;
            return this;
        }

        public Builder setFilterOutScidList(List<String> list) {
            this.filterOutScidList = list;
            return this;
        }

        public Builder setHideTitle(boolean z) {
            this.hideTitle = z;
            return this;
        }

        public Builder setLimitedSelectedFriendsListStr(String str) {
            this.limitedSelectedFriendsListStr = str;
            return this;
        }

        public Builder setLimitedSelectedScids(List<String> list) {
            this.limitedSelectedScids = list;
            return this;
        }

        public Builder setMainTitle(String str) {
            this.mainTitle = str;
            return this;
        }

        public Builder setMainTitleRightTag(String str) {
            this.mainTitleRightTag = str;
            return this;
        }

        public Builder setMaxCount(int i) {
            this.maxCount = i;
            return this;
        }

        public Builder setMinCount(int i) {
            this.minCount = i;
            return this;
        }

        public Builder setMultiSubTitle(String str) {
            this.multiSubTitle = str;
            return this;
        }

        public Builder setMultiTitle(String str) {
            this.multiTitle = str;
            return this;
        }

        public Builder setSelectMode(SelectMode selectMode) {
            this.selectMode = selectMode;
            return this;
        }

        public Builder setSelectedScids(List<String> list) {
            this.selectedScids = list;
            return this;
        }

        @Deprecated
        public Builder setShowGroupCreation(boolean z) {
            this.showGroupCreation = z;
            return this;
        }

        public Builder setSingleSubTitle(String str) {
            this.singleSubTitle = str;
            return this;
        }

        public Builder setSingleTitle(String str) {
            this.singleTitle = str;
            return this;
        }

        public Builder setTagHintUrl(String str) {
            this.tagHintUrl = str;
            return this;
        }

        public Builder setTitleTag(boolean z) {
            this.titleTag = z;
            return this;
        }

        public Builder setTitleTagDeductType(int i) {
            this.titleTagDeductType = i;
            return this;
        }

        public Builder setTitleTagPrefix(String str) {
            this.titleTagPrefix = str;
            return this;
        }

        public Builder setTransType(int i) {
            this.transType = i;
            return this;
        }

        public Builder setUnCanceledSelectedScids(List<String> list) {
            this.unCanceledSelectedScids = list;
            return this;
        }

        public Builder showPxqTag(boolean z) {
            this.showPxqTag = z;
            return this;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public enum ChatShowType {
        SINGLE,
        MIXED,
        MALL_MOMENTS,
        MALL_OFFICIAL,
        NONE
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public enum ConfirmMode {
        CONSUME_BY_SELF,
        MESSAGE,
        SET_RESULT
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public enum SelectMode {
        SINGLE_ONLY,
        MULTI_ONLY,
        ALL
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void e(Bundle bundle);

        void f();

        void g(boolean z);
    }

    private void i(Context context, Fragment fragment, int i) {
        j(context, fragment, i, 3);
    }

    private FragmentActivity k(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            boolean z = true;
            if (Build.VERSION.SDK_INT < 17 ? fragmentActivity.isFinishing() : fragmentActivity.isDestroyed()) {
                z = false;
            }
            if (z) {
                return fragmentActivity;
            }
            return null;
        } else if (context instanceof ContextWrapper) {
            return k(((ContextWrapper) context).getBaseContext());
        } else {
            return null;
        }
    }

    public void b(Fragment fragment) {
        a(fragment, -1);
    }

    public void c(Context context) {
        j(context, null, -1, 3);
    }

    public void d(FragmentActivity fragmentActivity, a aVar) {
        e(fragmentActivity, aVar, 3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(com.xunmeng.pinduoduo.api_router.interfaces.d dVar, Builder builder) {
        if (builder.transType == 0) {
            dVar.C(R.anim.pdd_res_0x7f010064, R.anim.pdd_res_0x7f010065);
        }
    }

    private void j(Context context, Fragment fragment, int i, int i2) {
        try {
            Uri build = new Uri.Builder().path("timeline_friends_selection.html").appendQueryParameter("pr_page_strategy", String.valueOf(i2)).appendQueryParameter("needs_login", "1").build();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("selection", JSONFormatUtils.toJson(this.h));
            final com.xunmeng.pinduoduo.api_router.interfaces.d s = RouterService.getInstance().builder(context, build.toString()).x(i, fragment).s(jSONObject);
            f.c(this.h).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(s) { // from class: com.xunmeng.pinduoduo.timeline.extension.selection.b
                private final com.xunmeng.pinduoduo.api_router.interfaces.d b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    Selection.g(this.b, (Selection.Builder) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = s;
                }
            });
            s.r();
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public void f(Context context, a aVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075aX", "0");
        FragmentActivity k = k(context);
        if (k == null) {
            return;
        }
        this.h.setHideTitle(true);
        this.h.setCallbackKeycode(e.b(k, aVar));
        j.w().b("timeline_friends_selector_container_popup.html").d(JSONFormatUtils.toJson(this.h)).l().o(500).A(k);
    }

    Selection(Builder builder) {
        this.h = builder;
    }

    public void a(Fragment fragment, int i) {
        i(fragment.getContext(), fragment, i);
    }

    public void e(FragmentActivity fragmentActivity, a aVar, int i) {
        if (!x.a(fragmentActivity)) {
            return;
        }
        this.h.setCallbackKeycode(e.b(fragmentActivity, aVar));
        j(fragmentActivity, null, -1, i);
    }
}
