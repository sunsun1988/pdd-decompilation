package com.xunmeng.pinduoduo.chat.newChat.liaoliao;

import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.ViewModel;
import com.google.gson.JsonObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MomentsViewModel extends ViewModel {
    private MutableLiveData<JsonObject> c = new MutableLiveData<>();

    public void b(JsonObject jsonObject) {
        this.c.postValue(jsonObject);
    }

    public MutableLiveData<JsonObject> a() {
        return this.c;
    }
}
