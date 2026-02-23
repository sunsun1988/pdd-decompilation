package com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel;

import android.app.Activity;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.widget.MonitorContextMenuEditText;
import com.xunmeng.pinduoduo.chat.biz.multiMedia.b;
import com.xunmeng.pinduoduo.chat.biz.userSize.ChatMallSuggestionResponse;
import com.xunmeng.pinduoduo.chat.chatBiz.a.q;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.ChatVoiceInputPanel;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.model.MallChatViewModel;
import com.xunmeng.pinduoduo.chat.chatBiz.view.utils.c;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ChatBottomContainer;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ab;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model.CallInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.widget.ChatSuggestionView;
import com.xunmeng.pinduoduo.chat.foundation.widget.EventCapturingLinearLayout;
import com.xunmeng.pinduoduo.chat.foundation.widget.a;
import com.xunmeng.pinduoduo.chat.foundation.widget.h;
import com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.MallChatInputPanelView;
import com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.a;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.model.ChatViewModel;
import com.xunmeng.pinduoduo.chat.service.chatInfo.ChatInfo;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.submsg.GifMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.util.ChatStorageType;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatEntity;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatSuggestionResponse;
import com.xunmeng.pinduoduo.deprecated.chat.entity.TopAction;
import com.xunmeng.pinduoduo.deprecated.chat.model.MallHttpCaller;
import com.xunmeng.pinduoduo.deprecated.chat.model.MallSessionModel;
import com.xunmeng.pinduoduo.deprecated.chat.model.OrderStatusModel;
import com.xunmeng.pinduoduo.deprecated.chat.response.MallChatOrderStatusResponse;
import com.xunmeng.pinduoduo.deprecated.commonChat.common.viewholder.OnImageActionClickListener;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.permission.scene_manager.j;
import com.xunmeng.pinduoduo.rich.BottomBoardContainer;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MallChatInputPanelView implements IMallChatInputPanelView {
    public static com.android.efix.a efixTag;
    private boolean createdFlag;
    public String editStrBeforeInput;
    public MonitorContextMenuEditText etMsg;
    private com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.a iMessagePush;
    public ImageView imgGifIcon;
    private ImageView imgPlusMore;
    public com.xunmeng.pinduoduo.chat.chatBiz.view.utils.c keyboardMonitorV2;
    private com.xunmeng.pinduoduo.chat.biz.d.a locationPresenter;
    public ChatBottomContainer mBottomContainer;
    private ChatEntity mChatEntity;
    private ChatSuggestionView mChatSuggestionView;
    public PDDFragment mFragment;
    public com.xunmeng.pinduoduo.deprecated.chat.b mMallChatView;
    public String mMallId;
    public MsgPageProps mProps;
    private String mReferPage;
    private com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a.a mReplyView;
    private View mRootView;
    public ChatInfo.FunctionControl mShowControlConfig;
    private String mTakePhotoFilePath;
    private String mTakeVideoFilePath;
    public com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.b mTopActionView;
    private ImageView mVoiceInputBtn;
    public com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b mallClickActionContext;
    private cf replyPresenter;
    private com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.model.h reportTypingModel;
    private TextView tvSendBtn;
    public a.C0537a gifBubbleBuilder = null;
    public ArrayList<String> mSelectPath = new ArrayList<>();
    public boolean mShowKeyBoard = false;
    private boolean mIsReport = false;
    public boolean mDraftSaved = false;
    public boolean isNeedAnimateDownWhenHideKeyboard = false;
    public boolean fixOverPanelScroll = true;
    private boolean isLifecycleFirstCreate = false;
    private boolean mSupportMallVideoCall = false;
    private boolean fixInputTextHeight = com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_fix_input_text_height_5770", true);

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.MallChatInputPanelView$10  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass10 extends CMTCallback<MallChatOrderStatusResponse> {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f11544a;
        final /* synthetic */ com.xunmeng.pinduoduo.chat.chatBiz.a.c b;

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: d */
        public void onResponseSuccess(int i, MallChatOrderStatusResponse mallChatOrderStatusResponse) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), mallChatOrderStatusResponse}, this, f11544a, false, 5382).f1422a) {
                return;
            }
            this.b.d();
            if (mallChatOrderStatusResponse != null && mallChatOrderStatusResponse.hasOrder()) {
                com.xunmeng.pinduoduo.chat.biz.multiMedia.b.c(MallChatInputPanelView.this.getContext()).a(new b.C0520b("从电脑发送文件", new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.bv

                    /* renamed from: a  reason: collision with root package name */
                    private final MallChatInputPanelView.AnonymousClass10 f11598a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f11598a.f(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11598a = this;
                    }
                }).j("https://img.pddpic.com/a/chat-lego/send_file_from_pc.png", 0)).a(new b.C0520b("从手机发送文件", new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.bw

                    /* renamed from: a  reason: collision with root package name */
                    private final MallChatInputPanelView.AnonymousClass10 f11599a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f11599a.e(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11599a = this;
                    }
                }).j("https://img.pddpic.com/a/chat-lego/send_file_from_mobile.png", 0)).b();
                EventTrackSafetyUtils.with(MallChatInputPanelView.this.getContext()).pageElSn(6096345).impr().track();
                return;
            }
            ActivityToastUtil.showActivityToast((Activity) MallChatInputPanelView.this.getContext(), "您在该店铺无订单，暂不支持发送文件");
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            if (com.android.efix.d.c(new Object[]{exc}, this, f11544a, false, 5384).f1422a) {
                return;
            }
            super.onFailure(exc);
            this.b.d();
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f11544a, false, 5385).f1422a) {
                return;
            }
            super.onResponseError(i, httpError);
            this.b.d();
        }

        AnonymousClass10(com.xunmeng.pinduoduo.chat.chatBiz.a.c cVar) {
            this.b = cVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(View view) {
            PermissionManager.requestWriteStoragePermission(new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.MallChatInputPanelView.10.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f11545a;

                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                public void onSuccessCallBack() {
                    if (com.android.efix.d.c(new Object[0], this, f11545a, false, 5386).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.chat.biz.selectFile.n.a(MallChatInputPanelView.this.mFragment, ConversationInfo.CONVERSATION_SUB_TYPE_MALL);
                }

                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                public void onFailedCallBack() {
                }
            });
            EventTrackSafetyUtils.with(MallChatInputPanelView.this.getContext()).pageElSn(6096347).click().track();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(View view) {
            RouterService.getInstance().go(MallChatInputPanelView.this.getContext(), com.xunmeng.pinduoduo.chat.foundation.utils.n.f(MallChatInputPanelView.this.mMallId), null);
            EventTrackSafetyUtils.with(MallChatInputPanelView.this.getContext()).pageElSn(6096346).click().track();
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.MallChatInputPanelView$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass4 extends NetworkWrapV2.a<Boolean> {
        public static com.android.efix.a e;
        final /* synthetic */ int f;
        final /* synthetic */ TopAction g;

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2.a
        /* renamed from: i */
        public void a(NetworkWrapV2.b bVar, Boolean bool) {
            if (com.android.efix.d.c(new Object[]{bVar, bool}, this, e, false, 5371).f1422a) {
                return;
            }
            int i = this.f;
            if (i == 1) {
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(MallChatInputPanelView.this.mTopActionView, bj.f11587a);
                ToastUtil.showCustomToast("已关闭");
            } else if (i == 2) {
                com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.b bVar2 = MallChatInputPanelView.this.mTopActionView;
                final TopAction topAction = this.g;
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(bVar2, new com.xunmeng.pinduoduo.chat.api.foundation.c(topAction) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.bk

                    /* renamed from: a  reason: collision with root package name */
                    private final TopAction f11588a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        ((com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.b) obj).d(this.f11588a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11588a = topAction;
                    }
                });
                ToastUtil.showCustomToast("已删除");
            }
            com.xunmeng.pinduoduo.chat.base.c.s.a("MallChatInputPanelView", "error: " + com.xunmeng.pinduoduo.chat.api.foundation.f.e(bVar) + ", result: " + com.xunmeng.pinduoduo.chat.api.foundation.f.e(bool));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Class cls, int i, TopAction topAction) {
            super(cls);
            this.f = i;
            this.g = topAction;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.MallChatInputPanelView$5  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass5 implements c.a {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f11549a;

        @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.utils.c.a
        public void b(boolean z) {
            if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f11549a, false, 5373).f1422a) {
                return;
            }
            MallChatInputPanelView.this.mShowKeyBoard = z;
            boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(MallChatInputPanelView.this.mProps).g(bl.f11589a).g(bm.f11590a).g(bn.f11591a).c(false));
            if (MallChatInputPanelView.this.fixOverPanelScroll && !MallChatInputPanelView.this.isActivityHasFocus()) {
                if (!MallChatInputPanelView.this.isNeedAnimateDownWhenHideKeyboard) {
                    MallChatInputPanelView.this.mBottomContainer.l(MallChatInputPanelView.this.mProps.fragment, true);
                }
                if (!g) {
                    return;
                }
            }
            MallChatInputPanelView.this.mMallChatView.af(Event.obtain("msg_flow_sroll_to_bottom", null));
            if (z) {
                MallChatInputPanelView.this.mBottomContainer.j(MallChatInputPanelView.this.mProps.fragment, MallChatInputPanelView.this.keyboardMonitorV2.b);
                MallChatInputPanelView.this.etMsg.setCursorVisible(true);
                MallChatInputPanelView.this.showSendBtnIfNeed();
                MallChatInputPanelView.this.mMallChatView.af(Event.obtain("msg_show_bottom_input_or_soft_tag", null));
            } else {
                if (!MallChatInputPanelView.this.isNeedAnimateDownWhenHideKeyboard) {
                    MallChatInputPanelView.this.mBottomContainer.l(MallChatInputPanelView.this.mProps.fragment, true);
                }
                if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_use_invalid_method_6050", false)) {
                    if (MallChatInputPanelView.this.mMallChatView.br() != 0) {
                        MallChatInputPanelView.this.etMsg.setCursorVisible(true);
                    } else {
                        MallChatInputPanelView.this.etMsg.setCursorVisible(false);
                    }
                }
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072YO\u0005\u0007%b\u0005\u0007%b", "0", Boolean.valueOf(z), Boolean.valueOf(MallChatInputPanelView.this.isNeedAnimateDownWhenHideKeyboard));
            MallChatInputPanelView.this.isNeedAnimateDownWhenHideKeyboard = false;
        }

        AnonymousClass5() {
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.MallChatInputPanelView$6  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass6 implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f11550a;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (com.android.efix.d.c(new Object[]{editable}, this, f11550a, false, 5376).f1422a) {
                return;
            }
            MallChatInputPanelView.this.mDraftSaved = false;
            String str = null;
            if (editable != null) {
                str = com.xunmeng.pinduoduo.aop_defensor.l.l(editable.toString());
            }
            if (TextUtils.equals(MallChatInputPanelView.this.editStrBeforeInput, str)) {
                return;
            }
            MallChatInputPanelView.this.suggestion(str);
            MallChatInputPanelView mallChatInputPanelView = MallChatInputPanelView.this;
            mallChatInputPanelView.reportTyping(mallChatInputPanelView.mMallId);
            if (!TextUtils.isEmpty(str)) {
                MallChatInputPanelView.this.getChatSuggestionView().setValid(true);
                final GifMessage c = com.xunmeng.pinduoduo.chat.biz.emotion.b.b.a.a().c(editable.toString());
                if (c != null) {
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "MallChatInputPanelView#gifBubbleBuilder", new Runnable(this, c) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.bo

                        /* renamed from: a  reason: collision with root package name */
                        private final MallChatInputPanelView.AnonymousClass6 f11592a;
                        private final GifMessage b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f11592a.d(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f11592a = this;
                            this.b = c;
                        }
                    }, 100L);
                }
            } else {
                MallChatInputPanelView.this.getChatSuggestionView().setValid(false);
            }
            if ((TextUtils.isEmpty(MallChatInputPanelView.this.editStrBeforeInput) && !TextUtils.isEmpty(str)) || (!TextUtils.isEmpty(MallChatInputPanelView.this.editStrBeforeInput) && TextUtils.isEmpty(str))) {
                MallChatInputPanelView.this.mBottomContainer.h(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.bp

                    /* renamed from: a  reason: collision with root package name */
                    private final MallChatInputPanelView.AnonymousClass6 f11593a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        this.f11593a.c((ChatVoiceInputPanel) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11593a = this;
                    }
                });
            }
            MallChatInputPanelView.this.etMsg.setMaxHeight(ScreenUtil.dip2px(91.0f) + MallChatInputPanelView.this.etMsg.getPaddingTop() + MallChatInputPanelView.this.etMsg.getPaddingBottom());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (com.android.efix.d.c(new Object[]{charSequence, new Integer(i), new Integer(i2), new Integer(i3)}, this, f11550a, false, 5374).f1422a) {
                return;
            }
            MallChatInputPanelView.this.editStrBeforeInput = com.xunmeng.pinduoduo.aop_defensor.l.l(charSequence.toString());
        }

        AnonymousClass6() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(ChatVoiceInputPanel chatVoiceInputPanel) {
            if (chatVoiceInputPanel == null || chatVoiceInputPanel.getVisibility() != 0) {
                MallChatInputPanelView.this.toggleSendAndPlusView();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(final GifMessage gifMessage) {
            if (MallChatInputPanelView.this.mProps.fragment.isAdded()) {
                MallChatInputPanelView.this.gifBubbleBuilder = com.xunmeng.pinduoduo.chat.foundation.a.a().d(MallChatInputPanelView.this.mProps.fragment.getContext(), gifMessage, new View.OnClickListener(this, gifMessage) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.bq

                    /* renamed from: a  reason: collision with root package name */
                    private final MallChatInputPanelView.AnonymousClass6 f11594a;
                    private final GifMessage b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f11594a.e(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11594a = this;
                        this.b = gifMessage;
                    }
                }, MallChatInputPanelView.this.imgGifIcon);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(GifMessage gifMessage, View view) {
            MallChatInputPanelView.this.bridge$lambda$1$MallChatInputPanelView(gifMessage);
            MallChatInputPanelView.this.etMsg.setText(com.pushsdk.a.d);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.MallChatInputPanelView$7  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass7 extends CMTCallback<ChatMallSuggestionResponse> {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f11551a;

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: c */
        public void onResponseSuccess(int i, ChatMallSuggestionResponse chatMallSuggestionResponse) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), chatMallSuggestionResponse}, this, f11551a, false, 5375).f1422a) {
                return;
            }
            ChatSuggestionResponse chatSuggestionResponse = (ChatSuggestionResponse) m.b.a(chatMallSuggestionResponse).g(br.f11595a).b();
            if (chatSuggestionResponse != null && !com.xunmeng.pinduoduo.chat.base.c.b.b(chatSuggestionResponse.getList())) {
                MallChatInputPanelView.this.getChatSuggestionView().b(chatSuggestionResponse);
                NewEventTrackerUtils.with(MallChatInputPanelView.this.getContext()).pageElSn(3393121).append(LiveChatRichSpan.CONTENT_TYPE_CONTENT, chatSuggestionResponse.getList().toString()).append("mall_id", MallChatInputPanelView.this.mMallId).impr().track();
                return;
            }
            MallChatInputPanelView.this.getChatSuggestionView().b(null);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            if (com.android.efix.d.c(new Object[]{exc}, this, f11551a, false, 5377).f1422a) {
                return;
            }
            MallChatInputPanelView.this.getChatSuggestionView().b(null);
        }

        AnonymousClass7() {
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.MallChatInputPanelView$8  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass8 extends CMTCallback<MallChatOrderStatusResponse> {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f11552a;
        final /* synthetic */ com.xunmeng.pinduoduo.chat.chatBiz.a.c b;

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: d */
        public void onResponseSuccess(int i, MallChatOrderStatusResponse mallChatOrderStatusResponse) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), mallChatOrderStatusResponse}, this, f11552a, false, 5379).f1422a) {
                return;
            }
            boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(MallChatInputPanelView.this.mProps).g(bs.f11596a).g(bt.f11597a).c(false));
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Zb\u0005\u0007%1$s\u0005\u0007%2$s", "0", Boolean.valueOf(g), com.xunmeng.pinduoduo.chat.api.foundation.f.e(mallChatOrderStatusResponse));
            if (g) {
                if (mallChatOrderStatusResponse != null) {
                    NewEventTrackerUtils.with(MallChatInputPanelView.this.getContext()).pageElSn(98827).append("page_sn", "10041").click().track();
                    if (!mallChatOrderStatusResponse.hasOrder()) {
                        this.b.d();
                        ToastUtil.showCustomToast(ImString.get(R.string.app_chat_disable_red_coupon_no_order));
                        return;
                    }
                    String str = MallChatInputPanelView.this.mMallId;
                    Context context = MallChatInputPanelView.this.getContext();
                    com.xunmeng.pinduoduo.deprecated.chat.b n = MallChatInputPanelView.this.mallClickActionContext.n();
                    com.xunmeng.pinduoduo.chat.chatBiz.a.c cVar = this.b;
                    cVar.getClass();
                    com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.c.f(str, context, n, bu.a(cVar));
                    return;
                }
                ToastUtil.showCustomToast(ImString.getString((int) R.string.app_chat_like_network_error));
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            if (com.android.efix.d.c(new Object[]{exc}, this, f11552a, false, 5383).f1422a) {
                return;
            }
            super.onFailure(exc);
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_chat_like_network_error));
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f11552a, false, 5381).f1422a) {
                return;
            }
            super.onResponseError(i, httpError);
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_chat_like_network_error));
        }

        AnonymousClass8(com.xunmeng.pinduoduo.chat.chatBiz.a.c cVar) {
            this.b = cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: autoExecClickAction */
    public void lambda$handleMessagePush$36$MallChatInputPanelView(ClickAction clickAction) {
        if (!com.android.efix.d.c(new Object[]{clickAction}, this, efixTag, false, 5358).f1422a && com.xunmeng.pinduoduo.aop_defensor.l.R(clickAction.getName(), "common_lists")) {
            onClickTopAction(clickAction, 0);
        }
    }

    private void editRevokeMsg(Object obj) {
        if (!com.android.efix.d.c(new Object[]{obj}, this, efixTag, false, 5354).f1422a && (obj instanceof Message)) {
            Message message = (Message) obj;
            String b = com.xunmeng.pinduoduo.chat.mallsdk.impl.node.af.b(com.xunmeng.pinduoduo.chat.mallsdk.impl.node.af.a(com.aimi.android.common.auth.b.g(), message.getMsgId()));
            if (!TextUtils.isEmpty(b)) {
                LstMessage lstMessage = (LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.a(b, LstMessage.class);
                if (lstMessage.getType() != 0) {
                    return;
                }
                String content = lstMessage.getContent();
                if (!TextUtils.isEmpty(content) && !TextUtils.isEmpty(com.xunmeng.pinduoduo.aop_defensor.l.l(content))) {
                    inputText(false, false, com.xunmeng.pinduoduo.aop_defensor.l.l(content), false);
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("MallChatInputPanelView#editRevokeMsg", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.al

                        /* renamed from: a  reason: collision with root package name */
                        private final MallChatInputPanelView f11564a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f11564a.lambda$editRevokeMsg$31$MallChatInputPanelView();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f11564a = this;
                        }
                    }, 400L);
                }
                final JsonObject quoteMsg = lstMessage.getQuoteMsg();
                if (quoteMsg != null && (message instanceof MMessage)) {
                    MMessage mMessage = (MMessage) message;
                    if (!mMessage.getMessageExt().quoteMsgRevoked && !mMessage.getMessageExt().quoteMsgDeleted && com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_revoke_msg_edit_quotemsg_5790", true)) {
                        final String str = (String) m.b.a(quoteMsg).g(am.f11565a).g(an.f11566a).c(com.pushsdk.a.d);
                        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MallChatInputPanelView#revokeMsg", new Runnable(this, str, quoteMsg) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.ao

                            /* renamed from: a  reason: collision with root package name */
                            private final MallChatInputPanelView f11567a;
                            private final String b;
                            private final JsonObject c;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f11567a.lambda$editRevokeMsg$34$MallChatInputPanelView(this.b, this.c);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f11567a = this;
                                this.b = str;
                                this.c = quoteMsg;
                            }
                        });
                        return;
                    }
                }
                this.replyPresenter.a(Event.obtain("inputpanel_reply_layout_close_click_event", null));
                hideReplyLayout();
            }
        }
    }

    private List<ImageAction> getBottomActions() {
        ChatInfo.FunctionControl functionControl;
        ChatInfo.FunctionControl functionControl2;
        String str;
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 5359);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList(6);
        ChatInfo.FunctionControl functionControl3 = this.mShowControlConfig;
        if (functionControl3 == null || functionControl3.isCombinePayment()) {
            arrayList.add(new ImageAction.Builder().logoRes("\ue952").logoResSize(28).name(ImString.get(R.string.app_chat_action_combined_payment)).type(13).build());
        }
        ChatInfo.FunctionControl functionControl4 = this.mShowControlConfig;
        if (functionControl4 == null || functionControl4.isActionOrder()) {
            arrayList.add(new ImageAction.Builder().logoRes("\ue862").logoResSize(25).name(ImString.getString((int) R.string.app_chat_action_order)).type(1).build());
        }
        if (isPddOfficial() && com.xunmeng.pinduoduo.chat.foundation.utils.z.f()) {
            ImageAction build = new ImageAction.Builder().logoRes("\ue952").logoResSize(28).name(ImString.get(R.string.app_chat_action_combined_payment)).type(13).build();
            if (!arrayList.contains(build)) {
                arrayList.add(build);
            }
        }
        arrayList.add(new ImageAction.Builder().logoRes("\ue865").logoResSize(20).name(ImString.getString((int) R.string.app_chat_action_gallery)).type(2).build());
        arrayList.add(new ImageAction.Builder().logoRes("\ue85e").logoResSize(25).name(ImString.getString((int) R.string.app_chat_action_capture)).type(3).build());
        ChatInfo.FunctionControl functionControl5 = this.mShowControlConfig;
        if (functionControl5 == null || functionControl5.isVideotape()) {
            arrayList.add(new ImageAction.Builder().logoRes("\ue85d").logoResSize(25).name(ImString.getString((int) R.string.app_chat_action_video_record)).type(10).build());
        }
        ChatInfo.FunctionControl functionControl6 = this.mShowControlConfig;
        if (functionControl6 != null && functionControl6.isVoiceCall()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000730B", "0");
            if (!com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.a.j() && !com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.d.b().f10623a) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000730O", "0");
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000730N", "0");
                if (this.mShowControlConfig.isVideoCall() && com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.a.g()) {
                    z = true;
                }
                this.mSupportMallVideoCall = z;
                ImageAction.Builder builder = new ImageAction.Builder();
                if (this.mSupportMallVideoCall) {
                    str = "\ue68d";
                } else {
                    str = "\ue846";
                }
                arrayList.add(builder.logoRes(str).useLocalIconFont(this.mSupportMallVideoCall).logoResSize(25).name(ImString.get(R.string.app_chat_action_voice)).type(17).build());
            }
        }
        if (!com.xunmeng.pinduoduo.deprecated.chat.a.a.e(this.mMallId)) {
            ChatInfo.FunctionControl functionControl7 = this.mShowControlConfig;
            if (functionControl7 == null || functionControl7.isRedEnvolope()) {
                arrayList.add(new ImageAction.Builder().logoRes("\ue807").logoResSize(35).name(ImString.get(R.string.app_chat_action_pay)).type(6).build());
            }
            if (com.xunmeng.pinduoduo.chat.biz.d.a.d() && com.xunmeng.pinduoduo.chat.biz.d.a.b && ((functionControl2 = this.mShowControlConfig) == null || functionControl2.isLocation())) {
                arrayList.add(new ImageAction.Builder().logoRes("\ue9cf").logoResSize(29).name("位置").type(19).build());
            }
            ChatInfo.FunctionControl functionControl8 = this.mShowControlConfig;
            if (functionControl8 == null || functionControl8.isActionComplain()) {
                ImageAction build2 = new ImageAction.Builder().logoRes("\ue861").logoResSize(24).name(ImString.get(R.string.complaint_btn_action)).type(4).build();
                build2.setEnableRes("\ue861");
                build2.setDisableRes("\ue861");
                arrayList.add(build2);
            }
            if (!com.xunmeng.pinduoduo.chat.foundation.utils.z.g() && (functionControl = this.mShowControlConfig) != null && functionControl.isActionServiceProgress()) {
                arrayList.add(new ImageAction.Builder().logoDrawableRes(R.drawable.pdd_res_0x7f070170).name("服务进度").type(27).build());
            }
        }
        return arrayList;
    }

    private String getOfficialMallId() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 5357);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (NewAppConfig.c()) {
            return "1";
        }
        return "606";
    }

    private com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.b getTopActionView() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 5335);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.b) c.b;
        }
        if (this.mTopActionView == null) {
            this.mTopActionView = new com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.b(this.mProps, (RecyclerView) this.mRootView.findViewById(R.id.pdd_res_0x7f09148e), new com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.a() { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.MallChatInputPanelView.12
                public static com.android.efix.a c;

                @Override // com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.a
                public void a(TopAction topAction, int i) {
                    if (com.android.efix.d.c(new Object[]{topAction, new Integer(i)}, this, c, false, 5389).f1422a) {
                        return;
                    }
                    MallChatInputPanelView.this.onClickTopAction(topAction.getClick_action(), i);
                    NewEventTrackerUtils.with(MallChatInputPanelView.this.mProps.fragment).pageElSn(5584090).append("name", topAction.getText()).append("button_id", (String) m.b.a(topAction).g(bx.f11600a).g(by.f11601a).c(com.pushsdk.a.d)).append("action_id", m.b.a(topAction).g(bz.f11602a).g(ca.f11604a).c(0)).append("params", (String) m.b.a(topAction).g(cb.f11605a).g(cc.f11606a).g(cd.f11607a).c(com.pushsdk.a.d)).click().track();
                }

                @Override // com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.a
                public void b(TopAction topAction, int i) {
                    if (com.android.efix.d.c(new Object[]{topAction, new Integer(i)}, this, c, false, 5390).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.chat.api.foundation.m.a(MallChatInputPanelView.this.mTopActionView, ce.f11608a);
                    MallChatInputPanelView.this.requestDeleteTopAction(i, topAction);
                }
            });
        }
        return this.mTopActionView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: handleMessagePush */
    public void lambda$initListener$6$MallChatInputPanelView(JsonObject jsonObject) {
        final ClickAction clickAction;
        if (!com.android.efix.d.c(new Object[]{jsonObject}, this, efixTag, false, 5356).f1422a && jsonObject != null && jsonObject.has("type")) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000730k\u0005\u0007%s", "0", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject));
            JsonElement jsonElement = jsonObject.get("type");
            JsonObject asJsonObject = jsonObject.getAsJsonObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
            if (jsonElement.isJsonPrimitive() && asJsonObject != null && jsonElement.getAsInt() == 80 && asJsonObject.has("click_action") && (clickAction = (ClickAction) com.xunmeng.pinduoduo.chat.api.foundation.f.d(asJsonObject.getAsJsonObject("click_action"), ClickAction.class)) != null && clickAction.getParams() != null && clickAction.getParams().has("data_params") && clickAction.getParams().has("mall_id") && com.xunmeng.pinduoduo.aop_defensor.l.R(this.mMallId, getOfficialMallId())) {
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("MallChatInputPanelView#handleMessagePush", new Runnable(this, clickAction) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.aq

                    /* renamed from: a  reason: collision with root package name */
                    private final MallChatInputPanelView f11568a;
                    private final ClickAction b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f11568a.lambda$handleMessagePush$36$MallChatInputPanelView(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11568a = this;
                        this.b = clickAction;
                    }
                });
            }
        }
    }

    private void hideSendBtn() {
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 5321).f1422a && this.tvSendBtn.getVisibility() == 0) {
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.b.a.a("no_empty", 200L, this.imgPlusMore, this.tvSendBtn, new MonitorContextMenuEditText(getContext()), null);
        }
    }

    private void hideSoftInput() {
        PDDFragment pDDFragment;
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 5361).f1422a && (pDDFragment = (PDDFragment) m.b.a(this.mProps).g(as.f11570a).b()) != null) {
            pDDFragment.hideSoftInputFromWindow(pDDFragment.getContext(), pDDFragment.getView());
        }
    }

    private void hideSoftInputOrPanel() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5313).f1422a) {
            return;
        }
        if (isShowKeyboard()) {
            hideSoftInput();
        } else if (this.mBottomContainer.k(this.mProps.fragment)) {
            hidePanel();
        }
    }

    private void initChatView(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, efixTag, false, 5295).f1422a) {
            return;
        }
        this.imgPlusMore = (ImageView) view.findViewById(R.id.pdd_res_0x7f09094e);
        NewEventTrackerUtils.with(getContext()).pageElSn(1588135).impr().track();
        this.imgGifIcon = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a9d);
        MonitorContextMenuEditText monitorContextMenuEditText = (MonitorContextMenuEditText) view.findViewById(R.id.pdd_res_0x7f090624);
        this.etMsg = monitorContextMenuEditText;
        monitorContextMenuEditText.setContextMenuListener(new MonitorContextMenuEditText.a() { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.MallChatInputPanelView.1
            public static com.android.efix.a b;

            @Override // com.xunmeng.pinduoduo.chat.base.widget.MonitorContextMenuEditText.a
            public void a(int i) {
                if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 5369).f1422a && i == 16908322) {
                    EventTrackSafetyUtils.with(MallChatInputPanelView.this.mProps.fragment).pageElSn(66403).op(EventStat.Op.PASTE).track();
                }
            }
        });
        this.etMsg.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.b

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11578a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f11578a.lambda$initChatView$1$MallChatInputPanelView(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11578a = this;
            }
        });
        if (Build.VERSION.SDK_INT >= 26 && com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_fix_auto_fill_error_5080", true)) {
            this.etMsg.setImportantForAutofill(8);
        }
        this.fixOverPanelScroll = com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_fix_over_panel_scroll_5100", true);
        this.tvSendBtn = (TextView) view.findViewById(R.id.pdd_res_0x7f091b41);
        this.mVoiceInputBtn = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c7d);
        if (isPddOfficial() && Build.VERSION.SDK_INT >= 16) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.mVoiceInputBtn, 0);
            NewEventTrackerUtils.with(getContext()).pageElSn(3862331).append("type", 1).impr().track();
        } else if (!isPddOfficial() && Build.VERSION.SDK_INT >= 16) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.mVoiceInputBtn, 0);
            NewEventTrackerUtils.with(getContext()).pageElSn(3862331).append("type", 1).impr().track();
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.mVoiceInputBtn, 8);
        }
        com.xunmeng.pinduoduo.chat.chatBiz.view.utils.c f = new com.xunmeng.pinduoduo.chat.chatBiz.view.utils.c(this.mFragment.getActivity()).f();
        this.keyboardMonitorV2 = f;
        f.f10473a = new AnonymousClass5();
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.imgGifIcon, 0);
        this.mBottomContainer = (ChatBottomContainer) view.findViewById(R.id.pdd_res_0x7f090de0);
        this.mReplyView = new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a.a(new com.xunmeng.pinduoduo.chat.foundation.baseComponent.e(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.m

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11648a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
            public boolean handleEvent(Event event) {
                return this.f11648a.lambda$initChatView$2$MallChatInputPanelView(event);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11648a = this;
            }
        });
        if (!isPddOfficial()) {
            new cr(this.mProps, (ViewGroup) view.findViewById(R.id.pdd_res_0x7f0901cf)).a();
        }
        m.b.a(this.mProps.fragment).g(x.f11659a).g(ai.f11561a).g(at.f11571a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.be

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11583a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11583a.lambda$initChatView$5$MallChatInputPanelView((MutableLiveData) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11583a = this;
            }
        });
    }

    private void initListener() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5298).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072YR", "0");
        this.iMessagePush = new com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.a(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.bg
            private final MallChatInputPanelView b;

            @Override // com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.bean.a
            public void a(JsonObject jsonObject) {
                this.b.lambda$initListener$6$MallChatInputPanelView(jsonObject);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
        com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b().j(3, this.iMessagePush);
        this.imgPlusMore.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.bh

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11585a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f11585a.lambda$initListener$7$MallChatInputPanelView(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11585a = this;
            }
        });
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "MallChatInputPanelView#getLocation", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.bi

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11586a;

            @Override // java.lang.Runnable
            public void run() {
                this.f11586a.lambda$initListener$8$MallChatInputPanelView();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11586a = this;
            }
        }, 700L);
        this.imgGifIcon.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.c

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11603a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f11603a.lambda$initListener$9$MallChatInputPanelView(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11603a = this;
            }
        });
        this.etMsg.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.d

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11630a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f11630a.lambda$initListener$10$MallChatInputPanelView(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11630a = this;
            }
        });
        this.tvSendBtn.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.e

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11642a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f11642a.lambda$initListener$11$MallChatInputPanelView(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11642a = this;
            }
        });
        this.etMsg.addTextChangedListener(new AnonymousClass6());
        this.etMsg.addSizeChangedListener(new MonitorContextMenuEditText.b(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.f
            private final MallChatInputPanelView b;

            @Override // com.xunmeng.pinduoduo.chat.base.widget.MonitorContextMenuEditText.b
            public void a() {
                this.b.lambda$initListener$12$MallChatInputPanelView();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.mVoiceInputBtn.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.g

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11643a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f11643a.lambda$initListener$13$MallChatInputPanelView(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11643a = this;
            }
        });
    }

    private void inputText(String str, boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, efixTag, false, 5306).f1422a) {
            return;
        }
        inputText(z, false, str, z2);
        if (this.mProps.fragment.isAdded()) {
            showKeyboardOnEditText();
        }
    }

    private void inputText(final boolean z, final boolean z2, final String str, final boolean z3) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), str, new Byte(z3 ? (byte) 1 : (byte) 0)}, this, efixTag, false, 5307).f1422a) {
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "MallChatInputPanelView#inputText", new Runnable(this, str, z2, z3, z) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.l

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11647a;
            private final String b;
            private final boolean c;
            private final boolean d;
            private final boolean e;

            @Override // java.lang.Runnable
            public void run() {
                this.f11647a.lambda$inputText$17$MallChatInputPanelView(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11647a = this;
                this.b = str;
                this.c = z2;
                this.d = z3;
                this.e = z;
            }
        });
    }

    private void onClickCapture() {
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 5324).f1422a && this.mFragment.getActivity() != null) {
            String d = com.xunmeng.pinduoduo.chat.unifylayer.util.a.d(System.currentTimeMillis() + com.pushsdk.a.d, ChatStorageType.IMAGE);
            this.mTakePhotoFilePath = d;
            com.xunmeng.pinduoduo.chat.foundation.utils.d.g(this.mFragment, d);
        }
    }

    private void onClickComplaint() {
        String str;
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5323).f1422a) {
            return;
        }
        if (this.mIsReport) {
            ToastUtil.showCustomToast(ImString.get(R.string.complaint_msg_limit));
            return;
        }
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(this.mFragment).g(z.f11661a).g(aa.f11555a).g(ab.f11556a).c(false));
        Object[] objArr = new Object[2];
        objArr[0] = this.mMallId;
        if (g) {
            str = "1";
        } else {
            str = "0";
        }
        objArr[1] = str;
        String h = com.xunmeng.pinduoduo.aop_defensor.h.h("complaint_mall.html?mall_id=%s&show_express=%s", objArr);
        if (!StringUtil.isEmptyOrNull(this.mChatEntity.getCat_id_1())) {
            h = h + "&cat_id_1=" + this.mChatEntity.getCat_id_1();
        }
        RouterService.getInstance().go(getContext(), h, null);
    }

    private void onClickGallery() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5326).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.a.q.b(new q.a() { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.MallChatInputPanelView.9

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f11553a;

            @Override // com.xunmeng.pinduoduo.chat.chatBiz.a.q.a
            public void c() {
                if (com.android.efix.d.c(new Object[0], this, f11553a, false, 5378).f1422a) {
                    return;
                }
                NewEventTrackerUtils.with(MallChatInputPanelView.this.getContext()).pageElSn(276621).click().track();
                com.xunmeng.pinduoduo.chat.chatBiz.a.s.a(MallChatInputPanelView.this.mFragment, MallChatInputPanelView.this.mSelectPath, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.v.a(false, MallChatInputPanelView.this.mShowControlConfig, MallChatInputPanelView.this.isPddOfficial(), MallChatInputPanelView.this.getContext()) ? 3 : 0, com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_mall_video_limit_100M_5930", true));
            }

            @Override // com.xunmeng.pinduoduo.chat.chatBiz.a.q.a
            public void d() {
                if (!com.android.efix.d.c(new Object[0], this, f11553a, false, 5380).f1422a && MallChatInputPanelView.this.getContext() != null) {
                    new ab.a(MallChatInputPanelView.this.getContext()).h();
                }
            }
        }, j.a.f19061a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onClickImageAction */
    public void bridge$lambda$0$MallChatInputPanelView(ImageAction imageAction, int i) {
        int i2;
        if (com.android.efix.d.c(new Object[]{imageAction, new Integer(i)}, this, efixTag, false, 5322).f1422a) {
            return;
        }
        int type = imageAction.getType();
        if (type != 1) {
            if (type != 2) {
                if (type != 3) {
                    if (type != 4) {
                        if (type != 6) {
                            if (type != 13) {
                                if (type != 19) {
                                    if (type != 27) {
                                        if (type != 10) {
                                            if (type != 11) {
                                                if (type != 16) {
                                                    if (type == 17) {
                                                        EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(this.mFragment.getActivity());
                                                        if (this.mSupportMallVideoCall) {
                                                            i2 = 6180927;
                                                        } else {
                                                            i2 = 669335;
                                                        }
                                                        with.pageElSn(i2).click().track();
                                                        if (this.mSupportMallVideoCall) {
                                                            new com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.b.a().b(CallInfo.createCallTargetUser(this.mChatEntity.getMall_name(), this.mChatEntity.getMall_avatar(), this.mChatEntity.getMall_id()), this.mFragment);
                                                            return;
                                                        } else {
                                                            new com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.b.a().c(CallInfo.createCallTargetUser(this.mChatEntity.getMall_name(), this.mChatEntity.getMall_avatar(), this.mChatEntity.getMall_id()), this.mFragment.getActivity());
                                                            return;
                                                        }
                                                    }
                                                    return;
                                                } else if (com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.a.c() && com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.a.d()) {
                                                    ToastUtil.showCustomToast(ImString.getString((int) R.string.app_chat_voip_in_voice_hint));
                                                    return;
                                                } else {
                                                    new com.xunmeng.pinduoduo.chat.biz.a.a(com.xunmeng.pinduoduo.chat.unifylayer.util.a.c(ChatStorageType.IMAGE), com.xunmeng.pinduoduo.chat.unifylayer.util.a.c(ChatStorageType.VIDEO)).c(this.mFragment);
                                                    return;
                                                }
                                            }
                                            onClickSendFile();
                                            return;
                                        } else if (com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.v.a(true, this.mShowControlConfig, isPddOfficial(), getContext())) {
                                            onClickVideoRecord();
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                    this.mMallChatView.af(Event.obtain("inputpanel_grid_item_event", Integer.valueOf(imageAction.getType())));
                                    return;
                                }
                                com.xunmeng.pinduoduo.chat.biz.d.a aVar = this.locationPresenter;
                                if (aVar != null) {
                                    aVar.e(9979);
                                    return;
                                }
                                return;
                            } else if (isPddOfficial() && com.xunmeng.pinduoduo.chat.foundation.utils.z.f()) {
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("lego_template_name", "official-browse-goods-page");
                                    jSONObject.put("activity_style_", 0);
                                    new com.xunmeng.pinduoduo.api_router.interfaces.d(getContext(), "chat_lego_template.html").s(jSONObject).r();
                                    return;
                                } catch (Exception e) {
                                    PLog.e("MallChatInputPanelView", "mEntranceView.setOnClickListener click action error: ", e);
                                    return;
                                }
                            } else {
                                NewEventTrackerUtils.with(this.mFragment.getActivity()).pageElSn(2301098).append("mall_id", this.mMallId).click().track();
                                String e2 = com.xunmeng.pinduoduo.chat.api.foundation.f.e(this.mChatEntity);
                                try {
                                    Uri.Builder appendQueryParameter = new Uri.Builder().path("pdd_chat_combined_payment_v2.html").appendQueryParameter("params", com.xunmeng.pinduoduo.aop_defensor.i.b(e2, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(e2) - 1) + ",\"can_swipe_top_to_bottom\":true}");
                                    if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_jump_combine_pass_data_5830", true)) {
                                        appendQueryParameter.appendQueryParameter("page_sn", "72218").appendQueryParameter("scene_id", "chat_list").appendQueryParameter("trans_params", String.format("{\"mall_id\": %s}", this.mMallId));
                                    }
                                    RouterService.getInstance().go(this.mFragment.getActivity(), appendQueryParameter.build().toString(), null);
                                    return;
                                } catch (Exception e3) {
                                    PLog.logE("MallChatInputPanelView", Log.getStackTraceString(e3), "0");
                                    return;
                                }
                            }
                        }
                        com.xunmeng.pinduoduo.chat.chatBiz.a.c cVar = new com.xunmeng.pinduoduo.chat.chatBiz.a.c(this.mFragment);
                        cVar.c();
                        OrderStatusModel.getInstance().hasOrderInMall(com.pushsdk.a.d, this.mMallId, new AnonymousClass8(cVar));
                        return;
                    }
                    onClickComplaint();
                    com.xunmeng.pinduoduo.chat.api.a.d.b().g(getContext(), this.mMallId);
                    return;
                }
                onClickCapture();
                return;
            }
            onClickGallery();
            return;
        }
        NewEventTrackerUtils.with(getContext()).pageElSn(1181841).click().track();
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.c.e(this.mallClickActionContext);
    }

    private void onClickMore(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 5318).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Z8\u0005\u0007%b", "0", Boolean.valueOf(z));
        if (com.xunmeng.pinduoduo.util.aa.b(300L)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Zk", "0");
            return;
        }
        this.isNeedAnimateDownWhenHideKeyboard = true;
        if (this.mBottomContainer.i(this.mProps.fragment, z ? 1 : 2)) {
            if (!isPddOfficial() && !z) {
                com.xunmeng.pinduoduo.chat.biz.recentImgPop.b.b(this.mFragment, this.mBottomContainer);
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072ZD", "0");
            if (isShowKeyboard()) {
                hideSoftInput();
            }
            showSendBtnIfNeed();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072ZP", "0");
        showKeyboardOnEditText();
    }

    private void onClickSendFile() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5327).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_send_file_on_mobile_5980", false) && !DeviceUtil.isPddAppClone()) {
            com.xunmeng.pinduoduo.chat.chatBiz.a.c cVar = new com.xunmeng.pinduoduo.chat.chatBiz.a.c(this.mFragment);
            cVar.c();
            OrderStatusModel.getInstance().hasOrderInMall(com.pushsdk.a.d, this.mMallId, new AnonymousClass10(cVar));
            return;
        }
        NewEventTrackerUtils.with(getContext()).pageElSn(5577019).click().track();
        RouterService.getInstance().go(getContext(), com.xunmeng.pinduoduo.chat.foundation.utils.n.f(this.mMallId), null);
    }

    private void onClickVideoRecord() {
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 5325).f1422a && this.mFragment.getActivity() != null) {
            String d = com.xunmeng.pinduoduo.chat.unifylayer.util.a.d(System.currentTimeMillis() + ".mp4", ChatStorageType.VIDEO);
            this.mTakeVideoFilePath = d;
            com.xunmeng.pinduoduo.chat.foundation.utils.d.h(this.mFragment, d);
        }
    }

    private void onSendMessageClick() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5317).f1422a) {
            return;
        }
        String obj = this.etMsg.getText().toString();
        PLog.logI("MallChatInputPanelView", "onSendMessageClick message: " + com.xunmeng.pinduoduo.chat.mallsdk.d.a.a(obj), "0");
        if (TextUtils.isEmpty(obj)) {
            ToastUtil.showToast(this.mProps.fragment.getContext(), ImString.getString((int) R.string.chat_message_is_empty));
            return;
        }
        EventTrackSafetyUtils.with(this.mProps.fragment).pageElSn(66402).click().track();
        this.replyPresenter.a(Event.obtain("inputpanel_send_click_event", obj));
        this.etMsg.setText(com.pushsdk.a.d);
    }

    private void sendConversationBackToDraft() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5336).f1422a || this.mDraftSaved) {
            return;
        }
        this.mDraftSaved = true;
        MonitorContextMenuEditText monitorContextMenuEditText = this.etMsg;
        if (monitorContextMenuEditText != null && monitorContextMenuEditText.getText() != null) {
            saveDraft(this.etMsg.getText().toString());
        }
    }

    private void showSoftInputNew() {
        MonitorContextMenuEditText monitorContextMenuEditText;
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5304).f1422a || (monitorContextMenuEditText = this.etMsg) == null) {
            return;
        }
        monitorContextMenuEditText.postDelayed(new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.k

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11646a;

            @Override // java.lang.Runnable
            public void run() {
                this.f11646a.lambda$showSoftInputNew$16$MallChatInputPanelView();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11646a = this;
            }
        }, 50L);
    }

    private void switchIcon(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, efixTag, false, 5296).f1422a) {
            return;
        }
        if (i == 1) {
            this.imgGifIcon.setImageResource(R.drawable.pdd_res_0x7f07015e);
            this.imgGifIcon.setContentDescription("键盘");
        } else {
            this.imgGifIcon.setImageResource(R.drawable.pdd_res_0x7f070172);
            this.imgGifIcon.setContentDescription("表情");
        }
        if (i == 4) {
            this.mVoiceInputBtn.setImageResource(R.drawable.pdd_res_0x7f07015e);
        } else {
            this.mVoiceInputBtn.setImageResource(R.drawable.pdd_res_0x7f070181);
        }
    }

    private void toggleSoftInput(View view) {
        PDDFragment pDDFragment;
        if (!com.android.efix.d.c(new Object[]{view}, this, efixTag, false, 5360).f1422a && (pDDFragment = (PDDFragment) m.b.a(this.mProps).g(ar.f11569a).b()) != null) {
            pDDFragment.toggleSoftInput(view);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public void bottomAnimateDown() {
        ChatBottomContainer chatBottomContainer;
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 5333).f1422a && (chatBottomContainer = this.mBottomContainer) != null) {
            chatBottomContainer.l(this.mProps.fragment, true);
        }
    }

    public void checkExtraGray() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5364).f1422a || TextUtils.isEmpty(this.mProps.mallExtInfo.mallId)) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "filetransfer", this.mProps.mallExtInfo.mallId);
        new MallHttpCaller().checkExtraGray(com.pushsdk.a.d, hashMap, new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.MallChatInputPanelView.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f11548a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                JSONObject optJSONObject;
                if (!com.android.efix.d.c(new Object[]{new Integer(i), jSONObject}, this, f11548a, false, 5372).f1422a && jSONObject != null) {
                    ArrayList arrayList = new ArrayList();
                    if (!jSONObject.optBoolean("success") || (optJSONObject = jSONObject.optJSONObject("result")) == null) {
                        return;
                    }
                    if (optJSONObject.optBoolean("filetransfer")) {
                        arrayList.add(new ImageAction.Builder().logoRes("\ue863").logoResSize(25).name(ImString.get(R.string.app_chat_action_file)).type(11).build());
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072YP", "0");
                    MallChatInputPanelView.this.showExtraImageAction(arrayList);
                }
            }
        });
    }

    public ChatSuggestionView getChatSuggestionView() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 5355);
        if (c.f1422a) {
            return (ChatSuggestionView) c.b;
        }
        if (this.mChatSuggestionView == null) {
            this.mChatSuggestionView = new ChatSuggestionView(getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            this.mChatSuggestionView.setLayoutParams(layoutParams);
            ((ViewGroup) this.mRootView.findViewById(R.id.pdd_res_0x7f09073c)).addView(this.mChatSuggestionView);
            this.mChatSuggestionView.setScene(com.xunmeng.pinduoduo.deprecated.chat.a.a.a(this.mMallId));
            this.mChatSuggestionView.setListener(new h.a(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.ap
                private final MallChatInputPanelView b;

                @Override // com.xunmeng.pinduoduo.chat.foundation.widget.h.a
                public void a(String str, int i, ClickAction clickAction) {
                    this.b.lambda$getChatSuggestionView$35$MallChatInputPanelView(str, i, clickAction);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
        return this.mChatSuggestionView;
    }

    public Context getContext() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 5346);
        if (c.f1422a) {
            return (Context) c.b;
        }
        return this.mFragment.getContext();
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.u
    public int getCursorEndIndex() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 5316);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.etMsg.getSelectionEnd();
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.u
    public int getCursorStartIndex() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 5315);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.etMsg.getSelectionStart();
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public int getEtMsgLength() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 5345);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.etMsg.length();
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.u
    public String getInputText() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 5314);
        if (c.f1422a) {
            return (String) c.b;
        }
        return (String) m.b.a(this.etMsg).g(w.f11658a).g(y.f11660a).c(com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public void handleBroadcastEvent(Event event) {
        if (com.android.efix.d.c(new Object[]{event}, this, efixTag, false, 5303).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("change_multi_select_mode", event.name)) {
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) event.object)) {
                hidePanel();
                if (this.mShowKeyBoard) {
                    this.mShowKeyBoard = false;
                    hideSoftInput();
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.mRootView.findViewById(R.id.pdd_res_0x7f090eb5), 8);
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.mRootView.findViewById(R.id.pdd_res_0x7f090eb5), 0);
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_on_activity_result", event.name)) {
            onActivityResult(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(event.extInfo, "requestCode")), com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(event.extInfo, "resultCode")), (Intent) com.xunmeng.pinduoduo.aop_defensor.l.h(event.extInfo, "intent"));
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_onreceived_message", event.name)) {
            onReceive((Message0) event.object);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
    public boolean handleEvent(Event event) {
        Object obj;
        boolean z;
        boolean z2 = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{event}, this, efixTag, false, 5301);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (event == null) {
            return false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_card_revoke_click_reedit", event.name)) {
            editRevokeMsg(event.object);
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msg_flow_card_empty_area_click", event.name)) {
            hideSoftInputOrPanel();
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.mTopActionView, i.f11644a);
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("hide_keyboard_only_event", event.name)) {
            hideSoftInputOrPanel();
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("input_panel_input_text", event.name)) {
            Object obj2 = null;
            if (event.extInfo != null) {
                obj = com.xunmeng.pinduoduo.aop_defensor.l.h(event.extInfo, "clear");
            } else {
                obj = null;
            }
            if (event.extInfo != null) {
                obj2 = com.xunmeng.pinduoduo.aop_defensor.l.h(event.extInfo, "addBlank");
            }
            String str = (String) event.object;
            if (obj instanceof Boolean) {
                z = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) obj);
            } else {
                z = false;
            }
            if (obj2 instanceof Boolean) {
                z2 = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) obj2);
            }
            inputText(str, z, z2);
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("input_panel_set_input_text", event.name)) {
            if (this.etMsg != null) {
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) event.object;
                if (!TextUtils.equals(spannableStringBuilder.toString(), this.etMsg.getText())) {
                    this.etMsg.setText(spannableStringBuilder);
                    this.etMsg.setSelection(spannableStringBuilder.length());
                }
            }
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("input_panel_click_voice_to_word_panel_send", event.name)) {
            String obj3 = this.etMsg.getText().toString();
            if (TextUtils.isEmpty(obj3)) {
                ToastUtil.showToast(this.mProps.fragment.getContext(), ImString.getString((int) R.string.chat_message_is_empty));
                return true;
            }
            this.replyPresenter.a(Event.obtain("inputpanel_send_click_event", obj3));
            return true;
        } else if (!com.xunmeng.pinduoduo.aop_defensor.l.R("input_panel_set_cursor_index", event.name)) {
            return this.replyPresenter.a(event);
        } else {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) event.object);
            if (b >= 0) {
                this.etMsg.setSelection(b);
            }
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public boolean handleSingleEvent(final Event event) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{event}, this, efixTag, false, 5302);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("input_panel_set_hint_when_empty", event.name)) {
            ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "MallChatInputPanelView#updateHint", new Runnable(this, event) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.j

                /* renamed from: a  reason: collision with root package name */
                private final MallChatInputPanelView f11645a;
                private final Event b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11645a.lambda$handleSingleEvent$15$MallChatInputPanelView(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11645a = this;
                    this.b = event;
                }
            });
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("input_panel_adjust_max_height", event.name)) {
            onLiveEntrancePositionChanged(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) event.object));
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("input_panel_refresh_top_action_list", event.name)) {
            if (event.object instanceof List) {
                setTopClickAction((List) event.object);
            }
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("fragment_on_configuration_change", event.name)) {
            onConfigurationChanged((Configuration) event.object);
            return true;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("fragment_chat_info_update_config", event.name)) {
            showConfig((ChatInfo.FunctionControl) event.object);
            return true;
        } else {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("update_send_img_click_status", event.name)) {
                updateClickStatus(com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) event.object));
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("quit_page_inputPanel_showing", event.name)) {
                return preBack();
            } else {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("event_page_slide", event.name)) {
                    onInterceptSlide(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) event.object));
                    return true;
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("input_panel_bottom_animate_down", event.name)) {
                    bottomAnimateDown();
                    return true;
                }
            }
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public boolean hasDraft() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 5309);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !TextUtils.isEmpty((String) m.b.a(this.mProps).g(o.f11650a).g(p.f11651a).g(q.f11652a).g(r.f11653a).g(s.f11654a).g(t.f11655a).c(com.pushsdk.a.d));
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public void hidePanel() {
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 5319).f1422a && this.mBottomContainer.k(this.mProps.fragment)) {
            this.mBottomContainer.l(this.mProps.fragment, false);
            showSendBtnIfNeed();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public void hideReplyLayout() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5353).f1422a) {
            return;
        }
        this.mReplyView.b(this.mRootView);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public void initBottomContainer(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, efixTag, false, 5329).f1422a) {
            return;
        }
        ((EventCapturingLinearLayout) view.findViewById(R.id.pdd_res_0x7f090df8)).setEventProcessedListener(ac.b);
        this.mBottomContainer.setOnBottomAnimationUpListener(new ChatBottomContainer.a(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.ad
            private final MallChatInputPanelView b;

            @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ChatBottomContainer.a
            public void a() {
                this.b.lambda$initBottomContainer$26$MallChatInputPanelView();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        new com.xunmeng.pinduoduo.chat.biz.emotion.a().m(this.mMallId).p(new OnImageActionClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.ae

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11557a;

            @Override // com.xunmeng.pinduoduo.deprecated.commonChat.common.viewholder.OnImageActionClickListener
            public void onClick(ImageAction imageAction, int i) {
                this.f11557a.bridge$lambda$0$MallChatInputPanelView(imageAction, i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11557a = this;
            }
        }).y(Arrays.asList(1, 2)).r(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.af

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11558a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11558a.bridge$lambda$1$MallChatInputPanelView((GifMessage) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11558a = this;
            }
        }).q(new BottomBoardContainer.a() { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.MallChatInputPanelView.11

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f11546a;

            @Override // com.xunmeng.pinduoduo.rich.BottomBoardContainer.a
            public void F(String str) {
                if (!com.android.efix.d.c(new Object[]{str}, this, f11546a, false, 5387).f1422a && MallChatInputPanelView.this.etMsg != null) {
                    MallChatInputPanelView.this.etMsg.insertAtCursor(str);
                }
            }

            @Override // com.xunmeng.pinduoduo.rich.BottomBoardContainer.a
            public void G() {
                if (!com.android.efix.d.c(new Object[0], this, f11546a, false, 5388).f1422a && MallChatInputPanelView.this.etMsg != null) {
                    MallChatInputPanelView.this.etMsg.dispatchKeyEvent(new KeyEvent(0, 67));
                }
            }
        }).o(getBottomActions()).t(this).x(true).l(this.mBottomContainer);
        if (!this.mBottomContainer.e()) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.imgGifIcon, 8);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.imgGifIcon, 0);
        }
    }

    public boolean isActivityHasFocus() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 5297);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Context context = getContext();
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            return !activity.isFinishing() && activity.hasWindowFocus();
        }
        return false;
    }

    public boolean isPddOfficial() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 5343);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R(MConversation.getOfficialMallId(), this.mMallId);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initListener$13$MallChatInputPanelView(View view) {
        this.isNeedAnimateDownWhenHideKeyboard = true;
        if (this.mBottomContainer.i(this.mProps.fragment, 4)) {
            if (isShowKeyboard()) {
                hideSoftInput();
            }
            this.etMsg.requestFocus();
            this.etMsg.setCursorVisible(true);
            hideSendBtn();
            NewEventTrackerUtils.with(getContext()).pageElSn(3862331).append("type", 1).click().track();
            NewEventTrackerUtils.with(getContext()).pageElSn(6071241).append("type", 1).impr().track();
            NewEventTrackerUtils.with(getContext()).pageElSn(3862359).append("type", 1).impr().track();
            return;
        }
        showKeyboardOnEditText();
        NewEventTrackerUtils.with(getContext()).pageElSn(6071241).append("type", 1).click().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initListener$7$MallChatInputPanelView(View view) {
        onClickMore(false);
        NewEventTrackerUtils.with(this.mProps.fragment).pageElSn(1588135).append("mall_id", this.mMallId).click().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initListener$9$MallChatInputPanelView(View view) {
        onClickMore(true);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public void loadExtraBottomActions() {
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 5351).f1422a && !com.xunmeng.pinduoduo.deprecated.chat.a.a.e(this.mMallId)) {
            OrderStatusModel.getInstance().isReport(com.pushsdk.a.d, this.mMallId, new CMTCallback<MallChatOrderStatusResponse>() { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.MallChatInputPanelView.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f11547a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, MallChatOrderStatusResponse mallChatOrderStatusResponse) {
                    if (!com.android.efix.d.c(new Object[]{new Integer(i), mallChatOrderStatusResponse}, this, f11547a, false, 5370).f1422a && mallChatOrderStatusResponse != null && MallChatInputPanelView.this.mProps.fragment.isAdded()) {
                        MallChatInputPanelView.this.updateImageActionUi(4, mallChatOrderStatusResponse.isResult());
                    }
                }
            });
        }
    }

    public void loadExtraBottomActionsGray() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5363).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.deprecated.chat.a.a.e(this.mMallId)) {
            checkExtraGray();
        }
        loadExtraBottomActions();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, efixTag, false, 5349).f1422a) {
            return;
        }
        if (i == 9979) {
            com.xunmeng.pinduoduo.chat.biz.d.a aVar = this.locationPresenter;
            if (aVar != null) {
                aVar.f(intent);
            }
        } else if (this.mProps.fragment != null) {
            new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h(this.mProps).p(this.mProps.fragment.getContext(), i, i2, intent, this.mTakePhotoFilePath, this.mTakeVideoFilePath);
        }
        this.mTakePhotoFilePath = com.pushsdk.a.d;
        this.mTakeVideoFilePath = com.pushsdk.a.d;
    }

    public void onClickTopAction(ClickAction clickAction, int i) {
        if (com.android.efix.d.c(new Object[]{clickAction, new Integer(i)}, this, efixTag, false, 5342).f1422a) {
            return;
        }
        hideSoftInput();
        this.mallClickActionContext.c(clickAction);
    }

    public void onConfigurationChanged(Configuration configuration) {
        if (!com.android.efix.d.c(new Object[]{configuration}, this, efixTag, false, 5350).f1422a && this.mBottomContainer != null && com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_handle_config_change_5880", true)) {
            this.mBottomContainer.d();
        }
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onCreate(LifecycleOwner lifecycleOwner) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 5366).f1422a) {
            return;
        }
        android.arch.lifecycle.c.a(this, lifecycleOwner);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 5341).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.view.utils.c cVar = this.keyboardMonitorV2;
        if (cVar != null) {
            cVar.g();
        }
        com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b().k(3, this.iMessagePush);
    }

    public boolean onInterceptSlide(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, efixTag, false, 5348);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (i > 5) {
            if (this.mShowKeyBoard) {
                this.mShowKeyBoard = false;
                hideSoftInput();
            }
            sendConversationBackToDraft();
        }
        return false;
    }

    public void onLiveEntrancePositionChanged(int i) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, efixTag, false, 5347).f1422a && this.mBottomContainer != null && com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_flow_window_bottom_height_5930", true)) {
            this.mBottomContainer.setMaxHeight(ScreenUtil.getDisplayHeight(getContext()) - (i + ScreenUtil.dip2px(96.0f)));
        }
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onPause(LifecycleOwner lifecycleOwner) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 5368).f1422a) {
            return;
        }
        android.arch.lifecycle.c.d(this, lifecycleOwner);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r1, "hide_keyboard_and_panel_event") == false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(com.xunmeng.pinduoduo.basekit.message.Message0 r8) {
        /*
            r7 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r8
            com.android.efix.a r3 = com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.MallChatInputPanelView.efixTag
            r4 = 5362(0x14f2, float:7.514E-42)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r7, r3, r2, r4)
            boolean r1 = r1.f1422a
            if (r1 == 0) goto L13
            return
        L13:
            if (r8 != 0) goto L16
            return
        L16:
            java.lang.String r1 = r8.name
            r3 = -1
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.i(r1)
            r5 = -332997655(0xffffffffec26dbe9, float:-8.068807E26)
            r6 = 2
            if (r4 == r5) goto L41
            r5 = 924897802(0x3720d20a, float:9.585647E-6)
            if (r4 == r5) goto L37
            r5 = 1465776700(0x575dfa3c, float:2.44066818E14)
            if (r4 == r5) goto L2e
            goto L4b
        L2e:
            java.lang.String r4 = "hide_keyboard_and_panel_event"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r4)
            if (r1 == 0) goto L4b
            goto L4c
        L37:
            java.lang.String r2 = "lego_dialog_pull_up_keyboard"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r2)
            if (r1 == 0) goto L4b
            r2 = 2
            goto L4c
        L41:
            java.lang.String r2 = "COMPLAINT_STATUS_CHANGE"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r2)
            if (r1 == 0) goto L4b
            r2 = 1
            goto L4c
        L4b:
            r2 = -1
        L4c:
            if (r2 == 0) goto L6c
            if (r2 == r0) goto L57
            if (r2 == r6) goto L53
            goto L6f
        L53:
            r7.showKeyboardOnEditText()
            goto L6f
        L57:
            java.lang.String r1 = r7.mMallId
            org.json.JSONObject r8 = r8.payload
            java.lang.String r2 = "mall_id"
            java.lang.String r8 = r8.optString(r2)
            boolean r8 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r8)
            if (r8 == 0) goto L6f
            r8 = 4
            r7.updateImageActionUi(r8, r0)
            goto L6f
        L6c:
            r7.hideSoftInputOrPanel()
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.MallChatInputPanelView.onReceive(com.xunmeng.pinduoduo.basekit.message.Message0):void");
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 5367).f1422a) {
            return;
        }
        android.arch.lifecycle.c.c(this, lifecycleOwner);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public void onSingleTapUp(MotionEvent motionEvent) {
        if (com.android.efix.d.c(new Object[]{motionEvent}, this, efixTag, false, 5312).f1422a) {
            return;
        }
        hideSoftInputOrPanel();
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.mTopActionView, v.f11657a);
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 5340).f1422a) {
            return;
        }
        this.mBottomContainer.o();
        hideSoftInput();
        sendConversationBackToDraft();
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public void onViewHolderBlankSingleClick() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5344).f1422a) {
            return;
        }
        if (isShowKeyboard()) {
            hideSoftInput();
        } else if (this.mBottomContainer.k(this.mProps.fragment)) {
            hidePanel();
        }
    }

    public boolean preBack() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 5330);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        a.C0537a c0537a = this.gifBubbleBuilder;
        if (c0537a != null) {
            c0537a.e();
            this.gifBubbleBuilder = null;
        }
        ChatBottomContainer chatBottomContainer = this.mBottomContainer;
        if (chatBottomContainer == null || !chatBottomContainer.k(this.mProps.fragment)) {
            return false;
        }
        hidePanel();
        return true;
    }

    public void reportTyping(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, efixTag, false, 5299).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_report_typing_6100", true)) {
            this.reportTypingModel.a(str);
        } else if (TextUtils.equals(str, MConversation.getOfficialMallId())) {
            this.reportTypingModel.a(str);
        }
    }

    public void requestDeleteTopAction(int i, TopAction topAction) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), topAction}, this, efixTag, false, 5365).f1422a) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("mall_id", this.mMallId);
        jsonObject.addProperty("action_id", Integer.valueOf(i));
        jsonObject.addProperty("intention", (String) m.b.a(topAction).g(au.f11572a).g(av.f11573a).g(aw.f11574a).g(ax.f11575a).g(ay.f11576a).c(topAction.getText()));
        NetworkWrapV2.c("/api/azeroth/bubble/remove", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.f.a(), new AnonymousClass4(Boolean.class, i, topAction));
        com.xunmeng.pinduoduo.chat.base.c.s.a("MallChatInputPanelView", "url: /api/azeroth/bubble/remove params " + jsonObject.toString());
    }

    public void saveDraft(final String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, efixTag, false, 5337).f1422a) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MallChatInputPanelView#saveDraft", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.aj

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11562a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f11562a.lambda$saveDraft$29$MallChatInputPanelView(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11562a = this;
                this.b = str;
            }
        });
    }

    /* renamed from: sendGifMessage */
    public void bridge$lambda$1$MallChatInputPanelView(GifMessage gifMessage) {
        if (com.android.efix.d.c(new Object[]{gifMessage}, this, efixTag, false, 5328).f1422a) {
            return;
        }
        new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h(this.mProps).q(gifMessage);
    }

    public void setTopClickAction(List<TopAction> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, efixTag, false, 5334).f1422a || !this.mFragment.isAdded()) {
            return;
        }
        getTopActionView().b(list, true);
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            this.mMallChatView.af(Event.obtain("msg_flow_sroll_to_bottom", null));
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public void showConfig(ChatInfo.FunctionControl functionControl) {
        com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.b bVar;
        if (com.android.efix.d.c(new Object[]{functionControl}, this, efixTag, false, 5338).f1422a) {
            return;
        }
        this.mShowControlConfig = functionControl;
        if (functionControl == null) {
            return;
        }
        if (!functionControl.isActionBubbles() && (bVar = this.mTopActionView) != null) {
            bVar.c();
        }
        ChatBottomContainer chatBottomContainer = this.mBottomContainer;
        if (chatBottomContainer != null) {
            chatBottomContainer.f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.ak

                /* renamed from: a  reason: collision with root package name */
                private final MallChatInputPanelView f11563a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f11563a.lambda$showConfig$30$MallChatInputPanelView((com.xunmeng.pinduoduo.chat.biz.b.a.a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11563a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public void showDraft() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5310).f1422a) {
            return;
        }
        showDraftV2();
    }

    public void showDraftV2() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5311).f1422a) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "MallChatInputPanelView#showDraft", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.u

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11656a;

            @Override // java.lang.Runnable
            public void run() {
                this.f11656a.lambda$showDraftV2$23$MallChatInputPanelView();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11656a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public void showExtraImageAction(final List<ImageAction> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, efixTag, false, 5332).f1422a && this.mProps.fragment.isAdded()) {
            this.mBottomContainer.f(new com.xunmeng.pinduoduo.chat.api.foundation.c(list) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.ah

                /* renamed from: a  reason: collision with root package name */
                private final List f11560a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((com.xunmeng.pinduoduo.chat.biz.b.a.a) obj).d(this.f11560a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11560a = list;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public void showKeyboardOnEditText() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5305).f1422a) {
            return;
        }
        toggleSoftInput(this.etMsg);
        this.etMsg.requestFocus();
        this.etMsg.setCursorVisible(true);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public void showReplyLayout(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, efixTag, false, 5352).f1422a) {
            return;
        }
        showKeyboardOnEditText();
        this.mMallChatView.af(Event.obtain("msg_flow_sroll_to_bottom", null));
        this.mReplyView.a(this.mRootView, str, str2);
    }

    public void showSendBtnIfNeed() {
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 5320).f1422a && !TextUtils.isEmpty(this.etMsg.getText()) && this.tvSendBtn.getVisibility() != 0) {
            com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.b.a.a(com.pushsdk.a.d, 200L, this.imgPlusMore, this.tvSendBtn, this.etMsg, null);
        }
    }

    public void suggestion(CharSequence charSequence) {
        if (com.android.efix.d.c(new Object[]{charSequence}, this, efixTag, false, 5300).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.deprecated.chat.a.a.b(charSequence)) {
            if (com.xunmeng.pinduoduo.deprecated.chat.a.a.a(this.mMallId)) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("mall_id", this.mMallId);
                jsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, charSequence.toString());
                com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.a.a("get_predictive_list", jsonObject, ChatSuggestionResponse.class, new a.InterfaceC0543a(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.h
                    private final MallChatInputPanelView b;

                    @Override // com.xunmeng.pinduoduo.chat.mallsdk.httpCall.a.a.InterfaceC0543a
                    public void a(NetworkWrap.b bVar, Object obj) {
                        this.b.lambda$suggestion$14$MallChatInputPanelView(bVar, (ChatSuggestionResponse) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
                return;
            } else if (com.xunmeng.pinduoduo.deprecated.chat.a.a.c()) {
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("mall_id", this.mMallId);
                jsonObject2.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, charSequence.toString());
                MallSessionModel.getInstance().doMallPredictiveRequest(jsonObject2.toString(), new AnonymousClass7());
                return;
            } else {
                return;
            }
        }
        getChatSuggestionView().b(null);
    }

    public void toggleSendAndPlusView() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 5308).f1422a) {
            return;
        }
        Runnable runnable = null;
        if (this.fixInputTextHeight && TextUtils.isEmpty(this.editStrBeforeInput)) {
            this.etMsg.setHint((CharSequence) null);
        }
        String str = this.editStrBeforeInput;
        ImageView imageView = this.imgPlusMore;
        TextView textView = this.tvSendBtn;
        MonitorContextMenuEditText monitorContextMenuEditText = this.etMsg;
        if (this.fixInputTextHeight) {
            runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.n

                /* renamed from: a  reason: collision with root package name */
                private final MallChatInputPanelView f11649a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11649a.lambda$toggleSendAndPlusView$18$MallChatInputPanelView();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11649a = this;
                }
            };
        }
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.b.a.a(str, 200L, imageView, textView, monitorContextMenuEditText, runnable);
    }

    public void updateClickStatus(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 5339).f1422a) {
            return;
        }
        this.etMsg.setEnabled(z);
        this.tvSendBtn.setEnabled(z);
        this.imgPlusMore.setEnabled(z);
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007306\u0005\u0007%b", "0", Boolean.valueOf(z));
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public void updateImageActionUi(final int i, final boolean z) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 5331).f1422a) {
            return;
        }
        this.mIsReport = z;
        this.mBottomContainer.f(new com.xunmeng.pinduoduo.chat.api.foundation.c(i, z) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.ag

            /* renamed from: a  reason: collision with root package name */
            private final int f11559a;
            private final boolean b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((com.xunmeng.pinduoduo.chat.biz.b.a.a) obj).h(this.f11559a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11559a = i;
                this.b = z;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$editRevokeMsg$31$MallChatInputPanelView() {
        if (this.mProps.fragment.isAdded()) {
            showKeyboardOnEditText();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$editRevokeMsg$33$MallChatInputPanelView(JsonObject jsonObject) {
        this.replyPresenter.a(Event.obtain("inputpanel_reply_layout_show_edit_revoke_msg_event", jsonObject));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$handleSingleEvent$15$MallChatInputPanelView(Event event) {
        MonitorContextMenuEditText monitorContextMenuEditText = this.etMsg;
        if (monitorContextMenuEditText != null) {
            if ((monitorContextMenuEditText.getText() == null || TextUtils.isEmpty(com.xunmeng.pinduoduo.aop_defensor.l.l(this.etMsg.getText().toString()))) && (event.object instanceof String)) {
                this.etMsg.setHint((String) event.object);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initBottomContainer$26$MallChatInputPanelView() {
        this.mMallChatView.af(Event.obtain("msg_flow_sroll_to_bottom", null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean lambda$initChatView$1$MallChatInputPanelView(View view, MotionEvent motionEvent) {
        this.etMsg.setCursorVisible(true);
        if (motionEvent.getAction() == 0 && this.mBottomContainer.m(this.mProps.fragment) == 4) {
            NewEventTrackerUtils.with(getContext()).pageElSn(3862363).append("type", 1).append("status", !TextUtils.isEmpty(this.etMsg.getText()) ? 1 : 0).click().track();
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean lambda$initChatView$2$MallChatInputPanelView(Event event) {
        return this.replyPresenter.a(event);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initChatView$4$MallChatInputPanelView(Integer num) {
        if (num != null) {
            switchIcon(com.xunmeng.pinduoduo.aop_defensor.p.b(num));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initChatView$5$MallChatInputPanelView(MutableLiveData mutableLiveData) {
        mutableLiveData.observe(this.mProps.fragment.getViewLifecycleOwner(), new Observer(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.bf

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11584a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f11584a.lambda$initChatView$4$MallChatInputPanelView((Integer) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11584a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initListener$10$MallChatInputPanelView(View view) {
        this.etMsg.setCursorVisible(true);
        this.etMsg.setFocusableInTouchMode(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initListener$12$MallChatInputPanelView() {
        this.mMallChatView.af(Event.obtain("msg_flow_sroll_to_bottom", null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initListener$8$MallChatInputPanelView() {
        if (!this.mFragment.isAdded()) {
            return;
        }
        int[] iArr = new int[2];
        this.imgPlusMore.getLocationInWindow(iArr);
        PLog.logI("MallChatInputPanelView", "left: %d, top: %d, right: %d, bottom: %d", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0)), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1)), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) + this.imgPlusMore.getWidth()), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) + this.imgPlusMore.getHeight()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$new$0$MallChatInputPanelView(MsgPageProps msgPageProps) {
        if (msgPageProps.fragment.isAdded()) {
            initBottomContainer(this.mRootView);
            loadExtraBottomActionsGray();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showDraftV2$21$MallChatInputPanelView() {
        if (this.mProps.fragment.isAdded() && this.isLifecycleFirstCreate) {
            showKeyboardOnEditText();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showSoftInputNew$16$MallChatInputPanelView() {
        MonitorContextMenuEditText monitorContextMenuEditText = this.etMsg;
        if (monitorContextMenuEditText != null && monitorContextMenuEditText.getContext() != null) {
            this.etMsg.requestFocus();
            this.etMsg.setCursorVisible(true);
            com.xunmeng.pinduoduo.basekit.util.v.b(this.etMsg.getContext(), this.etMsg);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$toggleSendAndPlusView$18$MallChatInputPanelView() {
        if (!TextUtils.isEmpty(this.editStrBeforeInput) && isPddOfficial()) {
            this.mMallChatView.af(Event.obtain("msg_official_update_inputpanel_hint", null));
        }
    }

    @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        this.isLifecycleFirstCreate = this.createdFlag;
        this.createdFlag = false;
    }

    public MallChatInputPanelView(View view, com.xunmeng.pinduoduo.deprecated.chat.b bVar, final MsgPageProps msgPageProps) {
        this.createdFlag = false;
        this.mRootView = view;
        this.mMallId = msgPageProps.mallExtInfo.mallId;
        this.mReferPage = msgPageProps.mallExtInfo.referPage;
        this.mFragment = msgPageProps.fragment;
        this.mChatEntity = msgPageProps.mallExtInfo.chatEntity;
        this.mProps = msgPageProps;
        this.mMallChatView = bVar;
        this.mallClickActionContext = (com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b) msgPageProps.getClickActionContext();
        initChatView(view);
        initListener();
        com.xunmeng.pinduoduo.chat.biz.d.a.c();
        this.locationPresenter = new com.xunmeng.pinduoduo.chat.biz.d.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2), this.mMallId, this.mFragment);
        this.createdFlag = true;
        this.reportTypingModel = new com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.model.h();
        this.replyPresenter = new cf(this, msgPageProps);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("AbsMallChatFragment#initBottomContainer", new Runnable(this, msgPageProps) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.a

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11554a;
            private final MsgPageProps b;

            @Override // java.lang.Runnable
            public void run() {
                this.f11554a.lambda$new$0$MallChatInputPanelView(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11554a = this;
                this.b = msgPageProps;
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MallChatViewModel lambda$hasDraft$20$MallChatInputPanelView(FragmentActivity fragmentActivity) {
        return (MallChatViewModel) ViewModelProviders.of(fragmentActivity).get(MallChatViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ChatViewModel lambda$initChatView$3$MallChatInputPanelView(FragmentActivity fragmentActivity) {
        return (ChatViewModel) ViewModelProviders.of(fragmentActivity).get(ChatViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MallChatViewModel lambda$onClickComplaint$24$MallChatInputPanelView(FragmentActivity fragmentActivity) {
        return (MallChatViewModel) ViewModelProviders.of(fragmentActivity).get(MallChatViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject lambda$requestDeleteTopAction$40$MallChatInputPanelView(com.google.gson.g gVar) {
        if (gVar.f() > 0) {
            return gVar.g(0).getAsJsonObject();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$editRevokeMsg$34$MallChatInputPanelView(String str, final JsonObject jsonObject) {
        if (com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(this.mChatEntity.getIdentifier()).m(str, com.pushsdk.a.d) != null) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "MallChatInputPanelView#editRevokeMsg", new Runnable(this, jsonObject) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.az

                /* renamed from: a  reason: collision with root package name */
                private final MallChatInputPanelView f11577a;
                private final JsonObject b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11577a.lambda$editRevokeMsg$33$MallChatInputPanelView(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11577a = this;
                    this.b = jsonObject;
                }
            }, 300L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$getChatSuggestionView$35$MallChatInputPanelView(String str, int i, ClickAction clickAction) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_enable_suggest_click_action_5840", true) && clickAction != null) {
            this.mallClickActionContext.c(clickAction);
        } else if (!TextUtils.isEmpty(str)) {
            new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.a.h(this.mProps).d(str);
            this.etMsg.setText(com.pushsdk.a.d);
            if (isPddOfficial()) {
                NewEventTrackerUtils.with(getContext()).pageElSn(97764).append("page_sn", "10041").click().track();
            } else {
                NewEventTrackerUtils.with(getContext()).pageElSn(3393121).append(LiveChatRichSpan.CONTENT_TYPE_CONTENT, str).append("mall_id", this.mMallId).click().track();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initListener$11$MallChatInputPanelView(View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a()) {
            onSendMessageClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$inputText$17$MallChatInputPanelView(String str, boolean z, boolean z2, boolean z3) {
        String str2;
        String str3;
        String str4;
        boolean isEmpty = TextUtils.isEmpty(str);
        String str5 = com.pushsdk.a.d;
        if (!isEmpty && !TextUtils.isEmpty(com.xunmeng.pinduoduo.aop_defensor.l.l(str))) {
            String l = com.xunmeng.pinduoduo.aop_defensor.l.l(str);
            StringBuilder sb = new StringBuilder();
            if (z) {
                sb.append("@");
            }
            sb.append(l);
            if (z2) {
                sb.append(" ");
            }
            str2 = sb.toString();
        } else {
            str2 = com.pushsdk.a.d;
        }
        int i = 0;
        if (!z3) {
            int selectionStart = this.etMsg.getSelectionStart();
            if (selectionStart > 0) {
                str4 = com.xunmeng.pinduoduo.aop_defensor.i.b(this.etMsg.getText().toString(), 0, selectionStart);
            } else {
                str4 = com.pushsdk.a.d;
            }
            if (!TextUtils.isEmpty(this.etMsg.getText().toString())) {
                str5 = com.xunmeng.pinduoduo.aop_defensor.i.a(this.etMsg.getText().toString(), selectionStart);
            }
            String str6 = str5;
            str5 = str4;
            i = selectionStart;
            str3 = str6;
        } else {
            str3 = com.pushsdk.a.d;
        }
        MonitorContextMenuEditText monitorContextMenuEditText = this.etMsg;
        monitorContextMenuEditText.setText(str5 + str2 + str3);
        this.etMsg.setSelection(i + com.xunmeng.pinduoduo.aop_defensor.l.m(str2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$saveDraft$29$MallChatInputPanelView(String str) {
        String str2;
        String str3 = (String) m.b.a(str).g(ba.f11579a).c(com.pushsdk.a.d);
        if (this.mChatEntity.getIdentifier() != null) {
            str2 = this.mChatEntity.getIdentifier();
        } else {
            str2 = com.pushsdk.a.d;
        }
        Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(str2).l(this.mProps.uid);
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(str3, (String) m.b.a(l).g(bb.f11580a).c(com.pushsdk.a.d)) && l != null) {
            l.setDraft(str3);
            if (!TextUtils.isEmpty(str3)) {
                l.setUpdateTime(TimeStamp.getRealLocalTimeV2() / 1000);
            }
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(str2).s(l);
        }
        this.replyPresenter.a(Event.obtain("fragment_back_pressed_save_draft_v2", null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showConfig$30$MallChatInputPanelView(com.xunmeng.pinduoduo.chat.biz.b.a.a aVar) {
        aVar.f(getBottomActions());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showDraftV2$22$MallChatInputPanelView(String str) {
        if (TextUtils.isEmpty(str)) {
            this.etMsg.setText(com.pushsdk.a.d);
        } else if (!TextUtils.isEmpty(str)) {
            this.etMsg.setText(str);
            MonitorContextMenuEditText monitorContextMenuEditText = this.etMsg;
            monitorContextMenuEditText.setSelection(monitorContextMenuEditText.getText().length());
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("MallChatInputPanelView#showDraft3", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.bd

                /* renamed from: a  reason: collision with root package name */
                private final MallChatInputPanelView f11582a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11582a.lambda$showDraftV2$21$MallChatInputPanelView();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11582a = this;
                }
            }, 400L);
        } else {
            this.etMsg.setText(com.pushsdk.a.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$showDraftV2$23$MallChatInputPanelView() {
        Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.mProps.identifier).l(this.mProps.uid);
        if (l == null) {
            return;
        }
        final String draft = l.getDraft();
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "MallChatInputPanelView#showDraft2", new Runnable(this, draft) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel.bc

            /* renamed from: a  reason: collision with root package name */
            private final MallChatInputPanelView f11581a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f11581a.lambda$showDraftV2$22$MallChatInputPanelView(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11581a = this;
                this.b = draft;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$suggestion$14$MallChatInputPanelView(NetworkWrap.b bVar, ChatSuggestionResponse chatSuggestionResponse) {
        getChatSuggestionView().b(chatSuggestionResponse);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.IMallChatInputPanelView
    public boolean isShowKeyboard() {
        return this.mShowKeyBoard;
    }
}
