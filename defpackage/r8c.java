package defpackage;

import android.net.Uri;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r8c implements xy5 {
    public final fr6 a;
    public final String b = r8c.class.getName();
    public uy5 c = uy5.d;
    public g0 d;
    public g0 e;

    public r8c(fr6 fr6Var) {
        this.a = fr6Var;
    }

    @Override // defpackage.xy5
    public final uy5 c() {
        return this.c;
    }

    @Override // defpackage.xy5
    public final boolean d() {
        v2f v2fVar = this.c.a;
        return (v2fVar != null ? v2fVar.b() : null) != null;
    }

    @Override // defpackage.xy5
    public final Object e(long j, Continuation continuation) {
        g0 g0Var = this.e;
        if (g0Var != null) {
            g0Var.a();
        }
        this.e = null;
        v2f v2fVar = this.c.a;
        xx xxVarB = v2fVar != null ? v2fVar.b() : null;
        if (v2fVar == null || xxVarB == null) {
            udd.s(this.b, "Video collage is null", null);
            return null;
        }
        zv1 zv1Var = new zv1(1, urd.y(continuation));
        zv1Var.n();
        ur6 ur6VarD = ur6.d(Uri.parse((String) xxVarB.Y));
        ur6VarD.p = vl4.c;
        ur6VarD.l = new fz5(v2fVar, j);
        g0 g0VarA = this.a.a(ur6VarD.a(), null);
        this.e = g0VarA;
        g0VarA.m(new vq6(zv1Var, g0VarA, this), xn1.a);
        return zv1Var.m();
    }

    @Override // defpackage.xy5
    public final void prepare() throws NumberFormatException {
        v2f v2fVar = this.c.a;
        String str = this.b;
        if (v2fVar == null) {
            udd.s(str, "You should call init before prepare!", null);
            return;
        }
        xx xxVarB = v2fVar.b();
        if (xxVarB == null) {
            udd.s(str, "Video collage is null", null);
            return;
        }
        ur6 ur6VarD = ur6.d(Uri.parse((String) xxVarB.Y));
        ur6VarD.p = vl4.c;
        g0 g0Var = this.d;
        if (g0Var != null) {
            g0Var.a();
        }
        this.d = null;
        this.d = this.a.f(ur6VarD.a(), null);
    }
}
