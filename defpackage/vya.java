package defpackage;

import android.os.Handler;
import com.google.android.exoplayer2.ParserException;

/* loaded from: classes.dex */
public final class vya implements ape {
    public final vjc a;
    public final otf b = new otf();
    public final e39 c = new e39(1);
    public long d = -9223372036854775807L;
    public final /* synthetic */ xya e;

    public vya(xya xyaVar, l34 l34Var) {
        this.e = xyaVar;
        this.a = new vjc(l34Var, null, null);
    }

    @Override // defpackage.ape
    public final int a(iz3 iz3Var, int i, boolean z) {
        return this.a.e(iz3Var, i, z);
    }

    @Override // defpackage.ape
    public final void b(long j, int i, int i2, int i3, yoe yoeVar) {
        long jG;
        long jG2;
        this.a.b(j, i, i2, i3, yoeVar);
        while (this.a.t(false)) {
            e39 e39Var = this.c;
            e39Var.v();
            if (this.a.y(this.b, e39Var, 0, false) == -4) {
                e39Var.y();
            } else {
                e39Var = null;
            }
            if (e39Var != null) {
                long j2 = e39Var.Y;
                y29 y29VarJ = ((xo) this.e.x0).j(e39Var);
                if (y29VarJ != null) {
                    v05 v05Var = (v05) y29VarJ.a[0];
                    String str = v05Var.a;
                    String str2 = v05Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            jG2 = mze.G(mze.n(v05Var.X));
                        } catch (ParserException unused) {
                            jG2 = -9223372036854775807L;
                        }
                        if (jG2 != -9223372036854775807L) {
                            tya tyaVar = new tya(j2, jG2);
                            Handler handler = this.e.b;
                            handler.sendMessage(handler.obtainMessage(1, tyaVar));
                        }
                    }
                }
            }
        }
        vjc vjcVar = this.a;
        pjc pjcVar = vjcVar.a;
        synchronized (vjcVar) {
            int i4 = vjcVar.s;
            jG = i4 == 0 ? -1L : vjcVar.g(i4);
        }
        pjcVar.c(jG);
    }

    @Override // defpackage.ape
    public final void c(int i, yze yzeVar) {
        this.a.f(i, yzeVar);
    }

    @Override // defpackage.ape
    public final void d(vu5 vu5Var) {
        this.a.d(vu5Var);
    }
}
