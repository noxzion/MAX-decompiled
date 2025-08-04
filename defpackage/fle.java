package defpackage;

import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousSocketChannel;

/* loaded from: classes2.dex */
public final class fle {
    public final int a;
    public volatile boolean b;
    public final t97 d;
    public final t97 e;
    public cle g;
    public AsynchronousSocketChannel h;
    public final r7e i;
    public final r7e j;
    public final tc9 c = uc9.a();
    public final String f = fle.class.getName();

    public fle(r7e r7eVar, t97 t97Var, int i) {
        this.a = i;
        this.d = r7eVar;
        this.e = t97Var;
        this.i = new r7e(new nya(t97Var, 26, this));
        this.j = new r7e(new r9c(10, t97Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.dle
            if (r0 == 0) goto L13
            r0 = r5
            dle r0 = (defpackage.dle) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            dle r0 = new dle
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            fle r4 = r0.o
            defpackage.wx3.H(r5)     // Catch: java.lang.Throwable -> L29
            goto L45
        L29:
            r5 = move-exception
            goto L69
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            defpackage.wx3.H(r5)
            cle r5 = r4.g     // Catch: java.lang.Throwable -> L29
            if (r5 == 0) goto L45
            r0.o = r4     // Catch: java.lang.Throwable -> L29
            r0.Z = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r5 = r5.e(r0)     // Catch: java.lang.Throwable -> L29
            if (r5 != r1) goto L45
            return r1
        L45:
            r5 = 0
            r4.b = r5     // Catch: java.lang.Throwable -> L29
            t97 r5 = r4.e
            java.lang.Object r5 = r5.getValue()
            xr0 r5 = (defpackage.xr0) r5
            java.nio.ByteBuffer r0 = r4.c()
            r5.b(r0)
            t97 r5 = r4.e
            java.lang.Object r5 = r5.getValue()
            xr0 r5 = (defpackage.xr0) r5
            java.nio.ByteBuffer r4 = r4.d()
            r5.b(r4)
            jue r4 = defpackage.jue.a
            return r4
        L69:
            t97 r0 = r4.e
            java.lang.Object r0 = r0.getValue()
            xr0 r0 = (defpackage.xr0) r0
            java.nio.ByteBuffer r1 = r4.c()
            r0.b(r1)
            t97 r0 = r4.e
            java.lang.Object r0 = r0.getValue()
            xr0 r0 = (defpackage.xr0) r0
            java.nio.ByteBuffer r4 = r4.d()
            r0.b(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fle.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f5 A[Catch: all -> 0x0171, TRY_LEAVE, TryCatch #2 {all -> 0x0171, blocks: (B:44:0x00ed, B:46:0x00f5, B:75:0x0173, B:76:0x017c), top: B:92:0x00ed }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0131 A[Catch: all -> 0x0140, Exception -> 0x0143, TRY_LEAVE, TryCatch #5 {Exception -> 0x0143, blocks: (B:53:0x0125, B:55:0x0131, B:62:0x0145, B:63:0x014e), top: B:89:0x0125, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0145 A[Catch: all -> 0x0140, Exception -> 0x0143, TRY_ENTER, TryCatch #5 {Exception -> 0x0143, blocks: (B:53:0x0125, B:55:0x0131, B:62:0x0145, B:63:0x014e), top: B:89:0x0125, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0173 A[Catch: all -> 0x0171, TRY_ENTER, TryCatch #2 {all -> 0x0171, blocks: (B:44:0x00ed, B:46:0x00f5, B:75:0x0173, B:76:0x017c), top: B:92:0x00ed }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018b A[Catch: all -> 0x018e, TRY_LEAVE, TryCatch #7 {all -> 0x018e, blocks: (B:80:0x0187, B:82:0x018b), top: B:98:0x0187 }] */
    /* JADX WARN: Type inference failed for: r1v14, types: [cle] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, tc9] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2, types: [ele, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.lang.String r18, kotlin.coroutines.Continuation r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fle.b(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ByteBuffer c() {
        return (ByteBuffer) this.i.getValue();
    }

    public final ByteBuffer d() {
        return (ByteBuffer) this.j.getValue();
    }

    public final Object e(ByteBuffer byteBuffer, er3 er3Var) {
        cle cleVar = this.g;
        if (cleVar != null) {
            return cleVar.n(new mu0(byteBuffer), er3Var);
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }
}
