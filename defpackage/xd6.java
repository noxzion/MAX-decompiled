package defpackage;

import android.os.Handler;

/* loaded from: classes.dex */
public final class xd6 implements Runnable, xi4 {
    public final /* synthetic */ int a = 0;
    public final Runnable b;
    public volatile boolean c;
    public final Object o;

    public xd6(Handler handler, Runnable runnable) {
        this.o = handler;
        this.b = runnable;
    }

    @Override // defpackage.xi4
    public final void f() {
        switch (this.a) {
            case 0:
                ((Handler) this.o).removeCallbacks(this);
                this.c = true;
                break;
            default:
                this.c = true;
                ((omc) this.o).f();
                break;
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        switch (this.a) {
        }
        return this.c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    this.b.run();
                    return;
                } catch (Throwable th) {
                    xs7.F(th);
                    return;
                }
            default:
                if (this.c) {
                    return;
                }
                try {
                    this.b.run();
                    return;
                } catch (Throwable th2) {
                    f();
                    xs7.F(th2);
                    throw th2;
                }
        }
    }

    public xd6(Runnable runnable, omc omcVar) {
        this.b = runnable;
        this.o = omcVar;
    }
}
