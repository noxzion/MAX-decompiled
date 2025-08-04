package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class wf implements vf {
    public Object Y;
    public Object Z;
    public boolean a;
    public long b;
    public Object c;
    public Object o = "";
    public Object X = wt0.DEFAULT;

    @Override // defpackage.vf
    public void B(Rect rect) {
        vf vfVar = (vf) this.c;
        if (vfVar != null) {
            vfVar.B(rect);
        }
    }

    @Override // defpackage.vf
    public int F() {
        vf vfVar = (vf) this.c;
        if (vfVar == null) {
            return -1;
        }
        return vfVar.F();
    }

    @Override // defpackage.vf
    public void G(hs1 hs1Var) {
        vf vfVar = (vf) this.c;
        if (vfVar != null) {
            vfVar.G(hs1Var);
        }
    }

    @Override // defpackage.vf
    public boolean H(Drawable drawable, Canvas canvas, int i) {
        this.b = ((b69) this.o).now();
        boolean z = false;
        vf vfVar = (vf) this.c;
        if (vfVar != null && vfVar.H(drawable, canvas, i)) {
            z = true;
        }
        b();
        return z;
    }

    @Override // defpackage.gg
    public int I() {
        vf vfVar = (vf) this.c;
        if (vfVar == null) {
            return 0;
        }
        return vfVar.I();
    }

    @Override // defpackage.vf
    public void a(int i) {
        vf vfVar = (vf) this.c;
        if (vfVar != null) {
            vfVar.a(i);
        }
    }

    public synchronized void b() {
        if (!this.a) {
            this.a = true;
            ((ScheduledExecutorService) this.X).schedule((re) this.Z, 1000L, TimeUnit.MILLISECONDS);
        }
    }

    @Override // defpackage.gg
    public int c() {
        vf vfVar = (vf) this.c;
        if (vfVar == null) {
            return 0;
        }
        return vfVar.c();
    }

    @Override // defpackage.vf
    public void clear() {
        vf vfVar = (vf) this.c;
        if (vfVar != null) {
            vfVar.clear();
        }
    }

    @Override // defpackage.vf
    public void h(ColorFilter colorFilter) {
        vf vfVar = (vf) this.c;
        if (vfVar != null) {
            vfVar.h(colorFilter);
        }
    }

    @Override // defpackage.gg
    public int i() {
        vf vfVar = (vf) this.c;
        if (vfVar == null) {
            return 0;
        }
        return vfVar.i();
    }

    @Override // defpackage.gg
    public int o(int i) {
        vf vfVar = (vf) this.c;
        if (vfVar == null) {
            return 0;
        }
        return vfVar.o(i);
    }

    @Override // defpackage.vf
    public int s() {
        vf vfVar = (vf) this.c;
        if (vfVar == null) {
            return -1;
        }
        return vfVar.s();
    }
}
