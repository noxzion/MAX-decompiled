package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class t43 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ a53 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t43(a53 a53Var, Continuation continuation) {
        super(2, continuation);
        this.Z = a53Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((t43) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        t43 t43Var = new t43(this.Z, continuation);
        t43Var.Y = obj;
        return t43Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b3, code lost:
    
        r13 = r12;
        r12 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b7, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r13) {
        /*
            r12 = this;
            r0 = 0
            pu3 r1 = defpackage.pu3.a
            int r2 = r12.X
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L1f
            if (r2 != r3) goto L17
            java.lang.Object r12 = r12.Y
            ou3 r12 = (defpackage.ou3) r12
            defpackage.wx3.H(r13)     // Catch: java.lang.Throwable -> L14
            goto Laf
        L14:
            r13 = move-exception
            goto Lb9
        L17:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1f:
            defpackage.wx3.H(r13)
            java.lang.Object r13 = r12.Y
            ou3 r13 = (defpackage.ou3) r13
            k77[] r2 = defpackage.a53.m
            a53 r2 = r12.Z
            grd r5 = r2.h
            java.lang.Object r5 = r5.getValue()
            i53 r5 = (defpackage.i53) r5
            boolean r6 = r5 instanceof defpackage.d53
            if (r6 == 0) goto L39
            d53 r5 = (defpackage.d53) r5
            goto L3a
        L39:
            r5 = r4
        L3a:
            if (r5 == 0) goto L3f
            java.lang.Long r5 = r5.c
            goto L40
        L3f:
            r5 = r4
        L40:
            grd r6 = r2.h
            java.lang.Object r7 = r6.getValue()
            r8 = r7
            i53 r8 = (defpackage.i53) r8
            r8.getClass()
            boolean r9 = r8 instanceof defpackage.d53
            if (r9 == 0) goto L68
            d53 r8 = (defpackage.d53) r8
            java.util.List r9 = r8.a
            java.lang.Object r10 = defpackage.o23.f0(r9)
            boolean r10 = r10 instanceof defpackage.f53
            if (r10 != 0) goto L62
            f53 r10 = defpackage.f53.a
            java.util.ArrayList r9 = defpackage.o23.j0(r9, r10)
        L62:
            r10 = 6
            d53 r8 = defpackage.d53.a(r8, r9, r10)
            goto L73
        L68:
            d53 r8 = new d53
            f53 r9 = defpackage.f53.a
            java.util.List r9 = java.util.Collections.singletonList(r9)
            r8.<init>(r4, r9, r0)
        L73:
            boolean r6 = r6.b(r7, r8)
            if (r6 == 0) goto L40
            t97 r6 = r2.d     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Throwable -> Lb7
            pk r6 = (defpackage.pk) r6     // Catch: java.lang.Throwable -> Lb7
            pn2 r7 = new pn2     // Catch: java.lang.Throwable -> Lb7
            long[] r2 = r2.g     // Catch: java.lang.Throwable -> Lb7
            r7.<init>(r4, r0)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r0 = "userIds"
            r7.i(r0, r2)     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r0 = "count"
            r2 = 50
            r7.g(r2, r0)     // Catch: java.lang.Throwable -> Lb7
            if (r5 == 0) goto L9f
            java.lang.Object r0 = r7.b     // Catch: java.lang.Throwable -> Lb7
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r2 = "marker"
            r0.put(r2, r5)     // Catch: java.lang.Throwable -> Lb7
        L9f:
            r12.Y = r13     // Catch: java.lang.Throwable -> Lb7
            r12.X = r3     // Catch: java.lang.Throwable -> Lb7
            gy9 r6 = (defpackage.gy9) r6     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r12 = r6.K(r7, r12)     // Catch: java.lang.Throwable -> Lb7
            if (r12 != r1) goto Lac
            return r1
        Lac:
            r11 = r13
            r13 = r12
            r12 = r11
        Laf:
            qn2 r13 = (defpackage.qn2) r13     // Catch: java.lang.Throwable -> L14
            r4 = r13
            goto Lca
        Lb3:
            r11 = r13
            r13 = r12
            r12 = r11
            goto Lb9
        Lb7:
            r12 = move-exception
            goto Lb3
        Lb9:
            boolean r0 = r13 instanceof java.util.concurrent.CancellationException
            if (r0 != 0) goto Lca
            java.lang.Class r12 = r12.getClass()
            java.lang.String r12 = r12.getName()
            java.lang.String r0 = "request error!"
            defpackage.udd.s(r12, r0, r13)
        Lca:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t43.o(java.lang.Object):java.lang.Object");
    }
}
