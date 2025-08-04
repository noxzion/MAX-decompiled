package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class b92 implements v72, pp7 {
    public static final String O0 = m7c.a(b92.class).b();
    public final t97 A0;
    public final ajb B0;
    public qod C0;
    public qod D0;
    public c97 E0;
    public final r7e F0;
    public final tc9 G0;
    public volatile ep5 H0;
    public final AtomicBoolean I0;
    public final ConcurrentHashMap J0;
    public final r7e K0;
    public qod L0;
    public g37 M0;
    public final AtomicBoolean N0;
    public final grd X;
    public final hu3 Y;
    public final ContextScope Z;
    public final t97 a;
    public final r7e b;
    public final t97 c;
    public final t97 o;
    public final t97 w0;
    public ConcurrentHashMap x0;
    public final HashMap y0;
    public final t97 z0;

    public b92(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, tt0 tt0Var, t97 t97Var6, t97 t97Var7, g15 g15Var, t97 t97Var8) {
        this.a = t97Var6;
        r7e r7eVar = new r7e(new xq(9, t97Var3));
        this.b = r7eVar;
        this.c = t97Var2;
        this.o = t97Var8;
        grd grdVarA = hrd.a(null);
        this.X = grdVarA;
        hu3 hu3VarPlus = ((ju3) r7eVar.getValue()).plus(sk9.a);
        this.Y = hu3VarPlus;
        ContextScope contextScopeA = n1g.a(hu3VarPlus.plus(new qj(g15Var)));
        this.Z = contextScopeA;
        this.w0 = ez3.O(2, new xq(10, t97Var));
        this.x0 = new ConcurrentHashMap();
        this.y0 = new HashMap();
        this.z0 = t97Var4;
        this.A0 = t97Var5;
        this.B0 = new ajb();
        final int i = 0;
        this.F0 = new r7e(new s16(this) { // from class: w72
            public final /* synthetic */ b92 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return new hdc("all.chat.folder", ((g5a) this.b.c.getValue()).a.getString(cic.e0), (String) null, 0, (Set) qw4.a, false, false, (List) null, (Long) null, (Map) null, (List) null, (Set) null, 8064);
                    default:
                        String string = UUID.randomUUID().toString();
                        b92 b92Var = this.b;
                        return p23.C(new hdc(string, ((g5a) b92Var.c.getValue()).a.getString(cic.h0), "👤", 0, Collections.singleton(r72.C0), false, false, (List) null, (Long) null, (Map) null, (List) null, (Set) null, 8064), new hdc(UUID.randomUUID().toString(), ((g5a) b92Var.c.getValue()).a.getString(cic.i0), "✉️", 1, z3d.N(r72.Z, r72.w0), false, false, (List) null, (Long) null, (Map) null, (List) null, (Set) null, 8064));
                }
            }
        });
        this.G0 = uc9.a();
        this.I0 = new AtomicBoolean(false);
        this.J0 = new ConcurrentHashMap();
        final int i2 = 1;
        this.K0 = new r7e(new s16(this) { // from class: w72
            public final /* synthetic */ b92 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return new hdc("all.chat.folder", ((g5a) this.b.c.getValue()).a.getString(cic.e0), (String) null, 0, (Set) qw4.a, false, false, (List) null, (Long) null, (Map) null, (List) null, (Set) null, 8064);
                    default:
                        String string = UUID.randomUUID().toString();
                        b92 b92Var = this.b;
                        return p23.C(new hdc(string, ((g5a) b92Var.c.getValue()).a.getString(cic.h0), "👤", 0, Collections.singleton(r72.C0), false, false, (List) null, (Long) null, (Map) null, (List) null, (Set) null, 8064), new hdc(UUID.randomUUID().toString(), ((g5a) b92Var.c.getValue()).a.getString(cic.i0), "✉️", 1, z3d.N(r72.Z, r72.w0), false, false, (List) null, (Long) null, (Map) null, (List) null, (Set) null, 8064));
                }
            }
        });
        this.N0 = new AtomicBoolean(false);
        i();
        h();
        tt0Var.d(new x72(this));
        ez3.N(new ck5(new ik5(grdVarA, 2), new y72(t97Var7, null), 5), contextScopeA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0088 -> B:12:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(defpackage.b92 r7, java.util.ArrayList r8, boolean r9, kotlin.coroutines.Continuation r10) {
        /*
            r7.getClass()
            boolean r0 = r10 instanceof defpackage.s82
            if (r0 == 0) goto L16
            r0 = r10
            s82 r0 = (defpackage.s82) r0
            int r1 = r0.y0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.y0 = r1
            goto L1b
        L16:
            s82 r0 = new s82
            r0.<init>(r7, r10)
        L1b:
            java.lang.Object r10 = r0.w0
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.y0
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.util.Iterator r7 = r0.Z
            java.util.Collection r8 = r0.Y
            java.util.Comparator r9 = r0.X
            b92 r2 = r0.o
            defpackage.wx3.H(r10)
            r6 = r0
            r0 = r8
            r8 = r2
        L34:
            r2 = r6
            goto L8c
        L36:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3e:
            defpackage.wx3.H(r10)
            boolean r10 = r8.isEmpty()
            if (r10 == 0) goto L4a
            hw4 r1 = defpackage.hw4.a
            goto L9c
        L4a:
            if (r9 == 0) goto L4f
            yz r9 = defpackage.t52.J
            goto L51
        L4f:
            yz r9 = defpackage.t52.I
        L51:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r8 = r8.iterator()
            r6 = r8
            r8 = r7
            r7 = r6
        L5d:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L96
            java.lang.Object r2 = r7.next()
            java.lang.Number r2 = (java.lang.Number) r2
            long r4 = r2.longValue()
            t97 r2 = r8.z0
            java.lang.Object r2 = r2.getValue()
            bv2 r2 = (defpackage.bv2) r2
            r0.o = r8
            r0.X = r9
            r0.Y = r10
            r0.Z = r7
            r0.y0 = r3
            aw2 r2 = (defpackage.aw2) r2
            java.lang.Object r2 = r2.k(r4, r0)
            if (r2 != r1) goto L88
            goto L9c
        L88:
            r6 = r0
            r0 = r10
            r10 = r2
            goto L34
        L8c:
            i22 r10 = (defpackage.i22) r10
            if (r10 == 0) goto L93
            r0.add(r10)
        L93:
            r10 = r0
            r0 = r2
            goto L5d
        L96:
            java.util.List r10 = (java.util.List) r10
            java.util.List r1 = defpackage.o23.m0(r10, r9)
        L9c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b92.b(b92, java.util.ArrayList, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object j(b92 b92Var, List list, boolean z, Continuation continuation) {
        b92Var.getClass();
        Object objF = n1g.f(new t82(b92Var, list, z, null, null), continuation);
        return objF == pu3.a ? objF : jue.a;
    }

    @Override // defpackage.pp7
    public final void a() throws Throwable {
        udd.q(O0, "onLogout");
        this.X.m(null, hw4.a);
        qod qodVar = this.L0;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        qod qodVar2 = this.C0;
        if (qodVar2 != null) {
            qodVar2.cancel((CancellationException) null);
        }
        qod qodVar3 = this.D0;
        if (qodVar3 != null) {
            qodVar3.cancel((CancellationException) null);
        }
        c97 c97Var = this.E0;
        if (c97Var != null) {
            bj4.a(c97Var);
        }
        this.x0.clear();
        this.y0.clear();
        xs7.M(bw4.a, new n82(this, null));
    }

    public final Object c(String str, Continuation continuation) throws Throwable {
        Object objU = xs7.U(this.Y, new c82(this, str, null), continuation);
        return objU == pu3.a ? objU : jue.a;
    }

    public final Object d(String str, Continuation continuation) {
        boolean zF = hhd.f(str, "all.chat.folder");
        hu3 hu3Var = this.Y;
        return zF ? xs7.U(hu3Var, new f82(this, null), continuation) : xs7.U(hu3Var, new g82(this, str, null), continuation);
    }

    public final udc e() {
        return (udc) this.w0.getValue();
    }

    public final void f(List list, Set set) {
        g37 g37Var = this.M0;
        if (g37Var == null || (g37Var.isCompleted() && !this.N0.get())) {
            this.D0 = xs7.E(this.Z, null, null, new k82(this, list, set, null), 3);
        }
    }

    public final ik5 g() {
        return new ik5(new t0c(this.X), 2);
    }

    public final void h() {
        c97 c97Var = this.E0;
        if (c97Var != null) {
            bj4.a(c97Var);
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ajb ajbVar = this.B0;
        ajbVar.getClass();
        qmc qmcVarA = cnc.a();
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(qmcVarA, "scheduler is null");
        kv9 kv9Var = new kv9(ajbVar, 1L, timeUnit, qmcVarA, true);
        c97 c97Var2 = new c97(new lv1(9, this), z3d.k, z3d.i);
        kv9Var.a(c97Var2);
        this.E0 = c97Var2;
    }

    public final void i() {
        qod qodVar = this.C0;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        udc udcVarE = e();
        udcVarE.getClass();
        sdc sdcVar = new sdc(udcVarE, pec.a(0, "SELECT * FROM chat_folder"), 0);
        this.C0 = ez3.N(new ck5(new zi1(ez3.J(new djc(new yu3(udcVarE.a, new String[]{"chat_folder"}, sdcVar, null)), (ju3) this.b.getValue()), 6), new r82(this, null), 5), this.Z);
    }

    public final void k(long j, i22 i22Var) {
        qod qodVar = this.L0;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        w82 w82Var = new w82(this, j, i22Var, null);
        this.L0 = xs7.E(this.Z, this.Y, null, w82Var, 2);
    }
}
