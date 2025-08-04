package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class rn5 extends p0 {
    public final j26 c;
    public final int o;

    public rn5(dx7 dx7Var, dd9 dd9Var, int i) {
        super(dx7Var);
        this.c = dd9Var;
        this.o = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.an5
    public final void g(b1e b1eVar) {
        an5 an5Var = this.b;
        boolean z = an5Var instanceof q3e;
        j26 j26Var = this.c;
        if (!z) {
            an5Var.d(new qn5(b1eVar, j26Var, this.o));
            return;
        }
        try {
            Object obj = ((q3e) an5Var).get();
            if (obj == null) {
                vw4.a(b1eVar);
                return;
            }
            try {
                Iterator it = ((Iterable) j26Var.mo45apply(obj)).iterator();
                try {
                    if (it.hasNext()) {
                        b1eVar.e(new tn5(b1eVar, it));
                    } else {
                        vw4.a(b1eVar);
                    }
                } catch (Throwable th) {
                    ek8.a0(th);
                    vw4.b(th, b1eVar);
                }
            } catch (Throwable th2) {
                ek8.a0(th2);
                vw4.b(th2, b1eVar);
            }
        } catch (Throwable th3) {
            ek8.a0(th3);
            vw4.b(th3, b1eVar);
        }
    }
}
