package com.xunmeng.pinduoduo.friend;

import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.social.common.entity.ContactsFriendResponse;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.timeline.extension.friends.TimelineFriend;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ci extends com.google.gson.p<ContactsFriendResponse> {
    @Override // com.google.gson.p
    /* renamed from: b */
    public ContactsFriendResponse d(com.google.gson.stream.a aVar) throws IOException {
        ContactsFriendResponse contactsFriendResponse = new ContactsFriendResponse();
        aVar.c();
        while (aVar.e()) {
            String g = aVar.g();
            char c = 65535;
            switch (com.xunmeng.pinduoduo.aop_defensor.l.i(g)) {
                case -892481550:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "status")) {
                        c = 0;
                        break;
                    }
                    break;
                case -705419236:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "total_size")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3433103:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "page")) {
                        c = 3;
                        break;
                    }
                    break;
                case 3530753:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "size")) {
                        c = 2;
                        break;
                    }
                    break;
                case 181965916:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "list_id")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1277679965:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "contact_list")) {
                        c = 5;
                        break;
                    }
                    break;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        if (c != 3) {
                            if (c != 4) {
                                if (c != 5) {
                                    aVar.n();
                                } else {
                                    aVar.a();
                                    ArrayList arrayList = new ArrayList();
                                    while (aVar.e()) {
                                        aVar.c();
                                        FriendInfo friendInfo = new FriendInfo();
                                        c(aVar, friendInfo);
                                        arrayList.add(friendInfo);
                                        aVar.d();
                                    }
                                    contactsFriendResponse.setContact_list(arrayList);
                                    aVar.b();
                                }
                            } else {
                                contactsFriendResponse.setTotalSize(aVar.m());
                            }
                        } else {
                            contactsFriendResponse.setPage(aVar.m());
                        }
                    } else {
                        contactsFriendResponse.setSize(aVar.m());
                    }
                } else {
                    contactsFriendResponse.setListId(aVar.h());
                }
            } else {
                contactsFriendResponse.setStatus(aVar.m());
            }
        }
        aVar.d();
        return contactsFriendResponse;
    }

    private void c(com.google.gson.stream.a aVar, FriendInfo friendInfo) throws IOException {
        while (aVar.e()) {
            String g = aVar.g();
            char c = 65535;
            switch (com.xunmeng.pinduoduo.aop_defensor.l.i(g)) {
                case -1797458756:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "friend_ship_status_desc")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1588936802:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "remark_name_pinyin")) {
                        c = 14;
                        break;
                    }
                    break;
                case -1405959847:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "avatar")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1266283874:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "friend")) {
                        c = 6;
                        break;
                    }
                    break;
                case -1249512767:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "gender")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1043866982:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "nickname_pinyin")) {
                        c = '\r';
                        break;
                    }
                    break;
                case -374296211:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "sort_order")) {
                        c = 5;
                        break;
                    }
                    break;
                case 3524459:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "scid")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 67842110:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "contact_name_pinyin")) {
                        c = 11;
                        break;
                    }
                    break;
                case 70690926:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, LiveChatRichSpan.CONTENT_TYPE_NICKNAME)) {
                        c = 7;
                        break;
                    }
                    break;
                case 384733053:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "encrypted_mobile")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 418816820:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "friend_ship_status")) {
                        c = 0;
                        break;
                    }
                    break;
                case 1277731658:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "contact_name")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 1615086568:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "display_name")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1993449450:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "remark_name")) {
                        c = '\b';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    friendInfo.setFriendShipStatus(aVar.m());
                    break;
                case 1:
                    friendInfo.setGender(aVar.m());
                    break;
                case 2:
                    friendInfo.setFriendShipStatusDesc(aVar.h());
                    break;
                case 3:
                    friendInfo.setDisplayName(aVar.h());
                    break;
                case 4:
                    friendInfo.setAvatar(aVar.h());
                    break;
                case 5:
                    friendInfo.setSort_order(aVar.m());
                    break;
                case 6:
                    friendInfo.setFriend(aVar.i());
                    break;
                case 7:
                    friendInfo.setNickname(aVar.h());
                    break;
                case '\b':
                    friendInfo.setRemarkName(aVar.h());
                    break;
                case '\t':
                    friendInfo.setEncryptedMobile(aVar.h());
                    break;
                case '\n':
                    friendInfo.setContact_name(aVar.h());
                    break;
                case 11:
                    aVar.a();
                    ArrayList arrayList = new ArrayList();
                    h(aVar, arrayList);
                    friendInfo.setContactNamePinyin(arrayList);
                    aVar.b();
                    break;
                case '\f':
                    friendInfo.setScid(aVar.h());
                    break;
                case '\r':
                    aVar.a();
                    ArrayList arrayList2 = new ArrayList();
                    h(aVar, arrayList2);
                    friendInfo.setNicknamePinyin(arrayList2);
                    aVar.b();
                    break;
                case 14:
                    aVar.a();
                    ArrayList arrayList3 = new ArrayList();
                    h(aVar, arrayList3);
                    friendInfo.setRemarkNamePinyin(arrayList3);
                    aVar.b();
                    break;
                default:
                    aVar.n();
                    break;
            }
        }
    }

    private void h(com.google.gson.stream.a aVar, List<TimelineFriend.PinyinEntity> list) throws IOException {
        while (aVar.e()) {
            aVar.c();
            TimelineFriend.PinyinEntity pinyinEntity = new TimelineFriend.PinyinEntity();
            while (aVar.e()) {
                String g = aVar.g();
                char c = 65535;
                int i = com.xunmeng.pinduoduo.aop_defensor.l.i(g);
                if (i != -2048326952) {
                    if (i == -988136023 && com.xunmeng.pinduoduo.aop_defensor.l.R(g, "pinyin")) {
                        c = 1;
                    }
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(g, "is_chinese")) {
                    c = 0;
                }
                if (c != 0) {
                    if (c != 1) {
                        aVar.n();
                    } else {
                        aVar.a();
                        while (aVar.e()) {
                            pinyinEntity.getPinyin().add(aVar.h());
                        }
                        aVar.b();
                    }
                } else {
                    pinyinEntity.setChinese(aVar.i());
                }
            }
            list.add(pinyinEntity);
            aVar.d();
        }
    }

    @Override // com.google.gson.p
    /* renamed from: a */
    public void e(com.google.gson.stream.b bVar, ContactsFriendResponse contactsFriendResponse) throws IOException {
    }
}
