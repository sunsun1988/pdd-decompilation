package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.model;

import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.ViewModel;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.model.bean.UpdateChatInfoResponse;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class DarenViewModel extends ViewModel {
    private MutableLiveData<UpdateChatInfoResponse> c = new MutableLiveData<>();

    public void b(UpdateChatInfoResponse updateChatInfoResponse) {
        if (updateChatInfoResponse != null) {
            this.c.postValue(updateChatInfoResponse);
        }
    }

    public MutableLiveData<UpdateChatInfoResponse> a() {
        return this.c;
    }
}
