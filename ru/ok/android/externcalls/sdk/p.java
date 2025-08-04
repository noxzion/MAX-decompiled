package ru.ok.android.externcalls.sdk;

import defpackage.ge1;
import defpackage.je1;
import defpackage.of3;
import ru.ok.android.externcalls.sdk.stereo.internal.StereoRoomManagerImpl;

/* loaded from: classes2.dex */
public final /* synthetic */ class p implements of3, StereoRoomManagerImpl.GrantRolesRequest {
    public final /* synthetic */ ConversationImpl a;

    public /* synthetic */ p(ConversationImpl conversationImpl) {
        this.a = conversationImpl;
    }

    @Override // defpackage.of3
    public void accept(Object obj) throws Throwable {
        this.a.lambda$addParticipant$29((Throwable) obj);
    }

    @Override // ru.ok.android.externcalls.sdk.stereo.internal.StereoRoomManagerImpl.GrantRolesRequest
    public void grantRoles(ge1 ge1Var, boolean z, je1[] je1VarArr, Runnable runnable, Runnable runnable2) {
        this.a.grantRoles(ge1Var, z, je1VarArr, runnable, runnable2);
    }
}
