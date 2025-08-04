package defpackage;

import ru.ok.tamtam.errors.TamErrorException;

/* loaded from: classes2.dex */
public final class e92 extends ol implements qce {
    public final long A0;
    public final boolean B0;
    public final boolean C0;
    public final md4 D0;
    public final long X;
    public final long Y;
    public final long Z;
    public final long o;
    public final String w0;
    public final int x0;
    public final long y0;
    public final int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e92(long j, long j2, long j3, long j4, long j5, String str, int i, int i2, long j6, md4 md4Var, int i3) {
        super(j);
        String str2 = (i3 & 32) != 0 ? null : str;
        int i4 = (i3 & 64) != 0 ? 0 : i;
        int i5 = (i3 & 256) != 0 ? 0 : i2;
        long j7 = (i3 & 512) != 0 ? 0L : j6;
        this.o = j2;
        this.X = j3;
        this.Y = j4;
        this.Z = j5;
        this.w0 = str2;
        this.x0 = i4;
        this.y0 = 0L;
        this.z0 = i5;
        this.A0 = j7;
        this.B0 = false;
        this.C0 = true;
        this.D0 = md4Var;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) throws Throwable {
        zde zdeVarJ;
        f92 f92Var = (f92) lbeVar;
        try {
            xs7.M(bw4.a, new d92(this, f92Var, null));
        } catch (TamErrorException unused) {
            String name = e92.class.getName();
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.w0, name, "fail to get missed contacts for chat history", null);
            }
        }
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        ((l92) plVar.S.getValue()).a(this.a, this.o, this.Y, this.x0, this.y0, this.z0, this.A0, f92Var, this.D0);
        long j = this.Z;
        if (j == 0 || (zdeVarJ = t().j(j)) == null) {
            return;
        }
        pl plVar2 = this.c;
        if (plVar2 == null) {
            plVar2 = null;
        }
        ((luf) plVar2.g.getValue()).a((n1d) zdeVarJ.f);
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        tf3 tf3VarK;
        if ("not.found".equals(uaeVar.b)) {
            i22 i22VarB = m().B(this.o);
            if (i22VarB != null && i22VarB.J() && (tf3VarK = i22VarB.k()) != null) {
                n().o(tf3VarK.n());
            }
        } else {
            l().c(new jh0(this.a, uaeVar));
        }
        long j = this.Z;
        if (j != 0) {
            if (uaeVar instanceof lae) {
                t().n(j, lee.c);
            } else {
                t().d(j);
            }
        }
    }

    @Override // defpackage.ol
    public final ibe i() {
        return new dt(this.X, this.Y, this.x0, this.y0, this.z0, this.A0, this.B0, this.C0, this.w0, this.D0);
    }
}
