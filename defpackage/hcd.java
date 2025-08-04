package defpackage;

import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public class hcd extends p3 implements lc9, cw1, g36 {
    public int A0;
    public final int X;
    public final int Y;
    public final int Z;
    public Object[] w0;
    public long x0;
    public long y0;
    public int z0;

    public hcd(int i, int i2, int i3) {
        this.X = i;
        this.Y = i2;
        this.Z = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x0077, B:34:0x007f, B:38:0x0092, B:41:0x0099, B:42:0x009d, B:43:0x009e, B:22:0x004b), top: B:50:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v1, types: [p3] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [hcd] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [rj5] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [q3] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [jcd] */
    /* JADX WARN: Type inference failed for: r9v8, types: [jcd] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00ac -> B:16:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void n(defpackage.hcd r8, defpackage.rj5 r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof defpackage.gcd
            if (r0 == 0) goto L13
            r0 = r10
            gcd r0 = (defpackage.gcd) r0
            int r1 = r0.y0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y0 = r1
            goto L18
        L13:
            gcd r0 = new gcd
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.w0
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.y0
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L5e
            r8 = 1
            if (r2 == r8) goto L4f
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            g37 r8 = r0.Z
            jcd r9 = r0.Y
            rj5 r2 = r0.X
            hcd r5 = r0.o
            defpackage.wx3.H(r10)     // Catch: java.lang.Throwable -> L38
        L34:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L74
        L38:
            r8 = move-exception
            goto Lb2
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            g37 r8 = r0.Z
            jcd r9 = r0.Y
            rj5 r2 = r0.X
            hcd r5 = r0.o
            defpackage.wx3.H(r10)     // Catch: java.lang.Throwable -> L38
            goto L77
        L4f:
            jcd r9 = r0.Y
            rj5 r8 = r0.X
            hcd r2 = r0.o
            defpackage.wx3.H(r10)     // Catch: java.lang.Throwable -> L5b
            r10 = r8
            r8 = r2
            goto L6a
        L5b:
            r8 = move-exception
            r5 = r2
            goto Lb2
        L5e:
            defpackage.wx3.H(r10)
            q3 r10 = r8.e()
            jcd r10 = (defpackage.jcd) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L6a:
            hu3 r2 = r0.b     // Catch: java.lang.Throwable -> Laf
            xhd r5 = defpackage.xhd.c     // Catch: java.lang.Throwable -> Laf
            fu3 r2 = r2.get(r5)     // Catch: java.lang.Throwable -> Laf
            g37 r2 = (defpackage.g37) r2     // Catch: java.lang.Throwable -> Laf
        L74:
            r5 = r8
            r8 = r2
            r2 = r10
        L77:
            java.lang.Object r10 = r5.v(r9)     // Catch: java.lang.Throwable -> L38
            kotlinx.coroutines.internal.Symbol r6 = defpackage.icd.a     // Catch: java.lang.Throwable -> L38
            if (r10 != r6) goto L90
            r0.o = r5     // Catch: java.lang.Throwable -> L38
            r0.X = r2     // Catch: java.lang.Throwable -> L38
            r0.Y = r9     // Catch: java.lang.Throwable -> L38
            r0.Z = r8     // Catch: java.lang.Throwable -> L38
            r0.y0 = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r5.l(r9, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L77
            return
        L90:
            if (r8 == 0) goto L9e
            boolean r6 = r8.isActive()     // Catch: java.lang.Throwable -> L38
            if (r6 == 0) goto L99
            goto L9e
        L99:
            java.util.concurrent.CancellationException r8 = r8.getCancellationException()     // Catch: java.lang.Throwable -> L38
            throw r8     // Catch: java.lang.Throwable -> L38
        L9e:
            r0.o = r5     // Catch: java.lang.Throwable -> L38
            r0.X = r2     // Catch: java.lang.Throwable -> L38
            r0.Y = r9     // Catch: java.lang.Throwable -> L38
            r0.Z = r8     // Catch: java.lang.Throwable -> L38
            r0.y0 = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r2.a(r10, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L34
            return
        Laf:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lb2:
            r5.k(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hcd.n(hcd, rj5, kotlin.coroutines.Continuation):void");
    }

    @Override // defpackage.lc9, defpackage.rj5
    public final Object a(Object obj, Continuation continuation) {
        Continuation[] continuationArrQ;
        ecd ecdVar;
        if (g(obj)) {
            return jue.a;
        }
        zv1 zv1Var = new zv1(1, urd.y(continuation));
        zv1Var.n();
        Continuation[] continuationArrQ2 = js.a;
        synchronized (this) {
            try {
                if (t(obj)) {
                    zv1Var.resumeWith(jue.a);
                    continuationArrQ = q(continuationArrQ2);
                    ecdVar = null;
                } else {
                    ecd ecdVar2 = new ecd(this, this.z0 + this.A0 + r(), obj, zv1Var);
                    p(ecdVar2);
                    this.A0++;
                    if (this.Y == 0) {
                        continuationArrQ2 = q(continuationArrQ2);
                    }
                    continuationArrQ = continuationArrQ2;
                    ecdVar = ecdVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ecdVar != null) {
            bm3.s(zv1Var, new ov1(2, ecdVar));
        }
        for (Continuation continuation2 : continuationArrQ) {
            if (continuation2 != null) {
                continuation2.resumeWith(jue.a);
            }
        }
        Object objM = zv1Var.m();
        pu3 pu3Var = pu3.a;
        if (objM != pu3Var) {
            objM = jue.a;
        }
        return objM == pu3Var ? objM : jue.a;
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) throws Throwable {
        n(this, rj5Var, continuation);
        return pu3.a;
    }

    @Override // defpackage.g36
    public final pj5 d(hu3 hu3Var, int i, int i2) {
        return icd.e(this, hu3Var, i, i2);
    }

    @Override // defpackage.lc9
    public final void f() {
        synchronized (this) {
            w(r() + this.z0, this.y0, r() + this.z0, r() + this.z0 + this.A0);
        }
    }

    @Override // defpackage.lc9
    public final boolean g(Object obj) {
        int i;
        boolean z;
        Continuation[] continuationArrQ = js.a;
        synchronized (this) {
            if (t(obj)) {
                continuationArrQ = q(continuationArrQ);
                z = true;
            } else {
                z = false;
            }
        }
        for (Continuation continuation : continuationArrQ) {
            if (continuation != null) {
                continuation.resumeWith(jue.a);
            }
        }
        return z;
    }

    @Override // defpackage.p3
    public final q3 h() {
        jcd jcdVar = new jcd();
        jcdVar.a = -1L;
        return jcdVar;
    }

    @Override // defpackage.p3
    public final q3[] j() {
        return new jcd[2];
    }

    public final Object l(jcd jcdVar, gcd gcdVar) {
        zv1 zv1Var = new zv1(1, urd.y(gcdVar));
        zv1Var.n();
        synchronized (this) {
            if (u(jcdVar) < 0) {
                jcdVar.b = zv1Var;
            } else {
                zv1Var.resumeWith(jue.a);
            }
        }
        Object objM = zv1Var.m();
        return objM == pu3.a ? objM : jue.a;
    }

    public final void m() {
        if (this.Y != 0 || this.A0 > 1) {
            Object[] objArr = this.w0;
            while (this.A0 > 0 && icd.c(objArr, (r() + (this.z0 + this.A0)) - 1) == icd.a) {
                this.A0--;
                icd.d(objArr, r() + this.z0 + this.A0, null);
            }
        }
    }

    public final void o() {
        q3[] q3VarArr;
        icd.d(this.w0, r(), null);
        this.z0--;
        long jR = r() + 1;
        if (this.x0 < jR) {
            this.x0 = jR;
        }
        if (this.y0 < jR) {
            if (this.b != 0 && (q3VarArr = this.a) != null) {
                for (q3 q3Var : q3VarArr) {
                    if (q3Var != null) {
                        jcd jcdVar = (jcd) q3Var;
                        long j = jcdVar.a;
                        if (j >= 0 && j < jR) {
                            jcdVar.a = jR;
                        }
                    }
                }
            }
            this.y0 = jR;
        }
    }

    public final void p(Object obj) {
        int i = this.z0 + this.A0;
        Object[] objArrS = this.w0;
        if (objArrS == null) {
            objArrS = s(0, 2, null);
        } else if (i >= objArrS.length) {
            objArrS = s(i, objArrS.length * 2, objArrS);
        }
        icd.d(objArrS, r() + i, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Continuation[] q(Continuation[] continuationArr) {
        q3[] q3VarArr;
        jcd jcdVar;
        zv1 zv1Var;
        int length = continuationArr.length;
        if (this.b != 0 && (q3VarArr = this.a) != null) {
            int length2 = q3VarArr.length;
            int i = 0;
            continuationArr = continuationArr;
            while (i < length2) {
                q3 q3Var = q3VarArr[i];
                if (q3Var != null && (zv1Var = (jcdVar = (jcd) q3Var).b) != null && u(jcdVar) >= 0) {
                    int length3 = continuationArr.length;
                    continuationArr = continuationArr;
                    if (length >= length3) {
                        continuationArr = Arrays.copyOf(continuationArr, Math.max(2, continuationArr.length * 2));
                    }
                    continuationArr[length] = zv1Var;
                    jcdVar.b = null;
                    length++;
                }
                i++;
                continuationArr = continuationArr;
            }
        }
        return continuationArr;
    }

    public final long r() {
        return Math.min(this.y0, this.x0);
    }

    public final Object[] s(int i, int i2, Object[] objArr) {
        if (i2 <= 0) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr2 = new Object[i2];
        this.w0 = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jR = r();
        for (int i3 = 0; i3 < i; i3++) {
            long j = i3 + jR;
            icd.d(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
        }
        return objArr2;
    }

    public final boolean t(Object obj) {
        int i = this.b;
        int i2 = this.X;
        if (i == 0) {
            if (i2 != 0) {
                p(obj);
                int i3 = this.z0 + 1;
                this.z0 = i3;
                if (i3 > i2) {
                    o();
                }
                this.y0 = r() + this.z0;
            }
            return true;
        }
        int i4 = this.z0;
        int i5 = this.Y;
        if (i4 >= i5 && this.y0 <= this.x0) {
            int i6 = fcd.$EnumSwitchMapping$0[hr1.t(this.Z)];
            if (i6 == 1) {
                return false;
            }
            if (i6 == 2) {
                return true;
            }
            if (i6 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        p(obj);
        int i7 = this.z0 + 1;
        this.z0 = i7;
        if (i7 > i5) {
            o();
        }
        long jR = r() + this.z0;
        long j = this.x0;
        if (((int) (jR - j)) > i2) {
            w(1 + j, this.y0, r() + this.z0, r() + this.z0 + this.A0);
        }
        return true;
    }

    public final long u(jcd jcdVar) {
        long j = jcdVar.a;
        if (j < r() + this.z0) {
            return j;
        }
        if (this.Y <= 0 && j <= r() && this.A0 != 0) {
            return j;
        }
        return -1L;
    }

    public final Object v(jcd jcdVar) {
        Object obj;
        Continuation[] continuationArrX = js.a;
        synchronized (this) {
            try {
                long jU = u(jcdVar);
                if (jU < 0) {
                    obj = icd.a;
                } else {
                    long j = jcdVar.a;
                    Object objC = icd.c(this.w0, jU);
                    if (objC instanceof ecd) {
                        objC = ((ecd) objC).c;
                    }
                    jcdVar.a = jU + 1;
                    Object obj2 = objC;
                    continuationArrX = x(j);
                    obj = obj2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArrX) {
            if (continuation != null) {
                continuation.resumeWith(jue.a);
            }
        }
        return obj;
    }

    public final void w(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jR = r(); jR < jMin; jR++) {
            icd.d(this.w0, jR, null);
        }
        this.x0 = j;
        this.y0 = j2;
        this.z0 = (int) (j3 - jMin);
        this.A0 = (int) (j4 - j3);
    }

    public final Continuation[] x(long j) {
        long j2;
        long j3;
        Continuation[] continuationArr;
        long j4;
        q3[] q3VarArr;
        long j5 = this.y0;
        Continuation[] continuationArr2 = js.a;
        if (j > j5) {
            return continuationArr2;
        }
        long jR = r();
        long j6 = this.z0 + jR;
        int i = this.Y;
        if (i == 0 && this.A0 > 0) {
            j6++;
        }
        if (this.b != 0 && (q3VarArr = this.a) != null) {
            for (q3 q3Var : q3VarArr) {
                if (q3Var != null) {
                    long j7 = ((jcd) q3Var).a;
                    if (j7 >= 0 && j7 < j6) {
                        j6 = j7;
                    }
                }
            }
        }
        if (j6 <= this.y0) {
            return continuationArr2;
        }
        long jR2 = r() + this.z0;
        int iMin = this.b > 0 ? Math.min(this.A0, i - ((int) (jR2 - j6))) : this.A0;
        long j8 = this.A0 + jR2;
        if (iMin > 0) {
            Continuation[] continuationArr3 = new Continuation[iMin];
            Object[] objArr = this.w0;
            long j9 = jR2;
            int i2 = 0;
            while (true) {
                if (jR2 >= j8) {
                    j2 = j6;
                    j3 = j8;
                    break;
                }
                Object objC = icd.c(objArr, jR2);
                j2 = j6;
                Symbol symbol = icd.a;
                if (objC != symbol) {
                    ecd ecdVar = (ecd) objC;
                    int i3 = i2 + 1;
                    j3 = j8;
                    continuationArr3[i2] = ecdVar.o;
                    icd.d(objArr, jR2, symbol);
                    icd.d(objArr, j9, ecdVar.c);
                    j4 = 1;
                    j9++;
                    if (i3 >= iMin) {
                        break;
                    }
                    i2 = i3;
                } else {
                    j3 = j8;
                    j4 = 1;
                }
                jR2 += j4;
                j6 = j2;
                j8 = j3;
            }
            continuationArr = continuationArr3;
            jR2 = j9;
        } else {
            j2 = j6;
            j3 = j8;
            continuationArr = continuationArr2;
        }
        int i4 = (int) (jR2 - jR);
        long j10 = this.b == 0 ? jR2 : j2;
        long jMax = Math.max(this.x0, jR2 - Math.min(this.X, i4));
        if (i == 0 && jMax < j3 && hhd.f(icd.c(this.w0, jMax), icd.a)) {
            jR2++;
            jMax++;
        }
        w(jMax, j10, jR2, j3);
        m();
        return (continuationArr.length == 0) ^ true ? q(continuationArr) : continuationArr;
    }
}
