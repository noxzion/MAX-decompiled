package defpackage;

import java.util.UUID;

/* loaded from: classes.dex */
public final class adf extends mw5 {
    public final String b;
    public int c;

    public adf(fu1 fu1Var) {
        super(fu1Var);
        this.b = "virtual-" + fu1Var.d() + "-" + UUID.randomUUID().toString();
    }

    @Override // defpackage.mw5, defpackage.fu1
    public final int b() {
        return l(0);
    }

    @Override // defpackage.mw5, defpackage.fu1
    public final String d() {
        return this.b;
    }

    @Override // defpackage.mw5, defpackage.fu1
    public final int l(int i) {
        return hqe.i(this.a.l(i) - this.c);
    }
}
