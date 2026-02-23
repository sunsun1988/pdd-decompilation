package com.xunmeng.pinduoduo.friend.adapter;

import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class l extends BaseLoadingListAdapter {

    /* renamed from: a  reason: collision with root package name */
    protected String f15360a;
    protected final List<FriendInfo> b;
    protected boolean c;
    protected ItemFlex d;

    private void h() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) > 0) {
            Collections.sort(this.b, new Comparator(this) { // from class: com.xunmeng.pinduoduo.friend.adapter.m

                /* renamed from: a  reason: collision with root package name */
                private final l f15362a;

                @Override // java.util.Comparator
                public int compare(Object obj, Object obj2) {
                    return this.f15362a.g((FriendInfo) obj, (FriendInfo) obj2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15362a = this;
                }
            });
        }
    }

    public int e() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.b);
    }

    public void f(List<FriendInfo> list, String str) {
        if (list != null) {
            this.b.clear();
            this.b.addAll(list);
            this.f15360a = str;
            this.c = !TextUtils.isEmpty(str);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            h();
            PLog.logI("Pdd.BaseFriendsSearchAdapter", "sort time: " + (SystemClock.elapsedRealtime() - elapsedRealtime), "0");
            notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.d.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.d.getItemViewType(i);
    }

    public l() {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        ItemFlex itemFlex = new ItemFlex();
        this.d = itemFlex;
        itemFlex.add(1, new ICondition() { // from class: com.xunmeng.pinduoduo.friend.adapter.l.1
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                if (l.this.e() == 0 && l.this.c) {
                    return true;
                }
                return false;
            }
        }).add(3, arrayList).build();
    }

    private int i(String str, String str2) {
        if (TextUtils.isEmpty(str) == TextUtils.isEmpty(str2)) {
            return 0;
        }
        if (TextUtils.isEmpty(str)) {
            return 1;
        }
        return -1;
    }

    private int j(FriendInfo friendInfo, FriendInfo friendInfo2) {
        boolean isEmpty = TextUtils.isEmpty(friendInfo.getScid());
        if (isEmpty == TextUtils.isEmpty(friendInfo2.getScid())) {
            return 0;
        }
        if (isEmpty) {
            return 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int g(FriendInfo friendInfo, FriendInfo friendInfo2) {
        FriendInfo.MatchedWord matchedWord = friendInfo.getMatchedWord();
        FriendInfo.MatchedWord matchedWord2 = friendInfo2.getMatchedWord();
        int i = i(matchedWord.getMatchedContactWord(), matchedWord2.getMatchedContactWord());
        if (i != 0) {
            return i;
        }
        int i2 = i(matchedWord.getMatchedRemarkWord(), matchedWord2.getMatchedRemarkWord());
        if (i2 != 0) {
            return i2;
        }
        int i3 = i(matchedWord.getMatchedNicknameWord(), matchedWord2.getMatchedNicknameWord());
        if (i3 != 0) {
            return i3;
        }
        return j(friendInfo, friendInfo2);
    }
}
