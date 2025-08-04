package defpackage;

import java.util.List;
import one.me.profile.screens.avatars.ContactAvatarWidget;

/* loaded from: classes2.dex */
public final class eg3 extends lx3 {
    public List A0;

    @Override // defpackage.lx3
    public final void E(sgc sgcVar, int i) {
        sgcVar.R(new vgc(new ContactAvatarWidget((bg3) this.A0.get(i)), null, null, null, false, -1));
    }

    @Override // defpackage.f6c
    public final int j() {
        return this.A0.size();
    }

    @Override // defpackage.lx3, defpackage.f6c
    public final long k(int i) {
        return ((bg3) this.A0.get(i)).a;
    }
}
