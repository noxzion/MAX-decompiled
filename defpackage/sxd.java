package defpackage;

import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public final class sxd extends taf {
    public final t0c A0;
    public final yr B0;
    public final qwd X;
    public final t97 Y;
    public final t97 Z;
    public final long b;
    public final lwd c;
    public final pae o;
    public final t97 w0;
    public final l05 x0 = new l05(0);
    public final l05 y0 = new l05(0);
    public final grd z0;

    public sxd(long j, lwd lwdVar, pae paeVar, qwd qwdVar, t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.b = j;
        this.c = lwdVar;
        this.o = paeVar;
        this.X = qwdVar;
        this.Y = t97Var;
        this.Z = t97Var2;
        this.w0 = t97Var3;
        grd grdVarA = hrd.a(sed.c);
        this.z0 = grdVarA;
        this.A0 = new t0c(grdVarA);
        this.B0 = new yr(0);
        ez3.N(ez3.J(new ck5(new v11(lwdVar.e, qwdVar.e, mxd.w0, 4), new nxd(this, null), 5), ((n3a) paeVar).b()), this.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object q(defpackage.sxd r10, java.util.List r11, defpackage.nwd r12, kotlin.coroutines.Continuation r13) {
        /*
            r10.getClass()
            boolean r0 = r13 instanceof defpackage.oxd
            if (r0 == 0) goto L16
            r0 = r13
            oxd r0 = (defpackage.oxd) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.Z = r1
            goto L1b
        L16:
            oxd r0 = new oxd
            r0.<init>(r10, r13)
        L1b:
            java.lang.Object r13 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L3e
            if (r2 == r3) goto L38
            if (r2 != r4) goto L30
            sxd r10 = r0.o
            defpackage.wx3.H(r13)
            goto Lc5
        L30:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L38:
            sxd r10 = r0.o
            defpackage.wx3.H(r13)
            goto L8e
        L3e:
            defpackage.wx3.H(r13)
            java.lang.Class<sxd> r13 = defpackage.sxd.class
            java.lang.String r13 = r13.getName()
            fn6 r2 = defpackage.udd.e
            if (r2 != 0) goto L4c
            goto L7c
        L4c:
            boolean r5 = r2.c()
            if (r5 == 0) goto L7c
            tn7 r5 = defpackage.tn7.X
            int r6 = r11.size()
            r12.getClass()
            nwd r7 = defpackage.qwd.k
            if (r12 != r7) goto L61
            r7 = r3
            goto L62
        L61:
            r7 = 0
        L62:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Showcase content. Sets size from sections:"
            r8.<init>(r9)
            r8.append(r6)
            java.lang.String r6 = ", search in initial:"
            r8.append(r6)
            r8.append(r7)
            java.lang.String r6 = r8.toString()
            r7 = 0
            r2.d(r5, r13, r6, r7)
        L7c:
            r12.getClass()
            nwd r13 = defpackage.qwd.k
            if (r12 != r13) goto La1
            r0.o = r10
            r0.Z = r3
            java.lang.Object r13 = r10.t(r11, r0)
            if (r13 != r1) goto L8e
            goto Lcf
        L8e:
            java.util.List r13 = (java.util.List) r13
            boolean r11 = r13.isEmpty()
            if (r11 == 0) goto L99
            sed r11 = defpackage.sed.c
            goto Lc8
        L99:
            sed r11 = new sed
            red r12 = defpackage.red.b
            r11.<init>(r12, r13)
            goto Lc8
        La1:
            boolean r11 = r12.b
            if (r11 == 0) goto Lba
            grd r11 = r10.z0
            java.lang.Object r11 = r11.getValue()
            sed r11 = (defpackage.sed) r11
            red r12 = defpackage.red.a
            java.util.List r13 = r11.b
            r11.getClass()
            sed r11 = new sed
            r11.<init>(r12, r13)
            goto Lc8
        Lba:
            r0.o = r10
            r0.Z = r4
            java.lang.Object r13 = r10.s(r12, r0)
            if (r13 != r1) goto Lc5
            goto Lcf
        Lc5:
            r11 = r13
            sed r11 = (defpackage.sed) r11
        Lc8:
            grd r10 = r10.z0
            r10.setValue(r11)
            jue r1 = defpackage.jue.a
        Lcf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sxd.q(sxd, java.util.List, nwd, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean r() {
        List list;
        qwd qwdVar = this.X;
        if (!qwdVar.a()) {
            Long l = (Long) this.c.f.get();
            if ((l != null && l.longValue() == 0) || !(!((Collection) r8.d.getValue()).isEmpty())) {
                return false;
            }
        } else if (((mwd) qwdVar.g.get()).a == 0 || (list = ((nwd) qwdVar.d.getValue()).a) == null || list.isEmpty()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object s(defpackage.nwd r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.pxd
            if (r0 == 0) goto L13
            r0 = r8
            pxd r0 = (defpackage.pxd) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            pxd r0 = new pxd
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            red r6 = r0.o
            defpackage.wx3.H(r8)
            goto L5e
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            defpackage.wx3.H(r8)
            java.util.List r8 = r7.a
            red r2 = defpackage.red.o
            if (r8 == 0) goto L44
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L41
            goto L44
        L41:
            red r8 = defpackage.red.c
            goto L45
        L44:
            r8 = r2
        L45:
            hw4 r4 = defpackage.hw4.a
            if (r8 != r2) goto L4a
            goto L62
        L4a:
            java.util.List r7 = r7.a
            if (r7 != 0) goto L4f
            goto L50
        L4f:
            r4 = r7
        L50:
            r0.o = r8
            r0.Z = r3
            java.lang.Object r6 = r6.t(r4, r0)
            if (r6 != r1) goto L5b
            return r1
        L5b:
            r5 = r8
            r8 = r6
            r6 = r5
        L5e:
            r4 = r8
            java.util.List r4 = (java.util.List) r4
            r8 = r6
        L62:
            sed r6 = new sed
            r6.<init>(r8, r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sxd.s(nwd, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0099 -> B:21:0x009e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object t(java.util.List r39, kotlin.coroutines.Continuation r40) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sxd.t(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
