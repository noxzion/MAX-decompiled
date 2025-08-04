package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class mw implements yt {
    public final long a;
    public final String b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Serializable m;

    public mw(long j, pae paeVar, md4 md4Var, lh6 lh6Var, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, aqc aqcVar) {
        this.a = j;
        this.c = paeVar;
        this.d = md4Var;
        this.e = lh6Var;
        this.f = aqcVar;
        this.b = mw.class.getName();
        ContextScope contextScopeA = n1g.a(((n3a) paeVar).b());
        this.g = contextScopeA;
        this.h = t97Var3;
        this.i = t97Var;
        this.j = t97Var2;
        this.k = t97Var4;
        this.l = t97Var5;
        this.m = new r7e(new c6(10, this));
        if (lh6Var.e()) {
            xs7.E(contextScopeA, null, null, new gw(t97Var4, this, null), 3);
        }
    }

    public static final Object a(mw mwVar, ur0 ur0Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) mwVar.m;
        boolean z = !copyOnWriteArrayList.isEmpty();
        ArrayList arrayList = (ArrayList) mwVar.l;
        if (z) {
            arrayList.addAll(copyOnWriteArrayList);
            copyOnWriteArrayList.clear();
        }
        boolean z2 = !arrayList.isEmpty();
        jue jueVar = jue.a;
        if (!z2) {
            return jueVar;
        }
        List listS0 = o23.s0(arrayList);
        arrayList.clear();
        Object objF = mwVar.f(listS0, ur0Var);
        return objF == pu3.a ? objF : jueVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [i22, mw] */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // defpackage.yt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(int r17, long r18, long r20, kotlin.coroutines.Continuation r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mw.b(int, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.or0
            if (r0 == 0) goto L13
            r0 = r6
            or0 r0 = (defpackage.or0) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            or0 r0 = new or0
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.wx3.H(r6)
            goto L60
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            a73 r5 = r0.o
            defpackage.wx3.H(r6)
            goto L54
        L38:
            defpackage.wx3.H(r6)
            a73 r6 = defpackage.z3d.a()
            java.lang.Object r5 = r5.i
            hcd r5 = (defpackage.hcd) r5
            i7e r2 = new i7e
            r2.<init>(r6)
            r0.o = r6
            r0.Z = r4
            java.lang.Object r5 = r5.a(r2, r0)
            if (r5 != r1) goto L53
            return r1
        L53:
            r5 = r6
        L54:
            r6 = 0
            r0.o = r6
            r0.Z = r3
            java.lang.Object r5 = r5.awaitInternal(r0)
            if (r5 != r1) goto L60
            return r1
        L60:
            jue r5 = defpackage.jue.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mw.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [i22, mw] */
    @Override // defpackage.yt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(int r18, long r19, long r21, kotlin.coroutines.Continuation r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mw.d(int, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object e(defpackage.i22 r18, java.util.List r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mw.e(i22, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object f(java.util.List r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mw.f(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public mw(ju3 ju3Var, ju3 ju3Var2, long j, xz6 xz6Var, gn7 gn7Var, dn7 dn7Var) {
        vg0 vg0Var = new vg0(1);
        this.c = ju3Var;
        this.d = ju3Var2;
        this.a = j;
        this.e = xz6Var;
        this.f = gn7Var;
        this.g = dn7Var;
        this.h = vg0Var;
        this.b = "Buffer:".concat("LogController");
        ContextScope contextScopeA = n1g.a(x87.c().plus(ju3Var2));
        this.i = icd.b(1, 0, 2, 2);
        this.j = icd.b(0, Integer.MAX_VALUE, 2, 1);
        this.k = new AtomicBoolean(false);
        this.l = new ArrayList();
        this.m = new CopyOnWriteArrayList();
        xs7.E(contextScopeA, null, null, new vr0(this, null), 3);
    }
}
