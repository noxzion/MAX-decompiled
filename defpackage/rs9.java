package defpackage;

import java.util.Collection;

/* loaded from: classes.dex */
public final class rs9 extends dhd implements f36 {
    public final /* synthetic */ int a;
    public final nv9 b;
    public final Object c;

    public rs9(nv9 nv9Var) {
        this.a = 1;
        this.b = nv9Var;
        this.c = new y26();
    }

    @Override // defpackage.f36
    public final ms9 c() {
        switch (this.a) {
            case 0:
                return new ps9(this.b, (v1b) this.c, 0);
            default:
                return new ov9(this.b, (y26) this.c, 2);
        }
    }

    @Override // defpackage.dhd
    public final void l(zhd zhdVar) {
        nv9 nv9Var = this.b;
        Object obj = this.c;
        switch (this.a) {
            case 0:
                nv9Var.a(new qs9(zhdVar, (v1b) obj));
                break;
            default:
                try {
                    Object obj2 = ((y26) obj).get();
                    h15 h15Var = i15.a;
                    nv9Var.a(new i73(zhdVar, 5, (Collection) obj2));
                    break;
                } catch (Throwable th) {
                    ek8.a0(th);
                    cw4.c(th, zhdVar);
                    return;
                }
        }
    }

    public rs9(nv9 nv9Var, v1b v1bVar) {
        this.a = 0;
        this.b = nv9Var;
        this.c = v1bVar;
    }
}
