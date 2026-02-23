package com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.a.q;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.InputPanelComponent;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image.ImageMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.video.VideoMessage;
import com.xunmeng.pinduoduo.chat.unifylayer.util.ChatStorageType;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.permission.scene_manager.j;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    public MsgPageProps f12204a;
    private InputPanelComponent f;
    private String g;
    private String h;
    public ArrayList<String> b = new ArrayList<>();
    private Handler i = ThreadPool.getInstance().getMainHandler2(ThreadBiz.Chat);

    private void k(String str, boolean z) {
        ImageMessage.sendImageMessage(str, z, this.f12204a.identifier, this.f12204a.selfUserId, this.f12204a.uid);
    }

    private void l() {
        if (this.f.getActivity() != null) {
            this.g = com.xunmeng.pinduoduo.chat.unifylayer.util.a.d(System.currentTimeMillis() + com.pushsdk.a.d, ChatStorageType.IMAGE);
            com.xunmeng.pinduoduo.chat.foundation.utils.d.g(this.f12204a.fragment, this.g);
        }
        r(this.f12204a.fragment.getContext(), 2010694);
    }

    private void m() {
        com.xunmeng.pinduoduo.chat.chatBiz.a.q.b(new q.a() { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel.a.p.1
            @Override // com.xunmeng.pinduoduo.chat.chatBiz.a.q.a
            public void c() {
                PDDFragment pDDFragment = p.this.f12204a.fragment;
                ArrayList<String> arrayList = p.this.b;
                int i = 0;
                if (p.this.e() && com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.v.a(false, null, false, p.this.f12204a.fragment.getContext())) {
                    i = 3;
                }
                com.xunmeng.pinduoduo.chat.chatBiz.a.s.a(pDDFragment, arrayList, i, true);
            }

            @Override // com.xunmeng.pinduoduo.chat.chatBiz.a.q.a
            public void d() {
            }
        }, j.a.c);
        r(this.f12204a.fragment.getContext(), 2010693);
    }

    private void n() {
        if (this.f12204a.fragment.getActivity() != null) {
            this.h = com.xunmeng.pinduoduo.chat.unifylayer.util.a.d(System.currentTimeMillis() + ".mp4", ChatStorageType.VIDEO);
            com.xunmeng.pinduoduo.chat.foundation.utils.d.h(this.f12204a.fragment, this.h);
        }
    }

    private void o(String str) {
        VideoMessage.sendVideoMessage(str, this.f12204a.identifier, this.f12204a.selfUserId, this.f12204a.uid);
    }

    public void c(int i, int i2, Intent intent) {
        String str;
        boolean z;
        boolean z2;
        String str2 = com.pushsdk.a.d;
        int i3 = 0;
        if (i != 102) {
            if (i != 103) {
                if (i != 1001) {
                    if (i == 3001 && i2 == -1) {
                        if (intent != null) {
                            str2 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "save_path");
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = this.h;
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            o(str2);
                        }
                    }
                } else if (i2 == -1) {
                    ArrayList<String> k = com.xunmeng.pinduoduo.aop_defensor.j.k(intent, "select_result");
                    boolean a2 = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "raw", false);
                    if (k != null && com.xunmeng.pinduoduo.aop_defensor.l.u(k) > 0) {
                        if (com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(k).o(q.f12206a).k()) > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(k).o(r.f12207a).k()) < com.xunmeng.pinduoduo.aop_defensor.l.u(k)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2 && z) {
                            i3 = 2;
                        } else if (!z) {
                            i3 = 1;
                        }
                        NewEventTrackerUtils.with(this.f12204a.fragment).pageElSn(276624).append("type", i3).click().track();
                        j(k, a2);
                    }
                }
            } else if (i2 == -1 && intent != null) {
                String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "save_path");
                int b = com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "take_media_type", 0);
                if (!TextUtils.isEmpty(f)) {
                    if (1 == b) {
                        p(f);
                    } else {
                        q(f);
                    }
                }
            }
        } else if (i2 == -1) {
            if (intent != null) {
                str = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "save_path");
            } else {
                str = com.pushsdk.a.d;
            }
            if (TextUtils.isEmpty(str)) {
                str = this.g;
            }
            if (!TextUtils.isEmpty(str)) {
                k(str, false);
            }
            this.g = com.pushsdk.a.d;
        }
    }

    public boolean e() {
        List list = (List) m.b.a(this.f12204a).g(s.f12208a).g(t.f12209a).g(u.f12210a).b();
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                if (((ImageAction) V.next()).getType() == 10) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public p(InputPanelComponent inputPanelComponent, MsgPageProps msgPageProps) {
        this.f12204a = msgPageProps;
        this.f = inputPanelComponent;
    }

    private void j(List<String> list, boolean z) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (com.xunmeng.pinduoduo.util.al.e(str)) {
                o(str);
            } else {
                k(str, z);
            }
        }
    }

    private void p(String str) {
        if (!TextUtils.isEmpty(str)) {
            NewEventTrackerUtils.with(this.f12204a.fragment.getContext()).pageElSn(276623).click().track();
            o(str);
        }
    }

    private void q(String str) {
        if (!TextUtils.isEmpty(str)) {
            k(str, false);
        }
    }

    private void r(Context context, int i) {
        NewEventTrackerUtils.with(context).pageElSn(i).click().track();
    }

    public void d(ImageAction imageAction, int i) {
        int type = imageAction.getType();
        if (type != 2) {
            if (type != 3) {
                if (type != 10) {
                    if (type != 16) {
                        if (type != 18) {
                            if (type != 20) {
                                this.f.dispatchSingleEvent(Event.obtain("inputpanel_grid_item_event", Integer.valueOf(imageAction.getType())));
                                return;
                            } else {
                                this.f.dispatchSingleEvent(Event.obtain("inputpanel_toggle_voice_record", true));
                                return;
                            }
                        }
                        EventTrackSafetyUtils.with(this.f.getContext()).pageElSn(3030155).click().track();
                        this.f.dispatchSingleEvent(Event.obtain("inputpanel_grid_item_event", Integer.valueOf(imageAction.getType())));
                        return;
                    }
                    new com.xunmeng.pinduoduo.chat.biz.a.a(com.xunmeng.pinduoduo.chat.unifylayer.util.a.c(ChatStorageType.IMAGE), com.xunmeng.pinduoduo.chat.unifylayer.util.a.c(ChatStorageType.VIDEO)).c(this.f12204a.fragment);
                    return;
                } else if (com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.v.a(true, null, false, this.f.getActivity())) {
                    n();
                    return;
                } else {
                    return;
                }
            }
            l();
            return;
        }
        m();
    }
}
