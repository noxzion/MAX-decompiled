package defpackage;

import ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants;

/* loaded from: classes2.dex */
public final /* synthetic */ class ief implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ nhd b;

    public /* synthetic */ ief(nhd nhdVar, int i) {
        this.a = i;
        this.b = nhdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        nhd nhdVar = this.b;
        switch (i) {
            case 0:
                WaitingRoomParticipants.loadWaitingParticipantIdsPageSingle$lambda$6$lambda$5(nhdVar);
                break;
            default:
                WaitingRoomParticipants.resolveInternalIdSingle$lambda$1$lambda$0(nhdVar);
                break;
        }
    }
}
