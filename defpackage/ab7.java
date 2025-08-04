package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class ab7 {
    public final iv6 a;
    public final t97 b;
    public final grd c;
    public final t0c d;
    public final ContextScope e;
    public final tc9 f;

    public ab7(tt0 tt0Var, iv6 iv6Var, t97 t97Var, pae paeVar) {
        this.a = iv6Var;
        this.b = t97Var;
        grd grdVarA = hrd.a(new mte(new uq7(10)));
        this.c = grdVarA;
        this.d = new t0c(grdVarA);
        this.e = n1g.a(((n3a) paeVar).a());
        this.f = uc9.a();
        tt0Var.d(this);
    }

    public static final void a(ab7 ab7Var, long j) {
        CharSequence charSequenceF = ((ma2) ((ho2) ab7Var.b.getValue())).f(j);
        if (charSequenceF == null) {
            charSequenceF = "";
        }
        ip2 ip2Var = new ip2(charSequenceF, j);
        grd grdVar = ab7Var.c;
        mte mteVar = (mte) grdVar.getValue();
        uq7 uq7Var = new uq7(mteVar.a.h());
        uq7 uq7Var2 = mteVar.a;
        int iH = uq7Var2.h();
        for (int i = 0; i < iH; i++) {
            uq7Var.f(uq7Var2.e(i), uq7Var2.i(i));
        }
        uq7Var.f(j, ip2Var);
        grdVar.m(null, new mte(uq7Var));
    }

    public static final void b(ab7 ab7Var, long j) {
        grd grdVar = ab7Var.c;
        mte mteVar = (mte) grdVar.getValue();
        uq7 uq7Var = new uq7(mteVar.a.h());
        uq7 uq7Var2 = mteVar.a;
        int iH = uq7Var2.h();
        for (int i = 0; i < iH; i++) {
            uq7Var.f(uq7Var2.e(i), uq7Var2.i(i));
        }
        uq7Var.g(j);
        grdVar.m(null, new mte(uq7Var));
    }

    @a1e
    public final void onEvent(lte lteVar) {
        xs7.E(this.e, null, null, new za7(this, lteVar, null), 3);
    }
}
