package defpackage;

import java.util.concurrent.locks.ReentrantLock;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class vk9 extends xk9 {
    public static final /* synthetic */ k77[] i;
    public final zb9 e;
    public final ReentrantLock f;
    public final e3 g;
    public long h;

    static {
        hc9 hc9Var = new hc9(vk9.class, "job", "getJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        i = new k77[]{hc9Var};
    }

    public vk9(ou3 ou3Var, t97 t97Var) {
        super(ou3Var, t97Var);
        this.e = new zb9((Object) null);
        this.f = new ReentrantLock();
        this.g = hwf.t();
        int i2 = zp4.o;
        this.h = 0L;
        a();
        this.c = xs7.E(ou3Var, null, null, new uk9(this, null), 3);
    }

    public final void d() {
        zb9 zb9Var = this.e;
        if (e()) {
            ReentrantLock reentrantLock = this.f;
            reentrantLock.lock();
            try {
                int i2 = zb9Var.d;
                yzc yzcVar = ((j2b) ((g2b) this.b.getValue())).b;
                yzcVar.getClass();
                if (i2 < ((int) yzcVar.o(PmsKey.f89noncontactmaxchunksize, 10))) {
                    return;
                }
                int i3 = zp4.o;
                long jQ = mt0.Q(System.nanoTime(), eq4.NANOSECONDS);
                if (zp4.c(zp4.g(jQ, this.h), b()) <= 0) {
                    return;
                }
                this.h = jQ;
                zb9 zb9VarH = lp.h(zb9Var);
                zb9Var.c();
                this.g.o1(this, i[0], xs7.E(this.a, null, ru3.b, new tk9(this, zb9VarH, null), 1));
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public final boolean e() {
        if (zp4.c(b(), 0L) > 0) {
            yzc yzcVar = ((j2b) ((g2b) this.b.getValue())).b;
            yzcVar.getClass();
            if (((int) yzcVar.o(PmsKey.f89noncontactmaxchunksize, 10)) > 0) {
                return true;
            }
        }
        return false;
    }
}
