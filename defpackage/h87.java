package defpackage;

import one.me.common.drawable.SavedMessagesIconDrawable;

/* loaded from: classes2.dex */
public final /* synthetic */ class h87 extends x26 implements u16 {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h87(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.a = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0874  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x024c  */
    @Override // defpackage.u16
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 2328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h87.invoke(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h87(int i, Object obj) {
        super(1, 0, oj1.class, obj, "onAllParticipantsLoadError", "onAllParticipantsLoadError(Ljava/lang/Throwable;)V");
        this.a = i;
        switch (i) {
            case 23:
                super(1, 0, oj1.class, obj, "onAllRoomsLoaded", "onAllRoomsLoaded(Lru/ok/android/webrtc/signaling/sessionroom/event/SignalingSessionRooms;)V");
                break;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                super(1, 0, oj1.class, obj, "onAllRoomsLoadError", "onAllRoomsLoadError(Ljava/lang/Throwable;)V");
                break;
            default:
                break;
        }
    }
}
