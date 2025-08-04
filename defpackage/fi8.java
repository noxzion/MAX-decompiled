package defpackage;

import android.net.Uri;

/* loaded from: classes2.dex */
public final class fi8 extends chd {
    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(ei8 ei8Var) {
        String string;
        kh3 kh3Var = (kh3) this.a;
        long j = ei8Var.a;
        kh3Var.setId(Long.hashCode(j));
        kh3Var.setEnabled(ei8Var.y0);
        kh3Var.setName(ei8Var.b);
        kh3Var.setMessage(ei8Var.o.a(kh3Var.getContext()));
        kh3Var.setVerified(ei8Var.Z);
        mge mgeVar = ei8Var.B0;
        kh3Var.setAlias(mgeVar != null ? mgeVar.a(kh3Var.getContext()) : null);
        kh3Var.N();
        kh3Var.setOnClickListener(null);
        Uri uri = ei8Var.X;
        if (uri == null || (string = uri.toString()) == null) {
            string = Uri.EMPTY.toString();
        }
        kh3Var.O(j, ei8Var.Y, string);
        kh3Var.setSelectionEnabled(false);
    }
}
