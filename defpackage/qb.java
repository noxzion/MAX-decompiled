package defpackage;

import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class qb {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final ContextScope f;
    public final AtomicBoolean g = new AtomicBoolean(false);
    public final grd h;
    public final grd i;
    public final t0c j;
    public final hcd k;
    public final s0c l;

    public qb(pae paeVar, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
        this.e = t97Var5;
        this.f = n1g.a(((n3a) paeVar).b());
        hw4 hw4Var = hw4.a;
        this.h = hrd.a(hw4Var);
        grd grdVarA = hrd.a(hw4Var);
        this.i = grdVarA;
        this.j = new t0c(grdVarA);
        hcd hcdVarB = icd.b(0, 0, 0, 7);
        this.k = hcdVarB;
        this.l = new s0c(hcdVarB);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.qb r5, kotlin.coroutines.Continuation r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof defpackage.ob
            if (r0 == 0) goto L16
            r0 = r6
            ob r0 = (defpackage.ob) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.w0 = r1
            goto L1b
        L16:
            ob r0 = new ob
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.X
            qb r1 = r0.o
            defpackage.wx3.H(r6)
            goto L6c
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            qb r5 = r0.o
            defpackage.wx3.H(r6)
            goto L57
        L3f:
            defpackage.wx3.H(r6)
            t97 r6 = r5.a
            java.lang.Object r6 = r6.getValue()
            ap3 r6 = (defpackage.ap3) r6
            r0.o = r5
            r0.w0 = r4
            di3 r6 = r6.a
            java.util.List r6 = r6.k()
            if (r6 != r1) goto L57
            goto L8f
        L57:
            r2 = r6
            java.util.List r2 = (java.util.List) r2
            grd r4 = r5.h
            r0.o = r5
            r0.X = r6
            r0.w0 = r3
            r4.setValue(r2)
            jue r2 = defpackage.jue.a
            if (r2 != r1) goto L6a
            goto L8f
        L6a:
            r1 = r5
            r5 = r6
        L6c:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            es r6 = new es
            r2 = 2
            r6.<init>(r2, r5)
            o8 r5 = new o8
            r2 = 7
            r5.<init>(r2)
            sg5 r5 = defpackage.myc.M(r6, r5)
            hu3 r6 = r0.b
            kotlinx.coroutines.internal.ContextScope r0 = defpackage.n1g.a(r6)
            nb r2 = new nb
            r3 = 0
            r2.<init>(r0, r6, r1, r3)
            vqe r1 = new vqe
            r1.<init>(r5, r2)
        L8f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qb.a(qb, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final fa b(tf3 tf3Var) {
        String string;
        Uri uri;
        String strQ = tf3Var.q(((lqc) ((f03) this.c.getValue())).p(), fj0.c);
        mge hgeVar = tf3Var.t() ? new hge(cic.p) : new lge(((q2b) this.d.getValue()).b(tf3Var));
        long jN = tf3Var.n();
        String strD = tf3Var.d();
        if (strD == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (strQ == null || (uri = Uri.parse(strQ)) == null || (string = uri.toString()) == null) {
            string = Uri.EMPTY.toString();
        }
        return new fa(jN, strD, hgeVar, string, tf3Var.m(), tf3Var.u());
    }
}
