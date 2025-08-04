package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class m65 extends taf {
    public qod X;
    public final t97 b;
    public final t97 c;
    public final l05 o;

    public m65() {
        e65 e65Var = e65.a;
        r7e r7eVarD = e65Var.getAccessor().d(sce.class);
        r7e r7eVarD2 = e65Var.getAccessor().d(pae.class);
        this.b = r7eVarD;
        this.c = r7eVarD2;
        this.o = new l05(0);
    }

    @Override // defpackage.taf
    public final void p() {
        qod qodVar = this.X;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        this.X = null;
    }
}
