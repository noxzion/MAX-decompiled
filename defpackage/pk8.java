package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class pk8 implements dk8, dl8 {
    public final ap3 a;
    public final bv2 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final ContextScope f;
    public final AtomicBoolean g;
    public final grd h;
    public final grd i;
    public final grd j;
    public final t0c k;
    public final hcd l;

    public pk8(ap3 ap3Var, bv2 bv2Var, yi8 yi8Var, pae paeVar, t97 t97Var, t97 t97Var2, r7e r7eVar) {
        this.a = ap3Var;
        this.b = bv2Var;
        this.c = t97Var;
        this.d = t97Var2;
        this.e = r7eVar;
        ContextScope contextScopeA = n1g.a(((n3a) paeVar).b());
        this.f = contextScopeA;
        this.g = new AtomicBoolean(false);
        hw4 hw4Var = hw4.a;
        this.h = hrd.a(hw4Var);
        this.i = hrd.a(hw4Var);
        grd grdVarA = hrd.a(hw4Var);
        this.j = grdVarA;
        this.k = new t0c(grdVarA);
        this.l = icd.b(0, 0, 0, 7);
        ez3.N(new ck5(yi8Var.c, new fk8(this, null), 5), contextScopeA);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.pk8 r5, kotlin.coroutines.Continuation r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof defpackage.lk8
            if (r0 == 0) goto L16
            r0 = r6
            lk8 r0 = (defpackage.lk8) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.w0 = r1
            goto L1b
        L16:
            lk8 r0 = new lk8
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
            pk8 r1 = r0.o
            defpackage.wx3.H(r6)
            goto L66
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            pk8 r5 = r0.o
            defpackage.wx3.H(r6)
            goto L51
        L3f:
            defpackage.wx3.H(r6)
            r0.o = r5
            r0.w0 = r4
            ap3 r6 = r5.a
            di3 r6 = r6.a
            java.util.List r6 = r6.k()
            if (r6 != r1) goto L51
            goto L92
        L51:
            r2 = r6
            java.util.List r2 = (java.util.List) r2
            grd r4 = r5.h
            r0.o = r5
            r0.X = r6
            r0.w0 = r3
            r4.setValue(r2)
            jue r2 = defpackage.jue.a
            if (r2 != r1) goto L64
            goto L92
        L64:
            r1 = r5
            r5 = r6
        L66:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            es r6 = new es
            r2 = 2
            r6.<init>(r2, r5)
            xz6 r5 = new xz6
            r2 = 13
            r5.<init>(r2)
            sg5 r5 = defpackage.myc.M(r6, r5)
            t97 r6 = r1.e
            java.lang.Object r6 = r6.getValue()
            mta r6 = (defpackage.mta) r6
            hu3 r0 = r0.b
            kotlinx.coroutines.internal.ContextScope r1 = defpackage.n1g.a(r0)
            nb r2 = new nb
            r3 = 1
            r2.<init>(r1, r0, r6, r3)
            vqe r1 = new vqe
            r1.<init>(r5, r2)
        L92:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk8.a(pk8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008e A[LOOP:0: B:24:0x0088->B:26:0x008e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.io.Serializable b(defpackage.pk8 r5, kotlin.coroutines.Continuation r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof defpackage.nk8
            if (r0 == 0) goto L16
            r0 = r6
            nk8 r0 = (defpackage.nk8) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.w0 = r1
            goto L1b
        L16:
            nk8 r0 = new nk8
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
            pk8 r1 = r0.o
            defpackage.wx3.H(r6)
            goto L71
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            pk8 r5 = r0.o
            defpackage.wx3.H(r6)
            goto L5c
        L3f:
            defpackage.wx3.H(r6)
            r0.o = r5
            r0.w0 = r4
            bv2 r6 = r5.b
            aw2 r6 = (defpackage.aw2) r6
            t52 r6 = r6.l()
            ak0 r2 = new ak0
            r4 = 23
            r2.<init>(r4)
            java.util.ArrayList r6 = r6.w(r2)
            if (r6 != r1) goto L5c
            goto La2
        L5c:
            r2 = r6
            java.util.List r2 = (java.util.List) r2
            grd r4 = r5.i
            r0.o = r5
            r0.X = r6
            r0.w0 = r3
            r4.setValue(r2)
            jue r2 = defpackage.jue.a
            if (r2 != r1) goto L6f
            goto La2
        L6f:
            r1 = r5
            r5 = r6
        L71:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            hu3 r6 = r0.b
            kotlinx.coroutines.internal.ContextScope r6 = defpackage.n1g.a(r6)
            java.util.ArrayList r0 = new java.util.ArrayList
            r2 = 10
            int r2 = defpackage.q23.H(r5, r2)
            r0.<init>(r2)
            java.util.Iterator r5 = r5.iterator()
        L88:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto La1
            java.lang.Object r2 = r5.next()
            mk8 r3 = new mk8
            r4 = 0
            r3.<init>(r2, r4, r1)
            r2 = 3
            zc4 r2 = defpackage.xs7.d(r6, r4, r3, r2)
            r0.add(r2)
            goto L88
        La1:
            r1 = r0
        La2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk8.b(pk8, kotlin.coroutines.Continuation):java.io.Serializable");
    }

    public static final ArrayList c(pk8 pk8Var, List list, String str) {
        String strB;
        pk8Var.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            tf3 tf3Var = (tf3) obj;
            if (!p0e.Q(String.valueOf(tf3Var.o()), str, false)) {
                t97 t97Var = pk8Var.d;
                if (((gsc) t97Var.getValue()).h(String.valueOf(tf3Var.d()), str) || ((strB = ehe.b(tf3Var.g())) != null && ((gsc) t97Var.getValue()).h(strB, str))) {
                }
            }
            arrayList.add(obj);
        }
        return arrayList;
    }
}
