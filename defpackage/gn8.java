package defpackage;

import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class gn8 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;

    public gn8(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
        this.e = t97Var5;
        this.f = t97Var6;
        this.g = t97Var7;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.util.List r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.cn8
            if (r0 == 0) goto L13
            r0 = r6
            cn8 r0 = (defpackage.cn8) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            cn8 r0 = new cn8
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            gn8 r4 = r0.o
            defpackage.wx3.H(r6)
            goto L47
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            defpackage.wx3.H(r6)
            t97 r6 = r4.a
            java.lang.Object r6 = r6.getValue()
            b29 r6 = (defpackage.b29) r6
            r0.o = r4
            r0.Z = r3
            java.lang.Object r6 = r6.b(r5, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            java.util.List r6 = (java.util.List) r6
            boolean r5 = r6.isEmpty()
            if (r5 == 0) goto L52
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L52:
            t97 r5 = r4.d
            java.lang.Object r5 = r5.getValue()
            bv2 r5 = (defpackage.bv2) r5
            java.lang.Object r0 = defpackage.o23.V(r6)
            vo8 r0 = (defpackage.vo8) r0
            long r0 = r0.x0
            aw2 r5 = (defpackage.aw2) r5
            t0c r5 = r5.m(r0)
            zqd r5 = r5.a
            java.lang.Object r5 = r5.getValue()
            i22 r5 = (defpackage.i22) r5
            if (r5 != 0) goto L75
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L75:
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L7c
            goto L94
        L7c:
            java.util.Iterator r6 = r6.iterator()
        L80:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L94
            java.lang.Object r0 = r6.next()
            vo8 r0 = (defpackage.vo8) r0
            boolean r0 = r4.b(r5, r0)
            r0 = r0 ^ r3
            if (r0 == 0) goto L80
            r3 = 0
        L94:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gn8.a(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean b(i22 i22Var, vo8 vo8Var) {
        if (!i22Var.J()) {
            boolean zV = i22Var.v();
            boolean z = ((kb5) g()).s() && i22Var.w() && vo8Var.Y == ((lqc) f()).s();
            boolean z2 = ((kb5) g()).s() && (i22Var.a0() || d8.v(i22Var.d(i22Var.Y), LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY));
            if (i22Var.G()) {
                return zV || z || z2;
            }
            if (zV && (i22Var.a0() || i22Var.Y())) {
                return true;
            }
        }
        if (vo8Var.n()) {
            return false;
        }
        long jS = ((lqc) f()).s();
        long j = vo8Var.Y;
        if (j != jS && (j != 0 || !i22Var.D())) {
            return false;
        }
        if (i22Var.D() && j != 0) {
            return false;
        }
        long jM = (((lqc) f()).m() - vo8Var.o) / 1000;
        vqc vqcVar = (vqc) ((xzc) this.f.getValue());
        vqcVar.getClass();
        return jM < ((long) ((int) vqcVar.o(PmsKey.f32edittimeout, (long) 86400))) && vo8Var.c != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.io.Serializable c(long r13, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gn8.c(long, kotlin.coroutines.Continuation):java.io.Serializable");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.io.Serializable d(long r9, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gn8.d(long, kotlin.coroutines.Continuation):java.io.Serializable");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.io.Serializable e(java.util.Set r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.fn8
            if (r0 == 0) goto L13
            r0 = r8
            fn8 r0 = (defpackage.fn8) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            fn8 r0 = new fn8
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            gn8 r6 = r0.o
            defpackage.wx3.H(r8)
            goto L47
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            defpackage.wx3.H(r8)
            t97 r8 = r6.a
            java.lang.Object r8 = r8.getValue()
            b29 r8 = (defpackage.b29) r8
            r0.o = r6
            r0.Z = r3
            java.lang.Object r8 = r8.b(r7, r0)
            if (r8 != r1) goto L47
            return r1
        L47:
            java.util.List r8 = (java.util.List) r8
            boolean r7 = r8.isEmpty()
            hw4 r0 = defpackage.hw4.a
            if (r7 == 0) goto L52
            return r0
        L52:
            t97 r7 = r6.d
            java.lang.Object r7 = r7.getValue()
            bv2 r7 = (defpackage.bv2) r7
            java.lang.Object r1 = defpackage.o23.V(r8)
            vo8 r1 = (defpackage.vo8) r1
            long r1 = r1.x0
            aw2 r7 = (defpackage.aw2) r7
            t0c r7 = r7.m(r1)
            zqd r7 = r7.a
            java.lang.Object r7 = r7.getValue()
            i22 r7 = (defpackage.i22) r7
            if (r7 != 0) goto L73
            return r0
        L73:
            lg7 r0 = defpackage.hwf.c()
            zm8 r1 = defpackage.zm8.b
            r0.add(r1)
            java.util.Iterator r1 = r8.iterator()
        L80:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L9a
            java.lang.Object r2 = r1.next()
            vo8 r2 = (defpackage.vo8) r2
            ir8 r4 = r6.h()
            r4.getClass()
            boolean r2 = defpackage.ir8.c(r7, r2)
            if (r2 != 0) goto L80
            goto L9f
        L9a:
            zm8 r1 = defpackage.zm8.a
            r0.add(r1)
        L9f:
            java.util.Iterator r8 = r8.iterator()
        La3:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto Lcd
            java.lang.Object r1 = r8.next()
            vo8 r1 = (defpackage.vo8) r1
            long r1 = r1.Y
            f03 r4 = r6.f()
            lqc r4 = (defpackage.lqc) r4
            long r4 = r4.s()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto Lc1
            r1 = r3
            goto Lc2
        Lc1:
            r1 = 0
        Lc2:
            jb5 r2 = r6.g()
            boolean r1 = defpackage.ir8.a(r7, r2, r1)
            if (r1 != 0) goto La3
            goto Ld2
        Lcd:
            zm8 r6 = defpackage.zm8.Y
            r0.add(r6)
        Ld2:
            lg7 r6 = defpackage.hwf.a(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gn8.e(java.util.Set, kotlin.coroutines.Continuation):java.io.Serializable");
    }

    public final f03 f() {
        return (f03) this.e.getValue();
    }

    public final jb5 g() {
        return (jb5) this.g.getValue();
    }

    public final ir8 h() {
        return (ir8) this.c.getValue();
    }
}
