package defpackage;

/* loaded from: classes2.dex */
public final class x62 extends chd {
    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(y62 y62Var) {
        w62 w62Var = (w62) this.a;
        w62Var.setTitle(y62Var.a);
        w62Var.setSubtitle(y62Var.b);
        mz9 mz9Var = w62Var.a;
        mz9Var.setAvatarUrl(y62Var.c);
        CharSequence charSequence = y62Var.o;
        if (charSequence == null) {
            charSequence = "";
        }
        mz9Var.g(new ub0(charSequence, y62Var.X), true);
        w62Var.setDescriptions(y62Var.Y);
    }
}
