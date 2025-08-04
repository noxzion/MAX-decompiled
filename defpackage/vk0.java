package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class vk0 implements ck8 {
    public final long a;
    public final ch2 b;
    public final pae c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final ContextScope g;
    public final grd h;
    public final t0c i;
    public final grd j;
    public final t0c k;
    public final AtomicLong l;
    public final AtomicBoolean m;

    public vk0(long j, ch2 ch2Var, pae paeVar, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = j;
        this.b = ch2Var;
        this.c = paeVar;
        this.d = t97Var3;
        this.e = t97Var2;
        this.f = t97Var;
        n3a n3aVar = (n3a) paeVar;
        ContextScope contextScopeA = n1g.a(n3aVar.b());
        this.g = contextScopeA;
        grd grdVarA = hrd.a(hw4.a);
        this.h = grdVarA;
        this.i = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(null);
        this.j = grdVarA2;
        grd grdVarA3 = hrd.a(null);
        this.k = new t0c(grdVarA3);
        this.l = new AtomicLong(0L);
        this.m = new AtomicBoolean(false);
        xs7.E(contextScopeA, null, null, new pk0(t97Var, this, t97Var4, null), 3);
        ez3.N(ez3.J(new ck5(new bc(ez3.z(ez3.x(grdVarA2, 200L)), 3, this), new zv(2, grdVarA3, mc9.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 1), 5), n3aVar.b()), contextScopeA);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.io.Serializable f(defpackage.vk0 r15, java.lang.String r16, long r17, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk0.f(vk0, java.lang.String, long, kotlin.coroutines.Continuation):java.io.Serializable");
    }

    @Override // defpackage.ck8
    public final void a(String str) {
        this.j.setValue(str);
    }

    @Override // defpackage.ck8
    public final pj5 b() {
        return this.k;
    }

    @Override // defpackage.ck8
    public final boolean c() {
        return (this.l.get() == -1 && this.m.get()) ? false : true;
    }

    @Override // defpackage.ck8
    public final t0c d() {
        return this.i;
    }

    @Override // defpackage.ck8
    public final void e() {
        if (this.m.compareAndSet(false, true)) {
            xs7.E(this.g, null, null, new tk0(this, null), 3).invokeOnCompletion(new l(13, this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(java.util.ArrayList r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.rk0
            if (r0 == 0) goto L13
            r0 = r9
            rk0 r0 = (defpackage.rk0) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            rk0 r0 = new rk0
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.wx3.H(r9)
            goto L73
        L27:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L2f:
            defpackage.wx3.H(r9)
            pae r9 = r7.c
            n3a r9 = (defpackage.n3a) r9
            ju3 r9 = r9.a()
            if (r9 != 0) goto L3e
            hu3 r9 = r0.b
        L3e:
            kotlinx.coroutines.internal.ContextScope r9 = defpackage.n1g.a(r9)
            java.util.ArrayList r2 = new java.util.ArrayList
            r4 = 10
            int r4 = defpackage.q23.H(r8, r4)
            r2.<init>(r4)
            java.util.Iterator r8 = r8.iterator()
        L51:
            boolean r4 = r8.hasNext()
            if (r4 == 0) goto L6a
            java.lang.Object r4 = r8.next()
            qk0 r5 = new qk0
            r6 = 0
            r5.<init>(r4, r6, r7)
            r4 = 3
            zc4 r4 = defpackage.xs7.d(r9, r6, r5, r4)
            r2.add(r4)
            goto L51
        L6a:
            r0.Y = r3
            java.lang.Object r9 = defpackage.lp.c(r2, r0)
            if (r9 != r1) goto L73
            return r1
        L73:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.List r7 = defpackage.o23.T(r9)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk0.g(java.util.ArrayList, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
