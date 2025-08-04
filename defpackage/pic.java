package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class pic extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pj5 Z;
    public final /* synthetic */ qt9 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pic(ck5 ck5Var, at9 at9Var, Continuation continuation) {
        super(2, continuation);
        this.Z = ck5Var;
        this.w0 = at9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((pic) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pic picVar = new pic((ck5) this.Z, (at9) this.w0, continuation);
        picVar.Y = obj;
        return picVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r8) {
        /*
            r7 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r7.X
            r2 = 1
            qt9 r3 = r7.w0
            if (r1 == 0) goto L1d
            if (r1 != r2) goto L15
            java.lang.Object r7 = r7.Y
            ou3 r7 = (defpackage.ou3) r7
            defpackage.wx3.H(r8)     // Catch: java.lang.Throwable -> L13
            goto L39
        L13:
            r8 = move-exception
            goto L44
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1d:
            defpackage.wx3.H(r8)
            java.lang.Object r8 = r7.Y
            ou3 r8 = (defpackage.ou3) r8
            pj5 r1 = r7.Z     // Catch: java.lang.Throwable -> L40
            bw r4 = new bw     // Catch: java.lang.Throwable -> L40
            r5 = 11
            r4.<init>(r5, r3)     // Catch: java.lang.Throwable -> L40
            r7.Y = r8     // Catch: java.lang.Throwable -> L40
            r7.X = r2     // Catch: java.lang.Throwable -> L40
            java.lang.Object r7 = r1.c(r4, r7)     // Catch: java.lang.Throwable -> L40
            if (r7 != r0) goto L38
            return r0
        L38:
            r7 = r8
        L39:
            r8 = r3
            at9 r8 = (defpackage.at9) r8     // Catch: java.lang.Throwable -> L13
            r8.b()     // Catch: java.lang.Throwable -> L13
            goto L5d
        L40:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L44:
            boolean r0 = r8 instanceof java.util.concurrent.CancellationException
            if (r0 != 0) goto L58
            at9 r3 = (defpackage.at9) r3
            boolean r0 = r3.e(r8)
            if (r0 != 0) goto L5d
            hu3 r7 = r7.getCoroutineContext()
            defpackage.x87.g0(r7, r8)
            goto L5d
        L58:
            at9 r3 = (defpackage.at9) r3
            r3.b()
        L5d:
            jue r7 = defpackage.jue.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pic.o(java.lang.Object):java.lang.Object");
    }
}
