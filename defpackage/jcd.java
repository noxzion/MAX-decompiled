package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jcd extends q3 {
    public long a;
    public zv1 b;

    @Override // defpackage.q3
    public final boolean a(p3 p3Var) {
        hcd hcdVar = (hcd) p3Var;
        if (this.a >= 0) {
            return false;
        }
        long j = hcdVar.x0;
        if (j < hcdVar.y0) {
            hcdVar.y0 = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.q3
    public final Continuation[] b(p3 p3Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((hcd) p3Var).x(j);
    }
}
