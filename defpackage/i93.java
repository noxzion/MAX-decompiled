package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.VideoFrameProcessingException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public final class i93 implements z4f {
    public static final gr E0 = new gr(1);
    public Pair A0;
    public int B0;
    public int C0;
    public long D0;
    public final n3b X;
    public final z7e Y;
    public final CopyOnWriteArraySet Z;
    public final Context a;
    public final h93 b;
    public final n4f c;
    public final v4f o;
    public xu5 w0;
    public j45 x0;
    public h8e y0;
    public m3b z0;

    public i93(pd pdVar) {
        Context context = (Context) pdVar.b;
        this.a = context;
        h93 h93Var = new h93(this, context);
        this.b = h93Var;
        z7e z7eVar = (z7e) pdVar.Y;
        this.Y = z7eVar;
        n4f n4fVar = (n4f) pdVar.c;
        this.c = n4fVar;
        n4fVar.l = z7eVar;
        this.o = new v4f(new lhd(10, this), n4fVar);
        f93 f93Var = (f93) pdVar.X;
        oyb.l(f93Var);
        this.X = f93Var;
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.Z = copyOnWriteArraySet;
        this.C0 = 0;
        copyOnWriteArraySet.add(h93Var);
    }

    @Override // defpackage.z4f
    public final void F(long j) {
        if (this.B0 > 0) {
            return;
        }
        long j2 = j - this.D0;
        v4f v4fVar = this.o;
        r8f r8fVar = v4fVar.g;
        if (r8fVar != null) {
            v4fVar.d.a(j2, r8fVar);
            v4fVar.g = null;
        }
        v4fVar.f.e(j2);
    }

    public final void a(Surface surface, int i, int i2) {
        if (this.z0 != null) {
            this.z0.l(surface != null ? new p4e(surface, i, i2, 0) : null);
            this.c.h(surface);
        }
    }

    public final void b(long j, long j2) {
        i93 i93Var = this;
        if (i93Var.B0 != 0) {
            return;
        }
        while (true) {
            v4f v4fVar = i93Var.o;
            xx xxVar = v4fVar.f;
            if (xxVar.o == 0) {
                return;
            }
            long jF = xxVar.f();
            Long l = (Long) v4fVar.e.f(jF);
            n4f n4fVar = v4fVar.b;
            if (l != null && l.longValue() != v4fVar.i) {
                v4fVar.i = l.longValue();
                n4fVar.d(2);
            }
            int iA = v4fVar.b.a(jF, j, j2, v4fVar.i, false, v4fVar.c);
            lhd lhdVar = v4fVar.a;
            if (iA == 0 || iA == 1) {
                v4fVar.j = jF;
                boolean z = iA == 0;
                long jH = xxVar.h();
                r8f r8fVar = (r8f) v4fVar.d.f(jH);
                if (r8fVar != null && !r8fVar.equals(r8f.e) && !r8fVar.equals(v4fVar.h)) {
                    v4fVar.h = r8fVar;
                    lhdVar.getClass();
                    uu5 uu5Var = new uu5();
                    uu5Var.s = r8fVar.a;
                    uu5Var.t = r8fVar.b;
                    uu5Var.m = c49.l("video/raw");
                    xu5 xu5Var = new xu5(uu5Var);
                    i93 i93Var2 = (i93) lhdVar.b;
                    i93Var2.w0 = xu5Var;
                    Iterator it = i93Var2.Z.iterator();
                    while (it.hasNext()) {
                        h93 h93Var = (h93) it.next();
                        h93Var.p.execute(new g93(h93Var, h93Var.o, r8fVar));
                    }
                }
                long j3 = z ? -1L : v4fVar.c.c;
                boolean z2 = n4fVar.e != 3;
                n4fVar.e = 3;
                n4fVar.l.getClass();
                n4fVar.g = oze.S(SystemClock.elapsedRealtime());
                i93 i93Var3 = (i93) lhdVar.b;
                if (z2 && i93Var3.A0 != null) {
                    Iterator it2 = i93Var3.Z.iterator();
                    while (it2.hasNext()) {
                        h93 h93Var2 = (h93) it2.next();
                        h93Var2.p.execute(new g93(h93Var2, h93Var2.o, 2));
                    }
                }
                if (i93Var3.x0 != null) {
                    if (i93Var3.w0 == null) {
                        new uu5().a();
                    }
                    j45 j45Var = i93Var3.x0;
                    i93Var3.Y.getClass();
                    j45Var.d(jH, System.nanoTime());
                }
                m3b m3bVar = i93Var3.z0;
                oyb.l(m3bVar);
                rc4 rc4Var = (rc4) m3bVar.b(m3bVar.D0);
                oyb.j("Calling this method is not allowed when renderFramesAutomatically is enabled", !rc4Var.h);
                rc4Var.e.w(new fc4(rc4Var, j3, 1));
            } else {
                if (iA != 2 && iA != 3 && iA != 4) {
                    if (iA != 5) {
                        throw new IllegalStateException(String.valueOf(iA));
                    }
                    return;
                }
                v4fVar.j = jF;
                xxVar.h();
                i93 i93Var4 = (i93) lhdVar.b;
                Iterator it3 = i93Var4.Z.iterator();
                while (it3.hasNext()) {
                    h93 h93Var3 = (h93) it3.next();
                    h93Var3.p.execute(new g93(h93Var3, h93Var3.o, 1));
                }
                m3b m3bVar2 = i93Var4.z0;
                oyb.l(m3bVar2);
                rc4 rc4Var2 = (rc4) m3bVar2.b(m3bVar2.D0);
                oyb.j("Calling this method is not allowed when renderFramesAutomatically is enabled", !rc4Var2.h);
                rc4Var2.e.w(new fc4(rc4Var2, -2L, 1));
            }
            i93Var = this;
        }
    }

    @Override // defpackage.z4f
    public final void c(VideoFrameProcessingException videoFrameProcessingException) {
        Iterator it = this.Z.iterator();
        while (it.hasNext()) {
            h93 h93Var = (h93) it.next();
            h93Var.p.execute(new g5(h93Var, h93Var.o, videoFrameProcessingException, 16));
        }
    }

    @Override // defpackage.z4f
    public final void i(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.z4f
    public final void o(int i, int i2) {
        v4f v4fVar = this.o;
        v4fVar.getClass();
        r8f r8fVar = new r8f(i, i2);
        if (oze.a(v4fVar.g, r8fVar)) {
            return;
        }
        v4fVar.g = r8fVar;
    }
}
