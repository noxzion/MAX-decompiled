package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ok8 extends l5e implements i26 {
    public Object X;
    public int Y;
    public final /* synthetic */ pk8 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok8(pk8 pk8Var, Continuation continuation) {
        super(2, continuation);
        this.Z = pk8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ok8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ok8(this.Z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r9) {
        /*
            r8 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r8.Y
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            pk8 r6 = r8.Z
            if (r1 == 0) goto L38
            if (r1 == r5) goto L34
            if (r1 == r4) goto L2c
            if (r1 == r3) goto L24
            if (r1 != r2) goto L1c
            java.lang.Object r8 = r8.X
            java.util.Collection r8 = (java.util.Collection) r8
            defpackage.wx3.H(r9)
            goto L76
        L1c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L24:
            java.lang.Object r1 = r8.X
            java.util.Collection r1 = (java.util.Collection) r1
            defpackage.wx3.H(r9)
            goto L66
        L2c:
            java.lang.Object r1 = r8.X
            dyc r1 = (defpackage.dyc) r1
            defpackage.wx3.H(r9)
            goto L52
        L34:
            defpackage.wx3.H(r9)
            goto L44
        L38:
            defpackage.wx3.H(r9)
            r8.Y = r5
            java.lang.Object r9 = defpackage.pk8.a(r6, r8)
            if (r9 != r0) goto L44
            return r0
        L44:
            r1 = r9
            dyc r1 = (defpackage.dyc) r1
            r8.X = r1
            r8.Y = r4
            java.io.Serializable r9 = defpackage.pk8.b(r6, r8)
            if (r9 != r0) goto L52
            return r0
        L52:
            java.util.Collection r9 = (java.util.Collection) r9
            java.util.List r1 = defpackage.myc.U(r1)
            r8.X = r9
            r8.Y = r3
            java.lang.Object r1 = defpackage.lp.c(r1, r8)
            if (r1 != r0) goto L63
            return r0
        L63:
            r7 = r1
            r1 = r9
            r9 = r7
        L66:
            java.util.Collection r9 = (java.util.Collection) r9
            r8.X = r9
            r8.Y = r2
            java.lang.Object r8 = defpackage.lp.c(r1, r8)
            if (r8 != r0) goto L73
            return r0
        L73:
            r7 = r9
            r9 = r8
            r8 = r7
        L76:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r8 = defpackage.o23.i0(r8, r9)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>(r8)
            t97 r8 = r6.c
            java.lang.Object r8 = r8.getValue()
            kn3 r8 = (defpackage.kn3) r8
            xz6 r0 = new xz6
            r1 = 15
            r0.<init>(r1)
            r8.c(r9, r0)
            zb9 r8 = new zb9
            int r0 = r9.size()
            r8.<init>(r0)
            nu r0 = new nu
            r1 = 2
            r0.<init>(r8, r1)
            eq5 r8 = new eq5
            r1 = 1
            r8.<init>(r1, r0)
            r9.removeIf(r8)
            r8 = 0
            grd r0 = r6.j
            r0.m(r8, r9)
            java.util.concurrent.atomic.AtomicBoolean r8 = r6.g
            r9 = 0
            r8.set(r9)
            jue r8 = defpackage.jue.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ok8.o(java.lang.Object):java.lang.Object");
    }
}
