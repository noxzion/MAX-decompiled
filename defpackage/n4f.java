package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes.dex */
public final class n4f {
    public final k38 a;
    public final u4f b;
    public boolean d;
    public long g;
    public boolean j;
    public final long c = MultiFileUploader.UPLOAD_NEXT_INTERVAL;
    public int e = 0;
    public long f = -9223372036854775807L;
    public long h = -9223372036854775807L;
    public long i = -9223372036854775807L;
    public float k = 1.0f;
    public z7e l = z7e.a;

    public n4f(Context context, k38 k38Var) {
        this.a = k38Var;
        this.b = new u4f(context, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(long r23, long r25, long r27, long r29, boolean r31, defpackage.p7 r32) {
        /*
            Method dump skipped, instructions count: 652
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n4f.a(long, long, long, long, boolean, p7):int");
    }

    public final boolean b(boolean z) {
        if (z && this.e == 3) {
            this.i = -9223372036854775807L;
            return true;
        }
        if (this.i == -9223372036854775807L) {
            return false;
        }
        this.l.getClass();
        if (SystemClock.elapsedRealtime() < this.i) {
            return true;
        }
        this.i = -9223372036854775807L;
        return false;
    }

    public final void c(boolean z) {
        long jElapsedRealtime;
        this.j = z;
        long j = this.c;
        if (j > 0) {
            this.l.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        } else {
            jElapsedRealtime = -9223372036854775807L;
        }
        this.i = jElapsedRealtime;
    }

    public final void d(int i) {
        this.e = Math.min(this.e, i);
    }

    public final void e() {
        this.d = true;
        this.l.getClass();
        this.g = oze.S(SystemClock.elapsedRealtime());
        u4f u4fVar = this.b;
        u4fVar.b = true;
        u4fVar.k = 0L;
        u4fVar.n = -1L;
        u4fVar.l = -1L;
        r4f r4fVar = (r4f) u4fVar.q;
        if (r4fVar != null) {
            t4f t4fVar = (t4f) u4fVar.r;
            t4fVar.getClass();
            t4fVar.b.sendEmptyMessage(2);
            Handler handlerO = oze.o(null);
            DisplayManager displayManager = r4fVar.b;
            displayManager.registerDisplayListener(r4fVar, handlerO);
            u4f.a((u4f) r4fVar.c, displayManager.getDisplay(0));
        }
        u4fVar.d(false);
    }

    public final void f() {
        this.d = false;
        this.i = -9223372036854775807L;
        u4f u4fVar = this.b;
        u4fVar.b = false;
        r4f r4fVar = (r4f) u4fVar.q;
        if (r4fVar != null) {
            r4fVar.b.unregisterDisplayListener(r4fVar);
            t4f t4fVar = (t4f) u4fVar.r;
            t4fVar.getClass();
            t4fVar.b.sendEmptyMessage(3);
        }
        u4fVar.b();
    }

    public final void g(float f) {
        u4f u4fVar = this.b;
        u4fVar.d = f;
        hi5 hi5Var = (hi5) u4fVar.p;
        ((gi5) hi5Var.e).c();
        ((gi5) hi5Var.f).c();
        hi5Var.b = false;
        hi5Var.c = -9223372036854775807L;
        hi5Var.d = 0;
        u4fVar.c();
    }

    public final void h(Surface surface) {
        u4f u4fVar = this.b;
        u4fVar.getClass();
        if (surface instanceof ixa) {
            surface = null;
        }
        if (u4fVar.c != surface) {
            u4fVar.b();
            u4fVar.c = surface;
            u4fVar.d(true);
        }
        d(1);
    }
}
