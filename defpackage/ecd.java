package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ecd implements aj4 {
    public final hcd a;
    public final long b;
    public final Object c;
    public final Continuation o;

    public ecd(hcd hcdVar, long j, Object obj, zv1 zv1Var) {
        this.a = hcdVar;
        this.b = j;
        this.c = obj;
        this.o = zv1Var;
    }

    @Override // defpackage.aj4
    public final void dispose() {
        hcd hcdVar = this.a;
        synchronized (hcdVar) {
            if (this.b < hcdVar.r()) {
                return;
            }
            Object[] objArr = hcdVar.w0;
            if (icd.c(objArr, this.b) != this) {
                return;
            }
            icd.d(objArr, this.b, icd.a);
            hcdVar.m();
        }
    }
}
