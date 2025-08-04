package defpackage;

import android.content.Context;
import android.os.Build;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class n98 extends taf {
    public final t0c A0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final q46 b;
    public final qvc c;
    public final f56 o;
    public final t97 w0;
    public final pna x0;
    public final pna y0;
    public final l05 z0;

    public n98(q46 q46Var, qvc qvcVar, f56 f56Var) {
        a98 a98Var = a98.a;
        r7e r7eVarD = a98Var.getAccessor().d(pae.class);
        r7e r7eVarD2 = a98Var.getAccessor().d(bf5.class);
        r7e r7eVarD3 = a98Var.getAccessor().d(xzc.class);
        r7e r7eVarD4 = a98Var.getAccessor().d(Context.class);
        this.b = q46Var;
        this.c = qvcVar;
        this.o = f56Var;
        this.X = r7eVarD;
        this.Y = r7eVarD2;
        this.Z = r7eVarD3;
        this.w0 = r7eVarD4;
        String[] strArr = qna.m;
        pna pnaVar = new pna(strArr);
        this.x0 = pnaVar;
        pna pnaVar2 = new pna(Build.VERSION.SDK_INT >= 34 ? new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED"} : strArr);
        this.y0 = pnaVar2;
        this.z0 = new l05(0);
        int i = 3;
        Continuation continuation = null;
        this.A0 = ez3.d0(new ik5(new bc(new v11(new v11(pnaVar, pnaVar2, new c08(i, continuation, 2), 4), qvcVar.Z, new ah1(i, continuation, 3), 4), 28, this), 2), this.a, ucd.a, new aq3(new hge(q46Var.w0 ? r6a.b : r6a.a)));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object q(defpackage.n98 r5, java.io.File r6, android.net.Uri r7, kotlin.coroutines.Continuation r8) {
        /*
            r5.getClass()
            boolean r0 = r8 instanceof defpackage.k98
            if (r0 == 0) goto L16
            r0 = r8
            k98 r0 = (defpackage.k98) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.Z = r1
            goto L1b
        L16:
            k98 r0 = new k98
            r0.<init>(r5, r8)
        L1b:
            java.lang.Object r8 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            jue r3 = defpackage.jue.a
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            n98 r5 = r0.o
            defpackage.wx3.H(r8)     // Catch: java.lang.Throwable -> L2e
            goto L62
        L2e:
            r6 = move-exception
            goto L64
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            defpackage.wx3.H(r8)
            boolean r8 = r6.exists()     // Catch: java.lang.Throwable -> L2e
            if (r8 != 0) goto L62
            if (r7 == 0) goto L62
            t97 r8 = r5.w0     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r8 = r8.getValue()     // Catch: java.lang.Throwable -> L2e
            android.content.Context r8 = (android.content.Context) r8     // Catch: java.lang.Throwable -> L2e
            android.content.ContentResolver r8 = r8.getContentResolver()     // Catch: java.lang.Throwable -> L2e
            java.io.InputStream r7 = r8.openInputStream(r7)     // Catch: java.lang.Throwable -> L2e
            if (r7 == 0) goto L62
            zl3 r8 = defpackage.zl3.c     // Catch: java.lang.Throwable -> L2e
            r0.o = r5     // Catch: java.lang.Throwable -> L2e
            r0.Z = r4     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r6 = r8.h(r6, r7, r0)     // Catch: java.lang.Throwable -> L2e
            if (r6 != r1) goto L62
            goto L7d
        L62:
            r7 = r3
            goto L69
        L64:
            kcc r7 = new kcc
            r7.<init>(r6)
        L69:
            java.lang.Throwable r6 = defpackage.mcc.a(r7)
            if (r6 == 0) goto L7c
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getName()
            java.lang.String r7 = "failed to copy picked image"
            defpackage.udd.s(r5, r7, r6)
        L7c:
            r1 = r3
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n98.q(n98, java.io.File, android.net.Uri, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
