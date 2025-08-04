package ru.ok.tamtam.chats;

import defpackage.pae;
import defpackage.tt0;
import defpackage.xg0;

/* loaded from: classes2.dex */
public abstract class a {
    public static final xg0 a(tt0 tt0Var, pae paeVar) {
        ChatsEventsByBus chatsEventsByBus = new ChatsEventsByBus(paeVar);
        tt0Var.d(chatsEventsByBus);
        return chatsEventsByBus;
    }
}
