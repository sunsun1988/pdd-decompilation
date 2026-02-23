package com.xunmeng.pinduoduo.chat.biz.recentImgPop;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.media.ThumbnailUtils;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.a.q;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ChatBottomContainer;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashSet;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f9685a;
    private static final HashSet<String> h = new HashSet<>();
    private static a i;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a implements Runnable {
        private Bitmap b;
        private Fragment c;
        private PopupWindow d;

        public void a() {
            this.b = null;
            this.c = null;
            this.d = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmap = this.b;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.b.recycle();
            }
            Fragment fragment = this.c;
            if (fragment != null && fragment.isAdded()) {
                m.a(this.d, h.f9691a);
            }
            PopupWindow popupWindow = this.d;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.d.dismiss();
            }
        }

        public a(Bitmap bitmap, Fragment fragment, PopupWindow popupWindow) {
            this.b = bitmap;
            this.c = fragment;
            this.d = popupWindow;
        }
    }

    public static void b(final Fragment fragment, final ChatBottomContainer chatBottomContainer) {
        if (com.android.efix.d.c(new Object[]{fragment, chatBottomContainer}, null, f9685a, true, 4994).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_recent_img_show_pop_switch_521", true)) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00072Sq", "0");
        } else if (chatBottomContainer != null && fragment != null) {
            if (!q.a()) {
                PLog.logW(com.pushsdk.a.d, "\u0005\u00072SJ", "0");
            } else {
                ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "PDD.RecentImgShowHelper#showBubbleView", new Runnable(fragment, chatBottomContainer) { // from class: com.xunmeng.pinduoduo.chat.biz.recentImgPop.c

                    /* renamed from: a  reason: collision with root package name */
                    private final Fragment f9686a;
                    private final ChatBottomContainer b;

                    @Override // java.lang.Runnable
                    public void run() {
                        b.f(this.f9686a, this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9686a = fragment;
                        this.b = chatBottomContainer;
                    }
                });
            }
        } else {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00072Sr", "0");
        }
    }

    private static boolean j(RecentImageBean recentImageBean) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{recentImageBean}, null, f9685a, true, 4995);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (recentImageBean == null) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00072SK", "0");
            return false;
        }
        PLog.logI("PDD.RecentImgShowHelper", recentImageBean.toString(), "0");
        long currentTimeMillis = System.currentTimeMillis() - TimeStamp.getMills(recentImageBean.mTime);
        if (0 <= currentTimeMillis && currentTimeMillis <= 60000) {
            HashSet<String> hashSet = h;
            if (hashSet.contains(recentImageBean.imgUrl)) {
                PLog.logI("PDD.RecentImgShowHelper", "ids" + hashSet.toString(), "0");
                return false;
            }
            return true;
        }
        PLog.logW("PDD.RecentImgShowHelper", "time is not isValid " + System.currentTimeMillis() + "," + TimeStamp.getMills(recentImageBean.mTime), "0");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k(final Fragment fragment, final ChatBottomContainer chatBottomContainer, final RecentImageBean recentImageBean, Bitmap bitmap) {
        int i2 = 0;
        if (!com.android.efix.d.c(new Object[]{fragment, chatBottomContainer, recentImageBean, bitmap}, null, f9685a, true, 4996).f1422a && fragment != null && fragment.isAdded()) {
            final PopupWindow popupWindow = new PopupWindow();
            com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
            popupWindow.setOutsideTouchable(true);
            popupWindow.setFocusable(true);
            View N = l.N(fragment.getContext(), R.layout.pdd_res_0x7f0c014c, null);
            if (N == null) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00072SY", "0");
                return;
            }
            ((ImageView) N.findViewById(R.id.pdd_res_0x7f090034)).setImageBitmap(bitmap);
            popupWindow.setWidth(-2);
            popupWindow.setHeight(-2);
            popupWindow.setContentView(N);
            ThreadPool.getInstance().newMainHandler(ThreadBiz.Chat).postDelayed("PDD.RecentImgShowHelper#showview", new Runnable(fragment, chatBottomContainer, recentImageBean, popupWindow) { // from class: com.xunmeng.pinduoduo.chat.biz.recentImgPop.d

                /* renamed from: a  reason: collision with root package name */
                private final Fragment f9687a;
                private final ChatBottomContainer b;
                private final RecentImageBean c;
                private final PopupWindow d;

                @Override // java.lang.Runnable
                public void run() {
                    b.e(this.f9687a, this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9687a = fragment;
                    this.b = chatBottomContainer;
                    this.c = recentImageBean;
                    this.d = popupWindow;
                }
            }, (chatBottomContainer.m(fragment) != 2 || chatBottomContainer.c) ? 350 : 350);
            N.setOnClickListener(new View.OnClickListener(recentImageBean, fragment, popupWindow) { // from class: com.xunmeng.pinduoduo.chat.biz.recentImgPop.e

                /* renamed from: a  reason: collision with root package name */
                private final RecentImageBean f9688a;
                private final Fragment b;
                private final PopupWindow c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    b.d(this.f9688a, this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9688a = recentImageBean;
                    this.b = fragment;
                    this.c = popupWindow;
                }
            });
            popupWindow.setOnDismissListener(f.f9689a);
            i = new a(bitmap, fragment, popupWindow);
            ThreadPool.getInstance().newMainHandler(ThreadBiz.Chat).postDelayed("PDD.RecentImgShowHelper#showhideRunnable", i, 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Th", "0");
        a aVar = i;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(RecentImageBean recentImageBean, Fragment fragment, PopupWindow popupWindow, View view) {
        Bundle bundle = new Bundle();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(recentImageBean.imgUrl);
        bundle.putStringArrayList("select_result", arrayList);
        bundle.putString("photo_edit_page_param", "{\"source\":\"app_chat\", \"hide_single\":true, \"finish_text\":\"完成\", \"use_doodle\":true}");
        bundle.putString("photo_single_preview", " {\"show_checkbox\" : false, \"show_preview_list\" :  false}");
        bundle.putBoolean("isInSelected", true);
        bundle.putInt("mDesireImageCount", 1);
        bundle.putBoolean("isShowRaw", true);
        bundle.putInt("PHOTO_SELECT_POSITION", 0);
        Router.build("pdd_media_preview").with(bundle).requestCode(1001).go(fragment);
        popupWindow.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(Fragment fragment, ChatBottomContainer chatBottomContainer, RecentImageBean recentImageBean, PopupWindow popupWindow) {
        int screenHeight;
        if (!fragment.isAdded()) {
            return;
        }
        int[] iArr = new int[2];
        chatBottomContainer.getLocationOnScreen(iArr);
        if (Build.VERSION.SDK_INT >= 17) {
            screenHeight = ScreenUtil.getFullScreenHeight(fragment.getActivity());
        } else {
            screenHeight = (int) ScreenUtil.getScreenHeight();
        }
        int b = (screenHeight - l.b(iArr, 1)) + ScreenUtil.dip2px(50.0f);
        if (chatBottomContainer.m(fragment) == 2 && !chatBottomContainer.c) {
            h.add(recentImageBean.imgUrl);
            if (fragment.isAdded()) {
                popupWindow.showAtLocation(chatBottomContainer, 85, ScreenUtil.dip2px(13.0f), b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(final Fragment fragment, final ChatBottomContainer chatBottomContainer) {
        Bitmap extractThumbnail;
        final RecentImageBean a2 = com.xunmeng.pinduoduo.chat.biz.recentImgPop.a.a(fragment.getContext());
        if (a2 == null) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00072Tq", "0");
        } else if (!j(a2)) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00072TJ", "0");
        } else {
            final Bitmap bitmap = null;
            try {
                if (a2.isGlidePath && a2.object != null) {
                    extractThumbnail = ThumbnailUtils.extractThumbnail(a2.object.o(null), ScreenUtil.dip2px(60.0f), ScreenUtil.dip2px(60.0f));
                } else {
                    extractThumbnail = ThumbnailUtils.extractThumbnail(BitmapFactory.decodeFile(a2.imgUrl), ScreenUtil.dip2px(60.0f), ScreenUtil.dip2px(60.0f));
                }
                bitmap = extractThumbnail;
            } catch (OutOfMemoryError unused) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072TW", "0");
            }
            if (bitmap != null) {
                ThreadPool.getInstance().newMainHandler(ThreadBiz.Chat).post("PDD.RecentImgShowHelper#showBubbleViewshow", new Runnable(fragment, chatBottomContainer, a2, bitmap) { // from class: com.xunmeng.pinduoduo.chat.biz.recentImgPop.g

                    /* renamed from: a  reason: collision with root package name */
                    private final Fragment f9690a;
                    private final ChatBottomContainer b;
                    private final RecentImageBean c;
                    private final Bitmap d;

                    @Override // java.lang.Runnable
                    public void run() {
                        b.k(this.f9690a, this.b, this.c, this.d);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9690a = fragment;
                        this.b = chatBottomContainer;
                        this.c = a2;
                        this.d = bitmap;
                    }
                });
            }
        }
    }
}
