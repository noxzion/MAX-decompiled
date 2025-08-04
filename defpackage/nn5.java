package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class nn5 extends p0 {
    public final int X;
    public final int Y;
    public final j26 c;
    public final boolean o;

    public nn5(an5 an5Var, ice iceVar, int i, int i2) {
        super(an5Var);
        this.c = iceVar;
        this.o = false;
        this.X = i;
        this.Y = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.an5
    public final void g(b1e b1eVar) {
        an5 an5Var = this.b;
        boolean z = an5Var instanceof q3e;
        j26 j26Var = this.c;
        if (!z) {
            an5Var.d(new mn5(b1eVar, j26Var, this.o, this.X, this.Y));
            return;
        }
        try {
            Object obj = ((q3e) an5Var).get();
            if (obj == null) {
                vw4.a(b1eVar);
                return;
            }
            try {
                Object objMo45apply = j26Var.mo45apply(obj);
                Objects.requireNonNull(objMo45apply, "The mapper returned a null Publisher");
                bjb bjbVar = (bjb) objMo45apply;
                if (!(bjbVar instanceof q3e)) {
                    ((an5) bjbVar).f(b1eVar);
                    return;
                }
                try {
                    Object obj2 = ((q3e) bjbVar).get();
                    if (obj2 == null) {
                        vw4.a(b1eVar);
                    } else {
                        b1eVar.e(new clc(b1eVar, obj2));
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
