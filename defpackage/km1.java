package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class km1 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;

    public km1(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = t97Var3;
        this.b = t97Var2;
        this.c = t97Var;
        this.d = t97Var4;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(long r5, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof defpackage.jm1
            if (r0 == 0) goto L13
            r0 = r7
            jm1 r0 = (defpackage.jm1) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            jm1 r0 = new jm1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.wx3.H(r7)
            goto L43
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            defpackage.wx3.H(r7)
            t97 r4 = r4.b
            java.lang.Object r4 = r4.getValue()
            ap3 r4 = (defpackage.ap3) r4
            r0.Y = r3
            java.lang.Comparable r7 = r4.b(r5, r0)
            if (r7 != r1) goto L43
            return r1
        L43:
            tf3 r7 = (defpackage.tf3) r7
            if (r7 == 0) goto L4b
            boolean r3 = r7.w()
        L4b:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km1.a(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object b(Set set, Continuation continuation) {
        boolean zIsEmpty = set.isEmpty();
        jue jueVar = jue.a;
        if (zIsEmpty) {
            return jueVar;
        }
        r59 r59Var = (r59) this.d.getValue();
        zb9 zb9VarV = lp.V(set);
        int i = zp4.o;
        Object objT = r59Var.t(zb9VarV, mt0.P(30, eq4.SECONDS), continuation);
        return objT == pu3.a ? objT : jueVar;
    }
}
