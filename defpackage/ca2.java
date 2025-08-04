package defpackage;

/* loaded from: classes2.dex */
public final class ca2 extends qc2 {
    @Override // defpackage.qc2
    public final void F(rh8 rh8Var, u16 u16Var, i26 i26Var) {
        ph8 ph8Var = (ph8) rh8Var;
        nc2 nc2Var = (nc2) this.a;
        A(ph8Var);
        a24.Z(nc2Var, 300L, new aa2(u16Var, ph8Var, 2));
        nc2Var.setOnLongClickListener(new ba2(i26Var, ph8Var, this, 1));
    }

    @Override // defpackage.chd
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public final void A(ph8 ph8Var) {
        nc2 nc2Var = (nc2) this.a;
        nc2Var.setId((int) ph8Var.a);
        nc2Var.setTitle(ph8Var.X);
        CharSequence charSequence = ph8Var.Z;
        if (charSequence != null) {
            nc2Var.setLink(charSequence);
        }
        nc2Var.setSubtitle(ph8Var.Y);
        nc2Var.setLinkPhoto(ph8Var.o);
    }
}
