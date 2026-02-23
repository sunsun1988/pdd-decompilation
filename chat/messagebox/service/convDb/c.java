package com.xunmeng.pinduoduo.chat.messagebox.service.convDb;

import android.arch.persistence.room.RoomDatabase;
import android.database.Cursor;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends IMsgboxConversationDao {
    private final RoomDatabase e;
    private final android.arch.persistence.room.c f;
    private final android.arch.persistence.room.b g;
    private final android.arch.persistence.room.b h;
    private final android.arch.persistence.room.i i;

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.convDb.IBaseDao
    /* renamed from: a */
    public long insert(MsgboxConversationPO msgboxConversationPO) {
        this.e.beginTransaction();
        try {
            long insertAndReturnId = this.f.insertAndReturnId(msgboxConversationPO);
            this.e.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            this.e.endTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.convDb.IBaseDao
    /* renamed from: b */
    public int delete(MsgboxConversationPO msgboxConversationPO) {
        this.e.beginTransaction();
        try {
            int handle = this.g.handle(msgboxConversationPO) + 0;
            this.e.setTransactionSuccessful();
            return handle;
        } finally {
            this.e.endTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.convDb.IBaseDao
    /* renamed from: c */
    public int update(MsgboxConversationPO msgboxConversationPO) {
        this.e.beginTransaction();
        try {
            int handle = this.h.handle(msgboxConversationPO) + 0;
            this.e.setTransactionSuccessful();
            return handle;
        } finally {
            this.e.endTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.convDb.IBaseDao
    /* renamed from: d */
    public void upsert(MsgboxConversationPO msgboxConversationPO) {
        this.e.beginTransaction();
        try {
            super.upsert((c) msgboxConversationPO);
            this.e.setTransactionSuccessful();
        } finally {
            this.e.endTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.convDb.IBaseDao
    public int delete(List<MsgboxConversationPO> list) {
        this.e.beginTransaction();
        try {
            int handleMultiple = this.g.handleMultiple(list) + 0;
            this.e.setTransactionSuccessful();
            return handleMultiple;
        } finally {
            this.e.endTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.convDb.IMsgboxConversationDao
    public int deleteConversationByMsgGroup(String str) {
        android.arch.persistence.a.f acquire = this.i.acquire();
        this.e.beginTransaction();
        try {
            if (str == null) {
                acquire.c(1);
            } else {
                acquire.f(1, str);
            }
            int a2 = acquire.a();
            this.e.setTransactionSuccessful();
            return a2;
        } finally {
            this.e.endTransaction();
            this.i.release(acquire);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.convDb.IBaseDao
    public List<Long> insert(List<MsgboxConversationPO> list) {
        this.e.beginTransaction();
        try {
            List<Long> insertAndReturnIdsList = this.f.insertAndReturnIdsList(list);
            this.e.setTransactionSuccessful();
            return insertAndReturnIdsList;
        } finally {
            this.e.endTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.convDb.IMsgboxConversationDao
    public List<MsgboxConversationPO> listALLConversation() {
        android.arch.persistence.room.h hVar;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int columnIndexOrThrow14;
        Long valueOf;
        int i;
        boolean z;
        boolean z2;
        android.arch.persistence.room.h o = android.arch.persistence.room.h.o("SELECT * from conversation", 0);
        Cursor query = this.e.query(o);
        try {
            columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            columnIndexOrThrow2 = query.getColumnIndexOrThrow("msgGroup");
            columnIndexOrThrow3 = query.getColumnIndexOrThrow("nickName");
            columnIndexOrThrow4 = query.getColumnIndexOrThrow("logo");
            columnIndexOrThrow5 = query.getColumnIndexOrThrow("remindType");
            columnIndexOrThrow6 = query.getColumnIndexOrThrow("unreadCount");
            columnIndexOrThrow7 = query.getColumnIndexOrThrow("lastMsgCid");
            columnIndexOrThrow8 = query.getColumnIndexOrThrow("notificationId");
            columnIndexOrThrow9 = query.getColumnIndexOrThrow("lastReadMsgCid");
            columnIndexOrThrow10 = query.getColumnIndexOrThrow("displayTime");
            columnIndexOrThrow11 = query.getColumnIndexOrThrow("updateTime");
            columnIndexOrThrow12 = query.getColumnIndexOrThrow("summary");
            columnIndexOrThrow13 = query.getColumnIndexOrThrow("mentionText");
            columnIndexOrThrow14 = query.getColumnIndexOrThrow("mentionId");
            hVar = o;
        } catch (Throwable th) {
            th = th;
            hVar = o;
        }
        try {
            int columnIndexOrThrow15 = query.getColumnIndexOrThrow("markUnread");
            int columnIndexOrThrow16 = query.getColumnIndexOrThrow("isTop");
            int columnIndexOrThrow17 = query.getColumnIndexOrThrow("ext");
            int i2 = columnIndexOrThrow14;
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                MsgboxConversationPO msgboxConversationPO = new MsgboxConversationPO();
                if (query.isNull(columnIndexOrThrow)) {
                    valueOf = null;
                } else {
                    valueOf = Long.valueOf(query.getLong(columnIndexOrThrow));
                }
                int i3 = columnIndexOrThrow;
                msgboxConversationPO.setId(valueOf);
                msgboxConversationPO.setMsgGroup(query.getString(columnIndexOrThrow2));
                msgboxConversationPO.setNickName(query.getString(columnIndexOrThrow3));
                msgboxConversationPO.setLogo(query.getString(columnIndexOrThrow4));
                msgboxConversationPO.setRemindType(query.getInt(columnIndexOrThrow5));
                msgboxConversationPO.setUnreadCount(query.getInt(columnIndexOrThrow6));
                msgboxConversationPO.setLastMsgCid(query.getString(columnIndexOrThrow7));
                msgboxConversationPO.setNotificationId(query.getString(columnIndexOrThrow8));
                msgboxConversationPO.setLastReadMsgCid(query.getString(columnIndexOrThrow9));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                msgboxConversationPO.setDisplayTime(query.getLong(columnIndexOrThrow10));
                msgboxConversationPO.setUpdateTime(query.getLong(columnIndexOrThrow11));
                msgboxConversationPO.setSummary(query.getString(columnIndexOrThrow12));
                msgboxConversationPO.setMentionText(query.getString(columnIndexOrThrow13));
                int i6 = i2;
                msgboxConversationPO.setMentionId(query.getString(i6));
                int i7 = columnIndexOrThrow15;
                if (query.getInt(i7) != 0) {
                    i = i4;
                    z = true;
                } else {
                    i = i4;
                    z = false;
                }
                msgboxConversationPO.setMarkUnread(z);
                int i8 = columnIndexOrThrow16;
                if (query.getInt(i8) != 0) {
                    columnIndexOrThrow16 = i8;
                    z2 = true;
                } else {
                    columnIndexOrThrow16 = i8;
                    z2 = false;
                }
                msgboxConversationPO.setTop(z2);
                int i9 = columnIndexOrThrow17;
                int i10 = columnIndexOrThrow13;
                msgboxConversationPO.setExt(query.getString(i9));
                arrayList.add(msgboxConversationPO);
                i2 = i6;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow13 = i10;
                columnIndexOrThrow17 = i9;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow = i3;
            }
            query.close();
            hVar.q();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            query.close();
            hVar.q();
            throw th;
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.convDb.IMsgboxConversationDao
    public MsgboxConversationPO listConvByMsgGroup(String str) {
        android.arch.persistence.room.h hVar;
        int columnIndexOrThrow;
        int columnIndexOrThrow2;
        int columnIndexOrThrow3;
        int columnIndexOrThrow4;
        int columnIndexOrThrow5;
        int columnIndexOrThrow6;
        int columnIndexOrThrow7;
        int columnIndexOrThrow8;
        int columnIndexOrThrow9;
        int columnIndexOrThrow10;
        int columnIndexOrThrow11;
        int columnIndexOrThrow12;
        int columnIndexOrThrow13;
        int columnIndexOrThrow14;
        boolean z;
        android.arch.persistence.room.h o = android.arch.persistence.room.h.o("SELECT * from conversation where msgGroup = ? LIMIT 1", 1);
        if (str == null) {
            o.c(1);
        } else {
            o.f(1, str);
        }
        Cursor query = this.e.query(o);
        try {
            columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            columnIndexOrThrow2 = query.getColumnIndexOrThrow("msgGroup");
            columnIndexOrThrow3 = query.getColumnIndexOrThrow("nickName");
            columnIndexOrThrow4 = query.getColumnIndexOrThrow("logo");
            columnIndexOrThrow5 = query.getColumnIndexOrThrow("remindType");
            columnIndexOrThrow6 = query.getColumnIndexOrThrow("unreadCount");
            columnIndexOrThrow7 = query.getColumnIndexOrThrow("lastMsgCid");
            columnIndexOrThrow8 = query.getColumnIndexOrThrow("notificationId");
            columnIndexOrThrow9 = query.getColumnIndexOrThrow("lastReadMsgCid");
            columnIndexOrThrow10 = query.getColumnIndexOrThrow("displayTime");
            columnIndexOrThrow11 = query.getColumnIndexOrThrow("updateTime");
            columnIndexOrThrow12 = query.getColumnIndexOrThrow("summary");
            columnIndexOrThrow13 = query.getColumnIndexOrThrow("mentionText");
            columnIndexOrThrow14 = query.getColumnIndexOrThrow("mentionId");
            hVar = o;
        } catch (Throwable th) {
            th = th;
            hVar = o;
        }
        try {
            int columnIndexOrThrow15 = query.getColumnIndexOrThrow("markUnread");
            int columnIndexOrThrow16 = query.getColumnIndexOrThrow("isTop");
            int columnIndexOrThrow17 = query.getColumnIndexOrThrow("ext");
            MsgboxConversationPO msgboxConversationPO = null;
            Long valueOf = null;
            if (query.moveToFirst()) {
                MsgboxConversationPO msgboxConversationPO2 = new MsgboxConversationPO();
                if (!query.isNull(columnIndexOrThrow)) {
                    valueOf = Long.valueOf(query.getLong(columnIndexOrThrow));
                }
                msgboxConversationPO2.setId(valueOf);
                msgboxConversationPO2.setMsgGroup(query.getString(columnIndexOrThrow2));
                msgboxConversationPO2.setNickName(query.getString(columnIndexOrThrow3));
                msgboxConversationPO2.setLogo(query.getString(columnIndexOrThrow4));
                msgboxConversationPO2.setRemindType(query.getInt(columnIndexOrThrow5));
                msgboxConversationPO2.setUnreadCount(query.getInt(columnIndexOrThrow6));
                msgboxConversationPO2.setLastMsgCid(query.getString(columnIndexOrThrow7));
                msgboxConversationPO2.setNotificationId(query.getString(columnIndexOrThrow8));
                msgboxConversationPO2.setLastReadMsgCid(query.getString(columnIndexOrThrow9));
                msgboxConversationPO2.setDisplayTime(query.getLong(columnIndexOrThrow10));
                msgboxConversationPO2.setUpdateTime(query.getLong(columnIndexOrThrow11));
                msgboxConversationPO2.setSummary(query.getString(columnIndexOrThrow12));
                msgboxConversationPO2.setMentionText(query.getString(columnIndexOrThrow13));
                msgboxConversationPO2.setMentionId(query.getString(columnIndexOrThrow14));
                boolean z2 = false;
                if (query.getInt(columnIndexOrThrow15) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                msgboxConversationPO2.setMarkUnread(z);
                if (query.getInt(columnIndexOrThrow16) != 0) {
                    z2 = true;
                }
                msgboxConversationPO2.setTop(z2);
                msgboxConversationPO2.setExt(query.getString(columnIndexOrThrow17));
                msgboxConversationPO = msgboxConversationPO2;
            }
            query.close();
            hVar.q();
            return msgboxConversationPO;
        } catch (Throwable th2) {
            th = th2;
            query.close();
            hVar.q();
            throw th;
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.convDb.IBaseDao
    public int update(List<MsgboxConversationPO> list) {
        this.e.beginTransaction();
        try {
            int handleMultiple = this.h.handleMultiple(list) + 0;
            this.e.setTransactionSuccessful();
            return handleMultiple;
        } finally {
            this.e.endTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.convDb.IBaseDao
    public void upsert(List<MsgboxConversationPO> list) {
        this.e.beginTransaction();
        try {
            super.upsert((List) list);
            this.e.setTransactionSuccessful();
        } finally {
            this.e.endTransaction();
        }
    }

    public c(RoomDatabase roomDatabase) {
        this.e = roomDatabase;
        this.f = new android.arch.persistence.room.c<MsgboxConversationPO>(roomDatabase) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.convDb.c.1
            @Override // android.arch.persistence.room.c
            /* renamed from: b */
            public void bind(android.arch.persistence.a.f fVar, MsgboxConversationPO msgboxConversationPO) {
                if (msgboxConversationPO.getId() == null) {
                    fVar.c(1);
                } else {
                    fVar.d(1, p.c(msgboxConversationPO.getId()));
                }
                if (msgboxConversationPO.getMsgGroup() == null) {
                    fVar.c(2);
                } else {
                    fVar.f(2, msgboxConversationPO.getMsgGroup());
                }
                if (msgboxConversationPO.getNickName() == null) {
                    fVar.c(3);
                } else {
                    fVar.f(3, msgboxConversationPO.getNickName());
                }
                if (msgboxConversationPO.getLogo() == null) {
                    fVar.c(4);
                } else {
                    fVar.f(4, msgboxConversationPO.getLogo());
                }
                fVar.d(5, msgboxConversationPO.getRemindType());
                fVar.d(6, msgboxConversationPO.getUnreadCount());
                if (msgboxConversationPO.getLastMsgCid() == null) {
                    fVar.c(7);
                } else {
                    fVar.f(7, msgboxConversationPO.getLastMsgCid());
                }
                if (msgboxConversationPO.getNotificationId() == null) {
                    fVar.c(8);
                } else {
                    fVar.f(8, msgboxConversationPO.getNotificationId());
                }
                if (msgboxConversationPO.getLastReadMsgCid() == null) {
                    fVar.c(9);
                } else {
                    fVar.f(9, msgboxConversationPO.getLastReadMsgCid());
                }
                fVar.d(10, msgboxConversationPO.getDisplayTime());
                fVar.d(11, msgboxConversationPO.getUpdateTime());
                if (msgboxConversationPO.getSummary() == null) {
                    fVar.c(12);
                } else {
                    fVar.f(12, msgboxConversationPO.getSummary());
                }
                if (msgboxConversationPO.getMentionText() == null) {
                    fVar.c(13);
                } else {
                    fVar.f(13, msgboxConversationPO.getMentionText());
                }
                if (msgboxConversationPO.getMentionId() == null) {
                    fVar.c(14);
                } else {
                    fVar.f(14, msgboxConversationPO.getMentionId());
                }
                fVar.d(15, msgboxConversationPO.isMarkUnread() ? 1L : 0L);
                fVar.d(16, msgboxConversationPO.isTop() ? 1L : 0L);
                if (msgboxConversationPO.getExt() == null) {
                    fVar.c(17);
                } else {
                    fVar.f(17, msgboxConversationPO.getExt());
                }
            }

            @Override // android.arch.persistence.room.i
            public String createQuery() {
                return "INSERT OR IGNORE INTO `conversation`(`id`,`msgGroup`,`nickName`,`logo`,`remindType`,`unreadCount`,`lastMsgCid`,`notificationId`,`lastReadMsgCid`,`displayTime`,`updateTime`,`summary`,`mentionText`,`mentionId`,`markUnread`,`isTop`,`ext`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
        this.g = new android.arch.persistence.room.b<MsgboxConversationPO>(roomDatabase) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.convDb.c.2
            @Override // android.arch.persistence.room.b
            /* renamed from: b */
            public void bind(android.arch.persistence.a.f fVar, MsgboxConversationPO msgboxConversationPO) {
                if (msgboxConversationPO.getId() == null) {
                    fVar.c(1);
                } else {
                    fVar.d(1, p.c(msgboxConversationPO.getId()));
                }
            }

            @Override // android.arch.persistence.room.b, android.arch.persistence.room.i
            public String createQuery() {
                return "DELETE FROM `conversation` WHERE `id` = ?";
            }
        };
        this.h = new android.arch.persistence.room.b<MsgboxConversationPO>(roomDatabase) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.convDb.c.3
            @Override // android.arch.persistence.room.b
            /* renamed from: b */
            public void bind(android.arch.persistence.a.f fVar, MsgboxConversationPO msgboxConversationPO) {
                if (msgboxConversationPO.getId() == null) {
                    fVar.c(1);
                } else {
                    fVar.d(1, p.c(msgboxConversationPO.getId()));
                }
                if (msgboxConversationPO.getMsgGroup() == null) {
                    fVar.c(2);
                } else {
                    fVar.f(2, msgboxConversationPO.getMsgGroup());
                }
                if (msgboxConversationPO.getNickName() == null) {
                    fVar.c(3);
                } else {
                    fVar.f(3, msgboxConversationPO.getNickName());
                }
                if (msgboxConversationPO.getLogo() == null) {
                    fVar.c(4);
                } else {
                    fVar.f(4, msgboxConversationPO.getLogo());
                }
                fVar.d(5, msgboxConversationPO.getRemindType());
                fVar.d(6, msgboxConversationPO.getUnreadCount());
                if (msgboxConversationPO.getLastMsgCid() == null) {
                    fVar.c(7);
                } else {
                    fVar.f(7, msgboxConversationPO.getLastMsgCid());
                }
                if (msgboxConversationPO.getNotificationId() == null) {
                    fVar.c(8);
                } else {
                    fVar.f(8, msgboxConversationPO.getNotificationId());
                }
                if (msgboxConversationPO.getLastReadMsgCid() == null) {
                    fVar.c(9);
                } else {
                    fVar.f(9, msgboxConversationPO.getLastReadMsgCid());
                }
                fVar.d(10, msgboxConversationPO.getDisplayTime());
                fVar.d(11, msgboxConversationPO.getUpdateTime());
                if (msgboxConversationPO.getSummary() == null) {
                    fVar.c(12);
                } else {
                    fVar.f(12, msgboxConversationPO.getSummary());
                }
                if (msgboxConversationPO.getMentionText() == null) {
                    fVar.c(13);
                } else {
                    fVar.f(13, msgboxConversationPO.getMentionText());
                }
                if (msgboxConversationPO.getMentionId() == null) {
                    fVar.c(14);
                } else {
                    fVar.f(14, msgboxConversationPO.getMentionId());
                }
                fVar.d(15, msgboxConversationPO.isMarkUnread() ? 1L : 0L);
                fVar.d(16, msgboxConversationPO.isTop() ? 1L : 0L);
                if (msgboxConversationPO.getExt() == null) {
                    fVar.c(17);
                } else {
                    fVar.f(17, msgboxConversationPO.getExt());
                }
                if (msgboxConversationPO.getId() == null) {
                    fVar.c(18);
                } else {
                    fVar.d(18, p.c(msgboxConversationPO.getId()));
                }
            }

            @Override // android.arch.persistence.room.b, android.arch.persistence.room.i
            public String createQuery() {
                return "UPDATE OR ABORT `conversation` SET `id` = ?,`msgGroup` = ?,`nickName` = ?,`logo` = ?,`remindType` = ?,`unreadCount` = ?,`lastMsgCid` = ?,`notificationId` = ?,`lastReadMsgCid` = ?,`displayTime` = ?,`updateTime` = ?,`summary` = ?,`mentionText` = ?,`mentionId` = ?,`markUnread` = ?,`isTop` = ?,`ext` = ? WHERE `id` = ?";
            }
        };
        this.i = new android.arch.persistence.room.i(roomDatabase) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.convDb.c.4
            @Override // android.arch.persistence.room.i
            public String createQuery() {
                return "DELETE from conversation where msgGroup = ?";
            }
        };
    }
}
