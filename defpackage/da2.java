package defpackage;

/* loaded from: classes2.dex */
public final class da2 extends ifb {
    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        z92 z92Var = (z92) this.a;
        p92 p92Var = ((ccb) pg7Var).a;
        z92Var.setLink(p92Var.d);
        z92Var.setLoading(p92Var.e);
        String str = p92Var.c;
        z92Var.setChatTitle(str);
        ub0 ub0Var = new ub0(str, p92Var.b);
        int i = mz9.O0;
        mz9 mz9Var = z92Var.M0;
        mz9Var.g(ub0Var, true);
        mz9Var.setAvatarUrl(p92Var.a);
        z92Var.P0.setVisibility(p92Var.f && p92Var.g ? 0 : 8);
        z92Var.w();
    }
}
