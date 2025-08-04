package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class do5 extends an5 {
    public final Object b;
    public final j26 c;

    public do5(Object obj, ice iceVar) {
        this.b = obj;
        this.c = iceVar;
    }

    @Override // defpackage.an5
    public final void g(b1e b1eVar) {
        try {
            Object objMo45apply = this.c.mo45apply(this.b);
            Objects.requireNonNull(objMo45apply, "The mapper returned a null Publisher");
            bjb bjbVar = (bjb) objMo45apply;
            if (!(bjbVar instanceof q3e)) {
                ((an5) bjbVar).f(b1eVar);
                return;
            }
            try {
                Object obj = ((q3e) bjbVar).get();
                if (obj == null) {
                    vw4.a(b1eVar);
                } else {
                    b1eVar.e(new clc(b1eVar, obj));
                }
            } catch (Throwable th) {
                ek8.a0(th);
                vw4.b(th, b1eVar);
            }
        } catch (Throwable th2) {
            ek8.a0(th2);
            vw4.b(th2, b1eVar);
        }
    }
}
