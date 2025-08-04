package defpackage;

import android.net.Uri;

/* loaded from: classes.dex */
public final class xk3 extends chd {
    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(lk3 lk3Var) {
        kh3 kh3Var = (kh3) this.a;
        long j = lk3Var.a;
        kh3Var.setId(Long.hashCode(j));
        kh3Var.setName(lk3Var.b);
        kh3Var.setMessage(lk3Var.X);
        kh3Var.setVerified(lk3Var.x0);
        kh3Var.N();
        kh3Var.setOnClickListener(null);
        Uri uri = lk3Var.Z;
        kh3Var.O(j, lk3Var.y0, uri != null ? uri.toString() : null);
        kh3Var.setSelectionEnabled(false);
    }
}
