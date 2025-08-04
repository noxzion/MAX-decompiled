package defpackage;

import java.io.File;

/* loaded from: classes2.dex */
public final class zl6 extends ms9 {
    public static final /* synthetic */ int o = 0;
    public final t97 a;
    public final File b;
    public final qmc c;

    public zl6(r7e r7eVar, File file, qmc qmcVar) {
        this.a = r7eVar;
        this.b = file;
        this.c = qmcVar;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        omc omcVarA = this.c.a();
        yl6 yl6Var = new yl6(bw9Var, (r7e) this.a, this.b, omcVarA);
        bw9Var.d(yl6Var);
        if (yl6Var.Y.get()) {
            return;
        }
        ((em6) yl6Var.a.getValue()).b(yl6Var.b, yl6Var.c, yl6Var, null);
    }
}
