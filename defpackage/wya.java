package defpackage;

import android.os.Handler;
import androidx.media3.common.ParserException;

/* loaded from: classes.dex */
public final class wya implements bpe {
    public final wjc a;
    public final qe4 b = new qe4(19);
    public final f39 c = new f39(1);
    public long d = -9223372036854775807L;
    public final /* synthetic */ xya e;

    public wya(xya xyaVar, l34 l34Var) {
        this.e = xyaVar;
        this.a = new wjc(l34Var, null, null);
    }

    @Override // defpackage.bpe
    public final void a(long j, int i, int i2, int i3, zoe zoeVar) {
        long jF;
        long jV;
        this.a.a(j, i, i2, i3, zoeVar);
        while (this.a.s(false)) {
            f39 f39Var = this.c;
            f39Var.v();
            if (this.a.x(this.b, f39Var, 0, false) == -4) {
                f39Var.y();
            } else {
                f39Var = null;
            }
            if (f39Var != null) {
                long j2 = f39Var.Z;
                a39 a39VarL = ((yo) this.e.x0).l(f39Var);
                if (a39VarL != null) {
                    w05 w05Var = (w05) a39VarL.a[0];
                    String str = w05Var.a;
                    String str2 = w05Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            jV = oze.V(oze.q(w05Var.X));
                        } catch (ParserException unused) {
                            jV = -9223372036854775807L;
                        }
                        if (jV != -9223372036854775807L) {
                            uya uyaVar = new uya(j2, jV);
                            Handler handler = this.e.b;
                            handler.sendMessage(handler.obtainMessage(1, uyaVar));
                        }
                    }
                }
            }
        }
        wjc wjcVar = this.a;
        pjc pjcVar = wjcVar.a;
        synchronized (wjcVar) {
            int i4 = wjcVar.s;
            jF = i4 == 0 ? -1L : wjcVar.f(i4);
        }
        pjcVar.c(jF);
    }

    @Override // defpackage.bpe
    public final void b(ija ijaVar, int i, int i2) {
        this.a.b(ijaVar, i, 0);
    }

    @Override // defpackage.bpe
    public final int c(jz3 jz3Var, int i, boolean z) {
        return this.a.c(jz3Var, i, z);
    }

    @Override // defpackage.bpe
    public final void e(xu5 xu5Var) {
        this.a.e(xu5Var);
    }
}
