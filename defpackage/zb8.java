package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* loaded from: classes.dex */
public final class zb8 implements c28, d28 {
    public final Object X;
    public Object Y;
    public final /* synthetic */ int a;
    public boolean b;
    public long c;
    public long o;

    public zb8(vp6 vp6Var) {
        this.a = 0;
        this.X = new Handler(Looper.getMainLooper());
        this.Y = vp6Var;
    }

    public void a(long j) {
        switch (this.a) {
            case 2:
                this.c = j;
                if (this.b) {
                    ((y7e) this.X).getClass();
                    this.o = SystemClock.elapsedRealtime();
                    break;
                }
                break;
            default:
                this.c = j;
                if (this.b) {
                    ((z7e) this.X).getClass();
                    this.o = SystemClock.elapsedRealtime();
                    break;
                }
                break;
        }
    }

    public void b() {
        switch (this.a) {
            case 2:
                if (!this.b) {
                    ((y7e) this.X).getClass();
                    this.o = SystemClock.elapsedRealtime();
                    this.b = true;
                    break;
                }
                break;
            default:
                if (!this.b) {
                    ((z7e) this.X).getClass();
                    this.o = SystemClock.elapsedRealtime();
                    this.b = true;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.c28
    public vxa d() {
        return (vxa) this.Y;
    }

    @Override // defpackage.c28, defpackage.d28
    public long e() {
        switch (this.a) {
            case 2:
                long j = this.c;
                if (!this.b) {
                    return j;
                }
                ((y7e) this.X).getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.o;
                return j + (((vxa) this.Y).a == 1.0f ? mze.D(jElapsedRealtime) : jElapsedRealtime * r6.c);
            default:
                long j2 = this.c;
                if (!this.b) {
                    return j2;
                }
                ((z7e) this.X).getClass();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - this.o;
                return j2 + (((wxa) this.Y).a == 1.0f ? oze.S(jElapsedRealtime2) : jElapsedRealtime2 * r6.c);
        }
    }

    @Override // defpackage.d28
    public void f(wxa wxaVar) {
        if (this.b) {
            a(e());
        }
        this.Y = wxaVar;
    }

    @Override // defpackage.c28
    public void g(vxa vxaVar) {
        if (this.b) {
            a(e());
        }
        this.Y = vxaVar;
    }

    @Override // defpackage.d28
    /* renamed from: d */
    public wxa mo1d() {
        return (wxa) this.Y;
    }

    public zb8(y7e y7eVar) {
        this.a = 2;
        this.X = y7eVar;
        this.Y = vxa.o;
    }

    public zb8(z7e z7eVar) {
        this.a = 3;
        this.X = z7eVar;
        this.Y = wxa.d;
    }

    public zb8(boolean z, long j, long j2, u16 u16Var, u16 u16Var2) {
        this.a = 1;
        this.b = z;
        this.c = j;
        this.o = j2;
        this.X = u16Var;
        this.Y = u16Var2;
    }
}
