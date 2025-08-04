package defpackage;

import java.util.concurrent.Callable;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vu3 extends l5e implements i26 {
    public os0 X;
    public int Y;
    public final /* synthetic */ aec Z;
    public final /* synthetic */ wu3 w0;
    public final /* synthetic */ i02 x0;
    public final /* synthetic */ Callable y0;
    public final /* synthetic */ i02 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu3(aec aecVar, wu3 wu3Var, us0 us0Var, Callable callable, us0 us0Var2, Continuation continuation) {
        super(2, continuation);
        this.Z = aecVar;
        this.w0 = wu3Var;
        this.x0 = us0Var;
        this.y0 = callable;
        this.z0 = us0Var2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vu3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vu3(this.Z, this.w0, (us0) this.x0, this.y0, (us0) this.z0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0012, B:18:0x0035, B:22:0x0043, B:24:0x004b, B:14:0x0023, B:17:0x002f), top: B:31:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x005e -> B:8:0x0015). Please report as a decompilation issue!!! */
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
            wu3 r4 = r8.w0
            aec r5 = r8.Z
            if (r1 == 0) goto L27
            if (r1 == r3) goto L21
            if (r1 != r2) goto L19
            os0 r1 = r8.X
            defpackage.wx3.H(r9)     // Catch: java.lang.Throwable -> L17
        L15:
            r9 = r1
            goto L35
        L17:
            r8 = move-exception
            goto L69
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L21:
            os0 r1 = r8.X
            defpackage.wx3.H(r9)     // Catch: java.lang.Throwable -> L17
            goto L43
        L27:
            defpackage.wx3.H(r9)
            q07 r9 = r5.e
            r9.a(r4)
            i02 r9 = r8.x0     // Catch: java.lang.Throwable -> L17
            os0 r9 = r9.iterator()     // Catch: java.lang.Throwable -> L17
        L35:
            r8.X = r9     // Catch: java.lang.Throwable -> L17
            r8.Y = r3     // Catch: java.lang.Throwable -> L17
            java.lang.Object r1 = r9.b(r8)     // Catch: java.lang.Throwable -> L17
            if (r1 != r0) goto L40
            return r0
        L40:
            r7 = r1
            r1 = r9
            r9 = r7
        L43:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L17
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L17
            if (r9 == 0) goto L61
            r1.c()     // Catch: java.lang.Throwable -> L17
            java.util.concurrent.Callable r9 = r8.y0     // Catch: java.lang.Throwable -> L17
            java.lang.Object r9 = r9.call()     // Catch: java.lang.Throwable -> L17
            i02 r6 = r8.z0     // Catch: java.lang.Throwable -> L17
            r8.X = r1     // Catch: java.lang.Throwable -> L17
            r8.Y = r2     // Catch: java.lang.Throwable -> L17
            java.lang.Object r9 = r6.o(r9, r8)     // Catch: java.lang.Throwable -> L17
            if (r9 != r0) goto L15
            return r0
        L61:
            q07 r8 = r5.e
            r8.c(r4)
            jue r8 = defpackage.jue.a
            return r8
        L69:
            q07 r9 = r5.e
            r9.c(r4)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu3.o(java.lang.Object):java.lang.Object");
    }
}
