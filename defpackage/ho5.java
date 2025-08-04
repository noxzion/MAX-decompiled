package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ho5 extends dhd implements e36 {
    public final /* synthetic */ int a;
    public final an5 b;

    public /* synthetic */ ho5(p0 p0Var, int i) {
        this.a = i;
        this.b = p0Var;
    }

    @Override // defpackage.e36
    public final an5 b() {
        switch (this.a) {
            case 0:
                return new go5(this.b, null, 0);
            default:
                return new co5(this.b, sr.a, 1);
        }
    }

    @Override // defpackage.dhd
    public final void l(zhd zhdVar) {
        an5 an5Var = this.b;
        switch (this.a) {
            case 0:
                an5Var.d(new dn5(zhdVar, null));
                break;
            default:
                try {
                    ArrayList arrayList = new ArrayList();
                    h15 h15Var = i15.a;
                    an5Var.d(new oo5(zhdVar, arrayList));
                    break;
                } catch (Throwable th) {
                    ek8.a0(th);
                    cw4.c(th, zhdVar);
                    return;
                }
        }
    }
}
