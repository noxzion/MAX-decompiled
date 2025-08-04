package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class d57 extends l5e implements i26 {
    public os0 X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ e57 w0;
    public final /* synthetic */ i26 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d57(e57 e57Var, jjf jjfVar, Continuation continuation) {
        super(2, continuation);
        this.w0 = e57Var;
        this.x0 = jjfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((d57) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        d57 d57Var = new d57(this.w0, (jjf) this.x0, continuation);
        d57Var.Z = obj;
        return d57Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0056 A[Catch: all -> 0x0067, TRY_LEAVE, TryCatch #0 {all -> 0x0067, blocks: (B:7:0x0012, B:17:0x003e, B:21:0x004e, B:23:0x0056, B:12:0x0025, B:15:0x0032), top: B:29:0x0006 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0064 -> B:8:0x0015). Please report as a decompilation issue!!! */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r7) {
        /*
            r6 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r6.Y
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L29
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            os0 r1 = r6.X
            java.lang.Object r4 = r6.Z
            i26 r4 = (defpackage.i26) r4
            defpackage.wx3.H(r7)     // Catch: java.lang.Throwable -> L67
        L15:
            r7 = r4
            goto L3e
        L17:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1f:
            os0 r1 = r6.X
            java.lang.Object r4 = r6.Z
            i26 r4 = (defpackage.i26) r4
            defpackage.wx3.H(r7)     // Catch: java.lang.Throwable -> L67
            goto L4e
        L29:
            defpackage.wx3.H(r7)
            java.lang.Object r7 = r6.Z
            ou3 r7 = (defpackage.ou3) r7
            e57 r7 = r6.w0
            us0 r7 = r7.a     // Catch: java.lang.Throwable -> L67
            r7.getClass()     // Catch: java.lang.Throwable -> L67
            os0 r1 = new os0     // Catch: java.lang.Throwable -> L67
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L67
            i26 r7 = r6.x0
        L3e:
            r6.Z = r7     // Catch: java.lang.Throwable -> L67
            r6.X = r1     // Catch: java.lang.Throwable -> L67
            r6.Y = r3     // Catch: java.lang.Throwable -> L67
            java.lang.Object r4 = r1.b(r6)     // Catch: java.lang.Throwable -> L67
            if (r4 != r0) goto L4b
            return r0
        L4b:
            r5 = r4
            r4 = r7
            r7 = r5
        L4e:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L67
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L67
            if (r7 == 0) goto L67
            java.lang.Object r7 = r1.c()     // Catch: java.lang.Throwable -> L67
            r6.Z = r4     // Catch: java.lang.Throwable -> L67
            r6.X = r1     // Catch: java.lang.Throwable -> L67
            r6.Y = r2     // Catch: java.lang.Throwable -> L67
            java.lang.Object r7 = r4.invoke(r7, r6)     // Catch: java.lang.Throwable -> L67
            if (r7 != r0) goto L15
            return r0
        L67:
            jue r6 = defpackage.jue.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d57.o(java.lang.Object):java.lang.Object");
    }
}
