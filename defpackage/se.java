package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* loaded from: classes.dex */
public final class se extends Drawable implements Animatable, en4 {
    public static final j06 E0 = new j06();
    public int A0;
    public hd6 C0;
    public final re D0;
    public long X;
    public long Y;
    public int Z;
    public final vf a;
    public final xw2 b;
    public volatile boolean c;
    public long o;
    public long w0;
    public long x0;
    public int y0;
    public final long z0 = 8;
    public volatile j06 B0 = E0;

    public se(wf wfVar) {
        this.a = wfVar;
        hs1 hs1Var = new hs1();
        this.D0 = new re(0, this);
        this.b = new xw2(wfVar);
        wfVar.G(hs1Var);
    }

    @Override // defpackage.en4
    public final void a() {
        vf vfVar = this.a;
        if (vfVar != null) {
            vfVar.clear();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.a == null || this.b == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jMax = this.c ? jUptimeMillis - this.o : (long) Math.max(this.X, 0.0d);
        int iT = this.b.T(jMax);
        if (iT == -1) {
            iT = this.a.c() - 1;
            this.B0.getClass();
            this.c = false;
        } else if (iT == 0 && this.Z != -1 && jUptimeMillis >= this.Y) {
            this.B0.getClass();
        }
        boolean zH = this.a.H(this, canvas, iT);
        if (zH) {
            this.B0.getClass();
            this.Z = iT;
        }
        if (!zH) {
            this.A0++;
            if (m75.a.i(2)) {
                m75.d(se.class, Integer.valueOf(this.A0), "Dropped a frame. Count: %s");
            }
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        if (this.c) {
            long jV = this.b.V(jUptimeMillis2 - this.o);
            if (jV != -1) {
                long j = this.o + jV + this.z0;
                this.Y = j;
                scheduleSelf(this.D0, j);
            } else {
                this.B0.getClass();
                this.c = false;
            }
        }
        this.X = jMax;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        vf vfVar = this.a;
        return vfVar != null ? vfVar.s() : super.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        vf vfVar = this.a;
        return vfVar != null ? vfVar.F() : super.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        vf vfVar = this.a;
        if (vfVar != null) {
            vfVar.B(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        if (this.c) {
            return false;
        }
        long j = i;
        if (this.X == j) {
            return false;
        }
        this.X = j;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.C0 == null) {
            this.C0 = new hd6();
        }
        this.C0.c = i;
        vf vfVar = this.a;
        if (vfVar != null) {
            vfVar.a(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.C0 == null) {
            this.C0 = new hd6();
        }
        hd6 hd6Var = this.C0;
        hd6Var.f = colorFilter;
        hd6Var.b = colorFilter != null;
        vf vfVar = this.a;
        if (vfVar != null) {
            vfVar.h(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        vf vfVar;
        if (this.c || (vfVar = this.a) == null || vfVar.c() <= 1) {
            return;
        }
        this.c = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - this.w0;
        this.o = j;
        this.Y = j;
        this.X = jUptimeMillis - this.x0;
        this.Z = this.y0;
        invalidateSelf();
        this.B0.getClass();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (this.c) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            this.w0 = jUptimeMillis - this.o;
            this.x0 = jUptimeMillis - this.X;
            this.y0 = this.Z;
            this.c = false;
            this.o = 0L;
            this.Y = 0L;
            this.X = -1L;
            this.Z = -1;
            unscheduleSelf(this.D0);
            this.B0.getClass();
        }
    }
}
