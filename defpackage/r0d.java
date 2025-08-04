package defpackage;

import android.os.SystemClock;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.apache.http.HttpStatus;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class r0d extends c0d implements tna, km7 {
    public final String X = r0d.class.getName();
    public long Y;
    public c97 Z;
    public final long b;
    public final long c;
    public final boolean o;

    public r0d(long j, long j2, boolean z) {
        this.b = j;
        this.c = j2;
        this.o = z;
    }

    @Override // defpackage.km7
    public final void U0() {
        udd.q(this.X, "onServiceNotAvailable, fail task");
        l().c(this);
        tic.a(new q0d(this, 0), ((nbe) q()).a(), null, new lv1(29, this), null);
        tic.b(this.Z);
        y();
    }

    @Override // defpackage.tna
    public final int e() {
        vo8 vo8VarQ = n().q(this.c);
        if (vo8VarQ != null) {
            return (vo8VarQ.z0 == ls8.DELETED || !vo8VarQ.x()) ? 3 : 1;
        }
        return 3;
    }

    @Override // defpackage.tna
    public final void f() {
        udd.q(this.X, "onMaxFailCount: remove task, mark message as error");
        tic.b(this.Z);
        vo8 vo8VarQ = n().q(this.c);
        if (vo8VarQ != null) {
            n().x(vo8VarQ, bp8.w0);
            l().c(this);
            r().d(this.b);
        }
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.LocationRequest locationRequest = new Tasks.LocationRequest();
        locationRequest.requestId = this.b;
        locationRequest.messageId = this.c;
        locationRequest.liveLocation = this.o;
        return gr8.toByteArray(locationRequest);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.b;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.R0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.km7
    public final void p1(dm7 dm7Var) {
        int i;
        String str = this.X;
        udd.p(str, "onLocation: %s", dm7Var);
        if (this.o) {
            z(dm7Var);
            return;
        }
        d0d d0dVar = this.a;
        if (d0dVar == null) {
            d0dVar = null;
        }
        ((rf4) d0dVar.d.getValue()).getClass();
        if (SystemClock.elapsedRealtime() - this.Y > 30000) {
            udd.q(str, "onLocation: accuracy timeout reached, use minRequiredAccuracy");
            i = HttpStatus.SC_MULTIPLE_CHOICES;
        } else {
            i = 30;
        }
        float f = i;
        float f2 = dm7Var.o;
        if (f2 < f) {
            z(dm7Var);
        } else {
            udd.p(str, "onLocation: accuracy %f is not enough, continue listening for location updates", Float.valueOf(f2));
        }
    }

    @Override // defpackage.c0d
    public final void x() {
        udd.q(this.X, "Process request location for message: " + this.c);
        d0d d0dVar = this.a;
        if (d0dVar == null) {
            d0dVar = null;
        }
        ((rf4) d0dVar.d.getValue()).getClass();
        this.Y = SystemClock.elapsedRealtime();
        l().b(this);
        tic.b(this.Z);
        if (this.o) {
            return;
        }
        long j = 60000;
        q0d q0dVar = new q0d(this, 1);
        ea6 ea6Var = new ea6(26, this);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        qmc qmcVarA = cnc.a();
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(qmcVarA, "scheduler is null");
        rt9 rt9Var = rt9.a;
        gf6 gf6Var = z3d.j;
        c97 c97Var = new c97(new lpa(16), ea6Var, z3d.i);
        Objects.requireNonNull(c97Var, "observer is null");
        try {
            jt9 jt9Var = new jt9(c97Var, gf6Var, gf6Var, q0dVar);
            Objects.requireNonNull(jt9Var, "observer is null");
            try {
                rt9Var.a(new ft9(new zyc(jt9Var), j, timeUnit, qmcVarA.a()));
                this.Z = c97Var;
            } catch (NullPointerException e) {
                throw e;
            } catch (Throwable th) {
                ek8.a0(th);
                xs7.F(th);
                NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                nullPointerException.initCause(th);
                throw nullPointerException;
            }
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Throwable th2) {
            ek8.a0(th2);
            xs7.F(th2);
            NullPointerException nullPointerException2 = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException2.initCause(th2);
            throw nullPointerException2;
        }
    }

    public final void y() {
        String str = this.X;
        udd.q(str, "Reach max timeout");
        l().c(this);
        r().d(this.b);
        to8 to8VarN = n();
        long j = this.c;
        vo8 vo8VarQ = to8VarN.q(j);
        if (vo8VarQ != null) {
            if (vo8VarQ.z0 == ls8.DELETED) {
                return;
            }
            o10 o10VarA = vo8VarQ.a(j10.B0);
            long j2 = vo8VarQ.x0;
            if (o10VarA == null) {
                udd.s(str, "Reach max timeout: WTF, no location attach in message", null);
                to8 to8VarN2 = n();
                to8VarN2.getClass();
                to8VarN2.c(j2, Collections.singletonList(Long.valueOf(j)));
                t().c(new l89(j2, Collections.singletonList(Long.valueOf(j)), null));
                return;
            }
            n().x(vo8VarQ, bp8.w0);
            n().u(vo8VarQ, o10VarA.q, g10.b);
            t().c(new ove(vo8VarQ.x0, this.c, 0));
            t52 t52VarB = b();
            if (t52VarB.k.contains(Long.valueOf(j2))) {
                return;
            }
            m().d(vo8VarQ.x0, vo8VarQ.o, this.c);
        }
    }

    public final void z(dm7 dm7Var) {
        udd.p(this.X, "onSuccess: %s", dm7Var);
        tic.b(this.Z);
        l().c(this);
        wwc wwcVar = tic.a;
        tic.a(new sz(this, 11, dm7Var), (qmc) wwcVar.b, null, new mv4(22, this), null);
    }
}
