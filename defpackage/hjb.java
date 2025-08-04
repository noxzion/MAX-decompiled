package defpackage;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class hjb implements pp7 {
    public final t97 A0;
    public final ContextScope B0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0;

    public hjb(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7, t97 t97Var8, t97 t97Var9, t97 t97Var10, t97 t97Var11, t97 t97Var12, pae paeVar, ku3 ku3Var) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.o = t97Var4;
        this.X = t97Var5;
        this.Y = t97Var6;
        this.Z = t97Var7;
        this.w0 = t97Var8;
        this.x0 = t97Var9;
        this.y0 = t97Var10;
        this.z0 = t97Var11;
        this.A0 = t97Var12;
        this.B0 = n1g.a(((n3a) paeVar).b().limitedParallelism(1, "push").plus(ku3Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(defpackage.hjb r4, defpackage.cb5 r5, defpackage.oa5 r6, kotlin.coroutines.Continuation r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof defpackage.fjb
            if (r0 == 0) goto L16
            r0 = r7
            fjb r0 = (defpackage.fjb) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.Y = r1
            goto L1b
        L16:
            fjb r0 = new fjb
            r0.<init>(r4, r7)
        L1b:
            java.lang.Object r7 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            defpackage.wx3.H(r7)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c
            goto L51
        L2a:
            r4 = move-exception
            goto L4a
        L2c:
            r4 = move-exception
            goto L54
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            defpackage.wx3.H(r7)
            t97 r4 = r4.x0     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c
            mr9 r4 = (defpackage.mr9) r4     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c
            r0.Y = r3     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c
            java.lang.Object r4 = r4.f(r5, r6, r0)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c
            if (r4 != r1) goto L51
            goto L53
        L4a:
            java.lang.String r5 = "hjb"
            java.lang.String r6 = "notifyTracker: failed"
            defpackage.udd.s(r5, r6, r4)
        L51:
            jue r1 = defpackage.jue.a
        L53:
            return r1
        L54:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hjb.b(hjb, cb5, oa5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.pp7
    public final void a() {
        lp.e(this.B0.getCoroutineContext(), new CancellationException("logout"));
    }

    public final boolean c() {
        if (!((rf4) this.b.getValue()).d()) {
            t97 t97Var = this.a;
            if (!((ad3) t97Var.getValue()).e() && ((((ad3) t97Var.getValue()).d() && ((ad3) t97Var.getValue()).a().g()) || ((ad3) t97Var.getValue()).c())) {
                return false;
            }
        }
        return true;
    }

    public final boolean d(long j, long j2) {
        kp0 kp0VarC = ((zy9) this.z0.getValue()).c();
        boolean z = kp0VarC.b;
        boolean z2 = kp0VarC.a;
        if (z2 && !z) {
            return false;
        }
        udd.T("hjb", "onMessagePush: skipped (authorized=" + z2 + ", external=" + z + "), chatServerId=" + j + ", messageId=" + j2, new Object[0]);
        return true;
    }

    public final void e(cb5 cb5Var, oa5 oa5Var) {
        long j = cb5Var.a;
        long j2 = cb5Var.b;
        if (d(j, j2)) {
            return;
        }
        StringBuilder sbK = hr1.k(j, "onMessagePush: chatServerId=", ", messageId=");
        sbK.append(j2);
        udd.q("hjb", sbK.toString());
        xs7.E(this.B0, null, null, new gjb(this, cb5Var, oa5Var, null), 3);
        f(false, c());
    }

    public final void f(boolean z, boolean z2) {
        udd.q("hjb", "onPush: callPush=" + z + ", forceConnection=" + z2);
        t97 t97Var = this.c;
        ((j2b) ((g2b) t97Var.getValue())).a.k("app.last.firebase_push_time", Long.valueOf(System.currentTimeMillis()));
        if (z2) {
            ((j2b) ((g2b) t97Var.getValue())).a.w(true);
            ((gy9) ((pk) this.Z.getValue())).H(((rf4) this.b.getValue()).d());
            ((gee) this.X.getValue()).a();
        }
        ((bd) this.Y.getValue()).f("ACTION_FCM_PUSH");
    }
}
