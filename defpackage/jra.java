package defpackage;

import android.net.Uri;

/* loaded from: classes.dex */
public final class jra extends chd {
    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(ira iraVar) {
        String string;
        kh3 kh3Var = (kh3) this.a;
        kh3Var.setId(Long.hashCode(iraVar.z0));
        kh3Var.setEnabled(iraVar.y0);
        kh3Var.setName(iraVar.c);
        mge mgeVar = iraVar.o;
        kh3Var.setMessage(mgeVar != null ? mgeVar.a(kh3Var.getContext()) : null);
        kh3Var.setOnClickListener(null);
        Uri uri = iraVar.X;
        if (uri == null || (string = uri.toString()) == null) {
            string = Uri.EMPTY.toString();
        }
        kh3Var.O(iraVar.b, iraVar.x0, string);
        kh3Var.setVerified(iraVar.Z);
    }
}
