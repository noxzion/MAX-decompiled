package defpackage;

import android.content.Context;
import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class zm9 {
    public final t97 a;
    public final int b = a24.X(104 * dh4.c().getDisplayMetrics().density);
    public final xm0 c = new xm0(100, 1);
    public final ja2 d;

    public zm9(Context context, t97 t97Var) {
        this.a = t97Var;
        this.d = new ja2(100, 1, context);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(defpackage.fr6 r12, defpackage.tr6 r13, kotlin.coroutines.Continuation r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof defpackage.vm9
            if (r0 == 0) goto L14
            r0 = r14
            vm9 r0 = (defpackage.vm9) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.Z = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            vm9 r0 = new vm9
            r0.<init>(r11, r14)
            goto L12
        L1a:
            java.lang.Object r11 = r6.X
            pu3 r14 = defpackage.pu3.a
            int r0 = r6.Z
            java.lang.String r8 = "fail to fetch bitmap"
            r9 = 1
            r10 = 0
            if (r0 == 0) goto L3c
            if (r0 != r9) goto L34
            fr6 r12 = r6.o
            defpackage.wx3.H(r11)     // Catch: java.lang.Throwable -> L2e java.util.concurrent.CancellationException -> L30 kotlinx.coroutines.TimeoutCancellationException -> L32
            goto L51
        L2e:
            r11 = move-exception
            goto L5e
        L30:
            r11 = move-exception
            goto L6a
        L32:
            r11 = move-exception
            goto L6b
        L34:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3c:
            defpackage.wx3.H(r11)
            r6.o = r12     // Catch: java.lang.Throwable -> L2e java.util.concurrent.CancellationException -> L30 kotlinx.coroutines.TimeoutCancellationException -> L32
            r6.Z = r9     // Catch: java.lang.Throwable -> L2e java.util.concurrent.CancellationException -> L30 kotlinx.coroutines.TimeoutCancellationException -> L32
            r5 = 0
            r7 = 12
            r3 = 200(0xc8, double:9.9E-322)
            r1 = r12
            r2 = r13
            java.lang.Object r11 = defpackage.hhd.t(r1, r2, r3, r5, r6, r7)     // Catch: java.lang.Throwable -> L2e java.util.concurrent.CancellationException -> L30 kotlinx.coroutines.TimeoutCancellationException -> L32
            if (r11 != r14) goto L51
            return r14
        L51:
            android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11     // Catch: java.lang.Throwable -> L2e java.util.concurrent.CancellationException -> L30 kotlinx.coroutines.TimeoutCancellationException -> L32
            if (r11 == 0) goto L7d
            boolean r12 = r11.isRecycled()     // Catch: java.lang.Throwable -> L2e java.util.concurrent.CancellationException -> L30 kotlinx.coroutines.TimeoutCancellationException -> L32
            r12 = r12 ^ r9
            if (r12 == 0) goto L7d
            r10 = r11
            goto L7d
        L5e:
            java.lang.Class r12 = r12.getClass()
            java.lang.String r12 = r12.getName()
            defpackage.udd.s(r12, r8, r11)
            goto L7d
        L6a:
            throw r11
        L6b:
            java.lang.Class r12 = r12.getClass()
            java.lang.String r12 = r12.getName()
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "fetch bitmap has timed out"
            r13.<init>(r14, r11)
            defpackage.udd.S(r12, r8, r13)
        L7d:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm9.a(fr6, tr6, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(defpackage.i22 r5, kotlin.coroutines.Continuation r6) throws java.lang.NumberFormatException {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.wm9
            if (r0 == 0) goto L13
            r0 = r6
            wm9 r0 = (defpackage.wm9) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            wm9 r0 = new wm9
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            i22 r5 = r0.X
            zm9 r4 = r0.o
            defpackage.wx3.H(r6)
            goto L4b
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            defpackage.wx3.H(r6)
            fj0 r6 = defpackage.fj0.b
            ej0 r2 = defpackage.ej0.a
            java.lang.String r6 = r5.f(r6, r2)
            r0.o = r4
            r0.X = r5
            r0.w0 = r3
            java.lang.Object r6 = r4.d(r6, r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
            if (r6 != 0) goto L62
            r4.getClass()
            r5.h0()
            r5.i0()
            java.lang.CharSequence r6 = r5.B0
            long r0 = r5.e()
            android.graphics.Bitmap r6 = r4.e(r6, r0)
        L62:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm9.b(i22, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(defpackage.tf3 r5, kotlin.coroutines.Continuation r6) throws java.lang.NumberFormatException {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.xm9
            if (r0 == 0) goto L13
            r0 = r6
            xm9 r0 = (defpackage.xm9) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            xm9 r0 = new xm9
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            tf3 r5 = r0.X
            zm9 r4 = r0.o
            defpackage.wx3.H(r6)
            goto L49
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            defpackage.wx3.H(r6)
            fj0 r6 = defpackage.fj0.b
            java.lang.String r6 = r5.p(r6)
            r0.o = r4
            r0.X = r5
            r0.w0 = r3
            java.lang.Object r6 = r4.d(r6, r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
            if (r6 != 0) goto L5c
            r4.getClass()
            java.lang.CharSequence r6 = r5.m()
            long r0 = r5.n()
            android.graphics.Bitmap r6 = r4.e(r6, r0)
        L5c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm9.c(tf3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(java.lang.String r8, kotlin.coroutines.Continuation r9) throws java.lang.NumberFormatException {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.ym9
            if (r0 == 0) goto L13
            r0 = r9
            ym9 r0 = (defpackage.ym9) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            ym9 r0 = new ym9
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L35
            if (r2 != r5) goto L2d
            java.lang.String r8 = r0.X
            zm9 r7 = r0.o
            defpackage.wx3.H(r9)
            goto L95
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            defpackage.wx3.H(r9)
            if (r8 == 0) goto La7
            int r9 = r8.length()
            if (r9 != 0) goto L41
            goto La7
        L41:
            xm0 r9 = r7.c
            java.lang.Object r9 = r9.c(r8)
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            if (r9 == 0) goto L66
            boolean r2 = r9.isRecycled()
            if (r2 != 0) goto L66
            android.graphics.Bitmap$Config r2 = r9.getConfig()     // Catch: java.lang.Throwable -> L5a
            android.graphics.Bitmap r7 = r9.copy(r2, r3)     // Catch: java.lang.Throwable -> L5a
            return r7
        L5a:
            r9 = move-exception
            java.lang.Class<zm9> r2 = defpackage.zm9.class
            java.lang.String r2 = r2.getName()
            java.lang.String r6 = "fail to copy bitmap"
            defpackage.udd.s(r2, r6, r9)
        L66:
            vb0 r9 = defpackage.bz9.a
            dz9 r9 = defpackage.dz9.a
            android.net.Uri r2 = defpackage.ez3.d(r8)
            ur6 r2 = defpackage.ur6.d(r2)
            rr6 r6 = defpackage.rr6.a
            r2.g = r6
            ii0 r9 = defpackage.bz9.a(r9)
            r2.l = r9
            tr6 r9 = r2.a()
            t97 r2 = r7.a
            java.lang.Object r2 = r2.getValue()
            fr6 r2 = (defpackage.fr6) r2
            r0.o = r7
            r0.X = r8
            r0.w0 = r5
            java.lang.Object r9 = r7.a(r2, r9, r0)
            if (r9 != r1) goto L95
            return r1
        L95:
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            if (r9 == 0) goto La7
            xm0 r7 = r7.c
            android.graphics.Bitmap$Config r0 = r9.getConfig()
            android.graphics.Bitmap r0 = r9.copy(r0, r3)
            r7.d(r8, r0)
            r4 = r9
        La7:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm9.d(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Bitmap e(CharSequence charSequence, long j) {
        tb0 tb0Var = (tb0) this.d.c(new wia(charSequence, Long.valueOf(j)));
        if (tb0Var == null) {
            return null;
        }
        int i = this.b;
        return d8.E(tb0Var, i, i);
    }
}
