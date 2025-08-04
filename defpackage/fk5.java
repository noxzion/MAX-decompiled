package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fk5 extends l5e implements i26 {
    public l7c X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ int w0;
    public final /* synthetic */ pj5 x0;
    public final /* synthetic */ u16 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk5(int i, ck5 ck5Var, gw2 gw2Var, Continuation continuation) {
        super(2, continuation);
        this.w0 = i;
        this.x0 = ck5Var;
        this.y0 = gw2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fk5) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        fk5 fk5Var = new fk5(this.w0, (ck5) this.x0, (gw2) this.y0, continuation);
        fk5Var.Z = obj;
        return fk5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006a  */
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            defpackage.wx3.H(r9)
            goto L5f
        L10:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L18:
            l7c r1 = r8.X
            java.lang.Object r3 = r8.Z
            rj5 r3 = (defpackage.rj5) r3
            defpackage.wx3.H(r9)     // Catch: java.util.concurrent.CancellationException -> L22
            goto L4b
        L22:
            r9 = move-exception
            goto L64
        L24:
            defpackage.wx3.H(r9)
            java.lang.Object r9 = r8.Z
            rj5 r9 = (defpackage.rj5) r9
            int r1 = r8.w0
            if (r1 <= 0) goto L70
            l7c r4 = new l7c
            r4.<init>()
            pj5 r5 = r8.x0     // Catch: java.util.concurrent.CancellationException -> L62
            ek5 r6 = new ek5     // Catch: java.util.concurrent.CancellationException -> L62
            r7 = 0
            r6.<init>(r4, r1, r9, r7)     // Catch: java.util.concurrent.CancellationException -> L62
            r8.Z = r9     // Catch: java.util.concurrent.CancellationException -> L62
            r8.X = r4     // Catch: java.util.concurrent.CancellationException -> L62
            r8.Y = r3     // Catch: java.util.concurrent.CancellationException -> L62
            java.lang.Object r1 = r5.c(r6, r8)     // Catch: java.util.concurrent.CancellationException -> L62
            if (r1 != r0) goto L49
            return r0
        L49:
            r3 = r9
            r1 = r4
        L4b:
            java.lang.Object r9 = r1.a
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            if (r9 == 0) goto L5f
            r1 = 0
            r8.Z = r1
            r8.X = r1
            r8.Y = r2
            java.lang.Object r8 = r3.a(r9, r8)
            if (r8 != r0) goto L5f
            return r0
        L5f:
            jue r8 = defpackage.jue.a
            return r8
        L62:
            r9 = move-exception
            r1 = r4
        L64:
            java.lang.Object r0 = r1.a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L6f
            u16 r8 = r8.y0
            r8.invoke(r0)
        L6f:
            throw r9
        L70:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Chunk size must be greater than 0"
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fk5.o(java.lang.Object):java.lang.Object");
    }
}
