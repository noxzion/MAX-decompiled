package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qvc extends taf {
    public final grd Y;
    public final t0c Z;
    public final gl7 b;
    public final evc c;
    public final t0c w0;
    public final l05 o = new l05(0);
    public final l05 X = new l05(0);

    public qvc(gl7 gl7Var, evc evcVar) {
        this.b = gl7Var;
        this.c = evcVar;
        djc djcVar = new djc(new pvc(new mvc(((bv6) gl7Var).A0, this, 0), null, this));
        grd grdVarA = hrd.a(null);
        this.Y = grdVarA;
        t0c t0cVar = new t0c(grdVarA);
        this.Z = t0cVar;
        mvc mvcVar = new mvc(new v11(djcVar, t0cVar, new wua(3, (Continuation) null, 12), 4), this, 1);
        hw4 hw4Var = hw4.a;
        this.w0 = ez3.d0(mvcVar, this.a, ucd.a, hw4Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object q(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.jvc
            if (r0 == 0) goto L13
            r0 = r5
            jvc r0 = (defpackage.jvc) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            jvc r0 = new jvc
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.wx3.H(r5)
            goto L44
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            defpackage.wx3.H(r5)
            r0.Y = r3
            gl7 r4 = r4.b
            r4.getClass()
            bv6 r4 = (defpackage.bv6) r4
            bc r4 = r4.A0
            java.lang.Object r5 = defpackage.ez3.D(r4, r0)
            if (r5 != r1) goto L44
            return r1
        L44:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r4 = r5 instanceof java.util.Collection
            r0 = 0
            if (r4 == 0) goto L56
            r4 = r5
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L56
        L54:
            r3 = r0
            goto L6a
        L56:
            java.util.Iterator r4 = r5.iterator()
        L5a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L54
            java.lang.Object r5 = r4.next()
            o46 r5 = (defpackage.o46) r5
            int r5 = r5.b
            if (r5 <= 0) goto L5a
        L6a:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qvc.q(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
