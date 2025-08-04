package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import one.me.profile.screens.members.ChatAdminsScreen;
import one.me.profile.screens.members.ChatMembersScreen;
import one.me.profileedit.ProfileEditScreen;
import one.me.stickerspreview.StickerPreviewScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class o6b implements i34 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o6b(long j, ch2 ch2Var) {
        this.a = 0;
        this.c = ch2Var;
        this.b = j;
    }

    @Override // defpackage.i34
    public final Object a() {
        switch (this.a) {
            case 0:
                ch2 ch2Var = ch2.ADMIN;
                ch2 ch2Var2 = (ch2) this.c;
                long j = this.b;
                return ch2Var2 == ch2Var ? new ChatAdminsScreen(j) : new ChatMembersScreen(j, ch2Var2);
            case 1:
                return new ProfileEditScreen(this.b, (d8b) this.c);
            default:
                Bundle bundle = (Bundle) this.c;
                Long lT0 = x87.t0("chat_id", bundle);
                long jLongValue = lT0 != null ? lT0.longValue() : 0L;
                Long lT02 = x87.t0("forward_id", bundle);
                return new StickerPreviewScreen(this.b, jLongValue, lT02 != null ? lT02.longValue() : 0L);
        }
    }

    public /* synthetic */ o6b(long j, Parcelable parcelable, int i) {
        this.a = i;
        this.b = j;
        this.c = parcelable;
    }
}
