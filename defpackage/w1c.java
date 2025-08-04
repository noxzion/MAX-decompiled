package defpackage;

import android.view.View;

/* loaded from: classes.dex */
public final class w1c extends chd {
    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(t1c t1cVar) {
        boolean z = t1cVar.Z;
        View view = this.a;
        if (z) {
            ((v1c) view).setAvatarShape(fz9.a);
        }
        String str = t1cVar.c;
        ((v1c) view).setAvatar(str);
        if (str == null) {
            ((v1c) view).setAbbreviation(new ub0(t1cVar.o, this.X));
        }
        ((v1c) view).setName(t1cVar.b);
        ((v1c) view).setVerified(t1cVar.Y);
        ((v1c) view).setOnline(t1cVar.X);
    }
}
