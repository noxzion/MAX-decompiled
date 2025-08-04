package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class yl6 implements xi4, bm6 {
    public final bw9 X;
    public long Z;
    public final t97 a;
    public final File c;
    public final omc o;
    public final AtomicBoolean Y = new AtomicBoolean();
    public final String b = "";

    public yl6(bw9 bw9Var, r7e r7eVar, File file, omc omcVar) {
        this.a = r7eVar;
        this.c = file;
        this.o = omcVar;
        this.X = bw9Var;
    }

    @Override // defpackage.bm6
    public final void a() {
        if (this.Y.get()) {
            return;
        }
        this.o.b(new wl6(this, 1));
    }

    @Override // defpackage.bm6
    public final void b() {
        if (this.Y.get()) {
            return;
        }
        this.o.b(new wl6(this, 0));
    }

    public final void c(boolean z) {
        if (this.Y.compareAndSet(false, true)) {
            omc omcVar = this.o;
            if (!omcVar.h()) {
                omcVar.f();
            }
            if (z) {
                udd.q("zl6", "cancelDownload");
                ((em6) this.a.getValue()).a(this.c, null);
            }
        }
    }

    @Override // defpackage.bm6
    public final void d() {
    }

    @Override // defpackage.bm6
    public final void e(File file) {
        if (this.Y.get()) {
            return;
        }
        this.o.b(new zo5(this, 3, file));
    }

    @Override // defpackage.xi4
    public final void f() {
        c(true);
    }

    @Override // defpackage.bm6
    public final String getDownloadContext() {
        return this.c.getAbsolutePath();
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.Y.get();
    }

    @Override // defpackage.bm6
    public final void j() {
        if (this.Y.get()) {
            return;
        }
        this.o.b(new wl6(this, 2));
    }

    @Override // defpackage.bm6
    public final void k(float f, long j) {
        if (this.Y.get()) {
            return;
        }
        this.o.b(new xl6(this, f, j, 0));
    }
}
