package defpackage;

import android.view.Surface;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class yic implements nr6 {
    public final Surface X;
    public pw5 Y;
    public final nr6 o;
    public final Object a = new Object();
    public int b = 0;
    public boolean c = false;
    public final op6 Z = new op6(1, this);

    public yic(nr6 nr6Var) {
        this.o = nr6Var;
        this.X = nr6Var.getSurface();
    }

    public final void a() {
        synchronized (this.a) {
            try {
                this.c = true;
                this.o.h();
                if (this.b == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nr6
    public final lr6 c() {
        pp6 pp6Var;
        synchronized (this.a) {
            lr6 lr6VarC = this.o.c();
            if (lr6VarC != null) {
                this.b++;
                pp6Var = new pp6(lr6VarC);
                pp6Var.a(this.Z);
            } else {
                pp6Var = null;
            }
        }
        return pp6Var;
    }

    @Override // defpackage.nr6
    public final void close() {
        synchronized (this.a) {
            try {
                Surface surface = this.X;
                if (surface != null) {
                    surface.release();
                }
                this.o.close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.nr6
    public final int f() {
        int iF;
        synchronized (this.a) {
            iF = this.o.f();
        }
        return iF;
    }

    @Override // defpackage.nr6
    public final int getHeight() {
        int height;
        synchronized (this.a) {
            height = this.o.getHeight();
        }
        return height;
    }

    @Override // defpackage.nr6
    public final Surface getSurface() {
        Surface surface;
        synchronized (this.a) {
            surface = this.o.getSurface();
        }
        return surface;
    }

    @Override // defpackage.nr6
    public final int getWidth() {
        int width;
        synchronized (this.a) {
            width = this.o.getWidth();
        }
        return width;
    }

    @Override // defpackage.nr6
    public final void h() {
        synchronized (this.a) {
            this.o.h();
        }
    }

    @Override // defpackage.nr6
    public final void j(mr6 mr6Var, Executor executor) {
        synchronized (this.a) {
            this.o.j(new w48(this, 29, mr6Var), executor);
        }
    }

    @Override // defpackage.nr6
    public final int l() {
        int iL;
        synchronized (this.a) {
            iL = this.o.l();
        }
        return iL;
    }

    @Override // defpackage.nr6
    public final lr6 n() {
        pp6 pp6Var;
        synchronized (this.a) {
            lr6 lr6VarN = this.o.n();
            if (lr6VarN != null) {
                this.b++;
                pp6Var = new pp6(lr6VarN);
                pp6Var.a(this.Z);
            } else {
                pp6Var = null;
            }
        }
        return pp6Var;
    }
}
