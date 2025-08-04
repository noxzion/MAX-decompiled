package defpackage;

import android.content.Context;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class zb2 extends taf {
    public final grd A0;
    public final t0c B0;
    public qod C0;
    public final AtomicReference D0;
    public final yb2 E0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final Context b;
    public final pae c;
    public final ikc o;
    public final t97 w0;
    public final t97 x0;
    public final hcd y0;
    public final s0c z0;

    public zb2(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, Context context, pae paeVar, ikc ikcVar) {
        this.b = context;
        this.c = paeVar;
        this.o = ikcVar;
        this.X = t97Var;
        this.Y = t97Var2;
        this.Z = t97Var3;
        this.w0 = t97Var4;
        this.x0 = t97Var5;
        hcd hcdVarA = icd.a(1, Integer.MAX_VALUE, 2);
        this.y0 = hcdVarA;
        this.z0 = new s0c(hcdVarA);
        grd grdVarA = hrd.a(Float.valueOf(0.0f));
        this.A0 = grdVarA;
        this.B0 = new t0c(grdVarA);
        this.D0 = new AtomicReference(null);
        this.E0 = new yb2(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object q(defpackage.zb2 r22, java.lang.String r23, defpackage.n10 r24, defpackage.vo8 r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb2.q(zb2, java.lang.String, n10, vo8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static int u(ak4 ak4Var, boolean z) {
        switch (ak4Var.ordinal()) {
            case 0:
                return otb.media_share_dialog_share_video_fail;
            case 1:
            case 3:
            case 5:
                return z ? otb.media_share_dialog_download_media_fail_not_enough_space : otb.media_share_dialog_download_media_fail;
            case 2:
                return otb.media_share_dialog_share_photo_fail;
            case 4:
                return otb.media_share_dialog_share_gif_fail;
            case 6:
                return otb.media_share_dialog_share_file_fail;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void r() {
        taf.n(this, ((n3a) this.c).b().plus(sk9.a), null, new qb2(this, null), 2);
        qod qodVar = this.C0;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object s(java.lang.String r12, defpackage.v00 r13, kotlin.coroutines.Continuation r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof defpackage.tb2
            if (r0 == 0) goto L14
            r0 = r14
            tb2 r0 = (defpackage.tb2) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.x0 = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            tb2 r0 = new tb2
            r0.<init>(r11, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r7.Z
            pu3 r0 = defpackage.pu3.a
            int r1 = r7.x0
            jue r8 = defpackage.jue.a
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L4b
            if (r1 == r4) goto L3f
            if (r1 == r3) goto L3b
            if (r1 != r2) goto L33
            defpackage.wx3.H(r14)
            goto Lc1
        L33:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3b:
            defpackage.wx3.H(r14)
            goto L90
        L3f:
            v00 r13 = r7.Y
            java.lang.String r12 = r7.X
            zb2 r11 = r7.o
            defpackage.wx3.H(r14)     // Catch: java.lang.Throwable -> L49
            goto L6e
        L49:
            r14 = move-exception
            goto L71
        L4b:
            defpackage.wx3.H(r14)
            pn2 r14 = new pn2
            long r9 = r13.a
            r1 = 14
            r6 = 0
            r14.<init>(r9, r1, r6)
            ub2 r1 = new ub2     // Catch: java.lang.Throwable -> L49
            r1.<init>(r11, r14, r5)     // Catch: java.lang.Throwable -> L49
            r7.o = r11     // Catch: java.lang.Throwable -> L49
            r7.X = r12     // Catch: java.lang.Throwable -> L49
            r7.Y = r13     // Catch: java.lang.Throwable -> L49
            r7.x0 = r4     // Catch: java.lang.Throwable -> L49
            r9 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r14 = defpackage.ez3.l0(r9, r1, r7)     // Catch: java.lang.Throwable -> L49
            if (r14 != r0) goto L6e
            return r0
        L6e:
            pd5 r14 = (defpackage.pd5) r14     // Catch: java.lang.Throwable -> L49
            goto L77
        L71:
            kcc r1 = new kcc
            r1.<init>(r14)
            r14 = r1
        L77:
            boolean r1 = r14 instanceof defpackage.kcc
            if (r1 == 0) goto L7c
            r14 = r5
        L7c:
            pd5 r14 = (defpackage.pd5) r14
            if (r14 != 0) goto L91
            yb2 r11 = r11.E0
            r7.o = r5
            r7.X = r5
            r7.Y = r5
            r7.x0 = r3
            r11.a()
            if (r8 != r0) goto L90
            return r0
        L90:
            return r8
        L91:
            t97 r1 = r11.Y
            java.lang.Object r1 = r1.getValue()
            j5e r1 = (defpackage.j5e) r1
            java.lang.String r14 = r14.c
            t97 r3 = r11.w0
            java.lang.Object r3 = r3.getValue()
            bf5 r3 = (defpackage.bf5) r3
            java.lang.String r13 = r13.c
            mg5 r3 = (defpackage.mg5) r3
            java.io.File r3 = r3.i(r13)
            r7.o = r5
            r7.X = r5
            r7.Y = r5
            r7.x0 = r2
            k5e r1 = r1.a
            yb2 r4 = r11.E0
            r6 = 0
            r2 = r14
            r5 = r12
            java.lang.Object r11 = r1.a(r2, r3, r4, r5, r6, r7)
            if (r11 != r0) goto Lc1
            return r0
        Lc1:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb2.s(java.lang.String, v00, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void t(boolean z) {
        ob2 ob2Var = (ob2) this.D0.get();
        if (ob2Var == null) {
            return;
        }
        r();
        this.y0.g(new ek4(u(ob2Var.d, z)));
    }
}
