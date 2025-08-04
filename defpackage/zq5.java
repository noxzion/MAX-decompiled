package defpackage;

/* loaded from: classes.dex */
public final class zq5 extends chd {
    @Override // defpackage.chd
    public final void D() {
        ((hy1) this.a).setOnTrailClick(null);
    }

    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(tq5 tq5Var) {
        hy1 hy1Var = (hy1) this.a;
        hy1Var.setTitle(tq5Var.c);
        String str = tq5Var.b;
        mz9 mz9Var = hy1Var.a;
        mz9Var.setAvatarUrl(str);
        CharSequence charSequence = tq5Var.X;
        if (charSequence == null) {
            charSequence = "";
        }
        mz9Var.g(new ub0(charSequence, tq5Var.o), true);
        hy1Var.requestLayout();
        hy1Var.invalidate();
        hy1Var.setVerified(tq5Var.Y);
    }
}
