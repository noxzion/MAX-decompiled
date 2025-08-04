package defpackage;

/* loaded from: classes2.dex */
public final class x99 {
    public static final /* synthetic */ k77[] i;
    public final ou3 a;
    public final pae b;
    public final zqd c;
    public final i26 d;
    public final t97 e;
    public final grd f;
    public final t0c g;
    public final e3 h;

    static {
        hc9 hc9Var = new hc9(x99.class, "newSelectionJob", "getNewSelectionJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        i = new k77[]{hc9Var};
    }

    public x99(t97 t97Var, ou3 ou3Var, pae paeVar, zqd zqdVar, zv zvVar) {
        this.a = ou3Var;
        this.b = paeVar;
        this.c = zqdVar;
        this.d = zvVar;
        this.e = t97Var;
        grd grdVarA = hrd.a(new r99());
        this.f = grdVarA;
        this.g = new t0c(grdVarA);
        this.h = hwf.t();
    }

    public static kea a(zm8 zm8Var) {
        int iOrdinal = zm8Var.ordinal();
        if (iOrdinal == 0) {
            return new kea(a7a.v, c7a.l, phc.Z1);
        }
        if (iOrdinal == 1) {
            return new kea(a7a.q, c7a.e, phc.u);
        }
        if (iOrdinal == 4) {
            return new kea(a7a.y, c7a.o, phc.Q1);
        }
        if (iOrdinal == 5) {
            return new kea(a7a.s, c7a.i, phc.x);
        }
        if (iOrdinal == 7) {
            return new kea(a7a.x, c7a.n, phc.D1);
        }
        if (iOrdinal != 8) {
            return null;
        }
        return new kea(a7a.C, c7a.s, phc.B1);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.io.Serializable b(java.util.Set r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.s99
            if (r0 == 0) goto L13
            r0 = r6
            s99 r0 = (defpackage.s99) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x0 = r1
            goto L18
        L13:
            s99 r0 = new s99
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.Z
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.x0
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            lg7 r4 = r0.Y
            lg7 r5 = r0.X
            x99 r0 = r0.o
            defpackage.wx3.H(r6)
            goto L57
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            defpackage.wx3.H(r6)
            lg7 r6 = defpackage.hwf.c()
            t97 r2 = r4.e
            java.lang.Object r2 = r2.getValue()
            gn8 r2 = (defpackage.gn8) r2
            r0.o = r4
            r0.X = r6
            r0.Y = r6
            r0.x0 = r3
            java.io.Serializable r5 = r2.e(r5, r0)
            if (r5 != r1) goto L53
            return r1
        L53:
            r0 = r4
            r4 = r6
            r6 = r5
            r5 = r4
        L57:
            java.util.Collection r6 = (java.util.Collection) r6
            r4.addAll(r6)
            lg7 r4 = defpackage.hwf.a(r5)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6 = 0
            java.util.ListIterator r4 = r4.listIterator(r6)
        L6a:
            r6 = r4
            jg7 r6 = (defpackage.jg7) r6
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L86
            java.lang.Object r6 = r6.next()
            zm8 r6 = (defpackage.zm8) r6
            r0.getClass()
            kea r6 = a(r6)
            if (r6 == 0) goto L6a
            r5.add(r6)
            goto L6a
        L86:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x99.b(java.util.Set, kotlin.coroutines.Continuation):java.io.Serializable");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.io.Serializable c(one.me.messages.list.loader.MessageModel r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.t99
            if (r0 == 0) goto L13
            r0 = r7
            t99 r0 = (defpackage.t99) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x0 = r1
            goto L18
        L13:
            t99 r0 = new t99
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.Z
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.x0
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            lg7 r5 = r0.Y
            lg7 r6 = r0.X
            x99 r0 = r0.o
            defpackage.wx3.H(r7)
            goto L5e
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            defpackage.wx3.H(r7)
            if (r6 != 0) goto L3d
            hw4 r5 = defpackage.hw4.a
            return r5
        L3d:
            lg7 r7 = defpackage.hwf.c()
            t97 r2 = r5.e
            java.lang.Object r2 = r2.getValue()
            gn8 r2 = (defpackage.gn8) r2
            r0.o = r5
            r0.X = r7
            r0.Y = r7
            r0.x0 = r3
            long r3 = r6.a
            java.io.Serializable r6 = r2.d(r3, r0)
            if (r6 != r1) goto L5a
            return r1
        L5a:
            r0 = r5
            r5 = r7
            r7 = r6
            r6 = r5
        L5e:
            java.util.Collection r7 = (java.util.Collection) r7
            r5.addAll(r7)
            lg7 r5 = defpackage.hwf.a(r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r7 = 0
            java.util.ListIterator r5 = r5.listIterator(r7)
        L71:
            r7 = r5
            jg7 r7 = (defpackage.jg7) r7
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L8d
            java.lang.Object r7 = r7.next()
            zm8 r7 = (defpackage.zm8) r7
            r0.getClass()
            kea r7 = a(r7)
            if (r7 == 0) goto L71
            r6.add(r7)
            goto L71
        L8d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x99.c(one.me.messages.list.loader.MessageModel, kotlin.coroutines.Continuation):java.io.Serializable");
    }

    public final boolean d() {
        return !((r99) this.g.a.getValue()).a.isEmpty();
    }

    public final void e(long j) {
        qod qodVarD = xs7.D(this.a, ((n3a) this.b).a(), ru3.b, new v99(j, this, null));
        this.h.o1(this, i[0], qodVarD);
    }
}
