package com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean;

import com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.ConversationListComponent;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.BaseProps;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ConvListProps extends BaseProps {
    private IDataLoaderStateListener dataLoaderStateListener;
    private com.xunmeng.pinduoduo.chat.foundation.baseComponent.c eventBroadcast;
    private com.xunmeng.pinduoduo.chat.foundation.baseComponent.e eventHandler;
    private com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.e listAdapter;
    private com.xunmeng.pinduoduo.chat.foundation.baseComponent.f singleEventDispatch;

    public ConvListProps(com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.e eVar, ConversationListComponent conversationListComponent) {
        this.listAdapter = eVar;
        this.singleEventDispatch = conversationListComponent;
        this.eventBroadcast = conversationListComponent;
        this.eventHandler = conversationListComponent;
        this.dataLoaderStateListener = conversationListComponent;
    }

    public IDataLoaderStateListener getDataLoaderStateListener() {
        return this.dataLoaderStateListener;
    }

    public com.xunmeng.pinduoduo.chat.foundation.baseComponent.c getEventBroadcast() {
        return this.eventBroadcast;
    }

    public com.xunmeng.pinduoduo.chat.foundation.baseComponent.e getEventHandler() {
        return this.eventHandler;
    }

    public com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.e getListAdapter() {
        return this.listAdapter;
    }

    public com.xunmeng.pinduoduo.chat.foundation.baseComponent.f getSingleEventDispatch() {
        return this.singleEventDispatch;
    }
}
