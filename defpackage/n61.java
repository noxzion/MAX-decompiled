package defpackage;

/* loaded from: classes.dex */
public final class n61 extends chd {
    public final mod J0;
    public final t97 K0;

    public n61(fh3 fh3Var, mod modVar) {
        super(fh3Var);
        this.J0 = modVar;
        this.K0 = ez3.O(3, new c6(20, this));
    }

    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(eh6 eh6Var) {
        fh3 fh3Var = (fh3) this.a;
        fh3Var.setId(Long.hashCode(eh6Var.A0));
        fh3Var.setTitle(eh6Var.Y);
        boolean z = eh6Var.z0 instanceof tg6;
        long j = eh6Var.b;
        if (z) {
            fh3Var.F(j, null, null);
            fh3Var.setAvatarOverlay((oc0) this.K0.getValue());
        } else {
            fh3Var.setAvatarOverlay(null);
            String str = eh6Var.o;
            if (str == null) {
                str = "";
            }
            fh3Var.F(j, eh6Var.c, str);
        }
        fh3Var.setDescription(eh6Var.x0);
        fh3Var.setTime(eh6Var.Z);
        fh3Var.C(eh6Var.w0);
        int i = eh6Var.y0;
        fh3Var.A(i == 1);
        fh3Var.B(i == 2);
        fh3Var.V0 = eh6Var.a;
        fh3Var.T0 = this.J0;
    }
}
