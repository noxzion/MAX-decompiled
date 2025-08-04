package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class j4f implements ob6 {
    public final m4f a;
    public final AtomicLong b = new AtomicLong();
    public final long c;
    public final u2b d;

    public j4f(m4f m4fVar, u2b u2bVar, long j) {
        this.a = m4fVar;
        this.c = j;
        this.d = u2bVar;
    }

    @Override // defpackage.ojc
    public final Surface a() {
        SparseArray sparseArray = ((rc4) this.a).d.g;
        oyb.k(oze.l(sparseArray, 1));
        return ((my6) sparseArray.get(1)).a.j();
    }

    @Override // defpackage.mx9
    public final void b(gs4 gs4Var, long j, xu5 xu5Var, boolean z) {
        int i;
        List listJ;
        long jB = gs4Var.b(j);
        AtomicLong atomicLong = this.b;
        if (xu5Var != null) {
            int i2 = xu5Var.w % 180;
            int i3 = xu5Var.u;
            int i4 = xu5Var.t;
            int i5 = i2 == 0 ? i4 : i3;
            if (i2 != 0) {
                i3 = i4;
            }
            gjd gjdVar = new gjd(i5, i3);
            String str = xu5Var.n;
            str.getClass();
            if (c49.i(str)) {
                i = 2;
            } else if (str.equals("video/raw")) {
                i = 3;
            } else {
                if (!c49.k(str)) {
                    throw new IllegalArgumentException("MIME type not supported ".concat(str));
                }
                i = 1;
            }
            ws6 ws6Var = gs4Var.g.b;
            u2b u2bVar = this.d;
            if (u2bVar == null) {
                listJ = ws6.j(ws6Var);
            } else {
                ts6 ts6Var = new ts6(4);
                ts6Var.e(ws6Var);
                ts6Var.a(u2bVar);
                listJ = ts6Var.j();
            }
            z23 z23Var = xu5Var.A;
            z23Var.getClass();
            ((rc4) this.a).c(i, listJ, new bz5(z23Var, gjdVar.a, gjdVar.b, xu5Var.x, atomicLong.get() + this.c));
        }
        atomicLong.addAndGet(jB);
    }

    @Override // defpackage.ojc
    public final int c() {
        v2 v2Var = ((rc4) this.a).d.k;
        if (v2Var != null) {
            return v2Var.l();
        }
        return 0;
    }

    @Override // defpackage.ojc
    public final void e() {
        ((rc4) this.a).f();
    }

    @Override // defpackage.ojc
    public final int g(Bitmap bitmap, dke dkeVar) {
        rc4 rc4Var = (rc4) this.a;
        if (!rc4Var.k.e()) {
            return 2;
        }
        if (z23.g(rc4Var.p)) {
            oyb.c("VideoFrameProcessor configured for HDR output, but either received SDR input, or is on an API level that doesn't support gainmaps. SDR to HDR tonemapping is not supported.", oze.a >= 34 && bitmap.hasGainmap());
        }
        bz5 bz5Var = rc4Var.q;
        bz5Var.getClass();
        v2 v2Var = rc4Var.d.k;
        oyb.l(v2Var);
        v2Var.q(bitmap, new bz5(bz5Var.a, bz5Var.b, bz5Var.c, bz5Var.d, bz5Var.e), dkeVar);
        return 1;
    }

    @Override // defpackage.ojc
    public final boolean h(long j) {
        return ((rc4) this.a).b();
    }
}
