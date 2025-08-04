package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import ru.ok.tamtam.exception.ApiArgumentValidateException;

/* loaded from: classes2.dex */
public final class ldf implements vj1 {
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
    public boolean z0;

    public ldf(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7, t97 t97Var8, t97 t97Var9, t97 t97Var10) {
        this.a = t97Var10;
        this.b = t97Var;
        this.c = t97Var2;
        this.o = t97Var3;
        this.X = t97Var4;
        this.Y = t97Var5;
        this.Z = t97Var6;
        this.w0 = t97Var7;
        this.x0 = t97Var8;
        this.y0 = t97Var9;
        ((ep1) ((so1) t97Var9.getValue())).d(this);
    }

    public final void a() {
        xi4 xi4Var;
        udd.q("ldf", "onAppGoesBackground");
        this.z0 = false;
        if (((zy9) this.b.getValue()).d()) {
            if (((ep1) ((so1) this.y0.getValue())).q()) {
                udd.q("ldf", "ignore onAppGoesBackground due to active call");
                return;
            }
            pva pvaVar = (pva) this.c.getValue();
            pvaVar.getClass();
            udd.q("pva", "stopInteractivePings");
            ((gy9) ((pk) pvaVar.a.getValue())).H(false);
            xi4 xi4Var2 = pvaVar.f;
            if (xi4Var2 != null && !xi4Var2.h() && (xi4Var = pvaVar.f) != null) {
                xi4Var.f();
            }
            q2b q2bVar = (q2b) this.o.getValue();
            AtomicBoolean atomicBoolean = q2bVar.z0;
            if (atomicBoolean.get()) {
                q2bVar.g();
                atomicBoolean.set(false);
            }
            q2bVar.y0.o1(q2bVar, q2b.A0[0], null);
            ((eha) this.Y.getValue()).getClass();
            Iterator it = eha.b.entrySet().iterator();
            while (it.hasNext()) {
                cha chaVar = (cha) ((Map.Entry) it.next()).getValue();
                if (chaVar.a.isEmpty()) {
                    xi4 xi4Var3 = chaVar.b;
                    if (xi4Var3 != null && !xi4Var3.h()) {
                        xi4Var3.f();
                    }
                    it.remove();
                }
            }
            eha.c.clear();
            ((ybe) ((qbe) this.Z.getValue())).e(false);
            ((ed5) this.w0.getValue()).b.getClass();
        }
    }

    public final void b(boolean z) {
        int iOrdinal;
        udd.p("ldf", "onAppGoesForeground forceContactSync = %b", Boolean.valueOf(z));
        t97 t97Var = this.a;
        ((dce) t97Var.getValue()).f(false);
        t97 t97Var2 = this.x0;
        ((ed3) t97Var2.getValue()).invalidate();
        if (!this.z0 && ((ep1) ((so1) this.y0.getValue())).r()) {
            udd.q("ldf", "ignore onAppGoesForeground due to incoming call.");
            return;
        }
        this.z0 = true;
        ((ybe) ((qbe) this.Z.getValue())).e(true);
        if (!((ed3) t97Var2.getValue()).a() && t97Var.a()) {
            ((dce) t97Var.getValue()).i();
        }
        ((dce) t97Var.getValue()).f(false);
        ((pva) this.c.getValue()).b();
        if (((zy9) this.b.getValue()).d()) {
            q2b q2bVar = (q2b) this.o.getValue();
            q2bVar.z0.set(true);
            if (((zy9) q2bVar.Y.getValue()).d()) {
                pk pkVar = (pk) q2bVar.Z.getValue();
                long jE = ((lqc) q2bVar.e()).e("user.presenceLastSync", 0L);
                gy9 gy9Var = (gy9) pkVar;
                gy9Var.getClass();
                if (jE < 0 && (iOrdinal = gy9Var.y().ordinal()) != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            throw new ApiArgumentValidateException("invalid last sync time");
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    udd.s(gy9Var.a, "invalid last sync time", new ApiArgumentValidateException("invalid last sync time"));
                    gy9.v(gy9Var, new sm3(((j2b) gy9Var.z()).a.n(), null, jE));
                }
            }
            if (z) {
                ((voa) ((noa) this.X.getValue())).c();
            }
        }
    }

    @Override // defpackage.vj1
    public final void j() {
        if (this.z0) {
            return;
        }
        a();
        udd.q("ldf", "Call was ended. Stop ping activity state.");
    }

    @Override // defpackage.vj1
    public final void onCallAccepted() {
        if (this.z0) {
            return;
        }
        b(false);
        udd.q("ldf", "Call was accepted. Start ping activity state.");
    }
}
