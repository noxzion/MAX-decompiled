package defpackage;

/* loaded from: classes2.dex */
public final class vb extends chd {
    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(fa faVar) {
        kh3 kh3Var = (kh3) this.a;
        kh3Var.setId(Long.hashCode(faVar.Z));
        kh3Var.setName(faVar.b);
        mge mgeVar = faVar.c;
        kh3Var.setMessage(mgeVar != null ? mgeVar.a(kh3Var.getContext()) : null);
        kh3Var.N();
        kh3Var.setOnClickListener(null);
        kh3Var.setVerified(faVar.Y);
        kh3Var.O(faVar.a, faVar.X, faVar.o);
        kh3Var.setSelectionEnabled(false);
    }
}
