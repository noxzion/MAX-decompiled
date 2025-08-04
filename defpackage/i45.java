package defpackage;

import android.media.MediaFormat;

/* loaded from: classes.dex */
public final class i45 implements e4f, nu1, iza {
    public e4f a;
    public nu1 b;
    public e4f c;
    public nu1 o;

    @Override // defpackage.iza
    public final void a(int i, Object obj) {
        if (i == 7) {
            this.a = (e4f) obj;
            return;
        }
        if (i == 8) {
            this.b = (nu1) obj;
            return;
        }
        if (i != 10000) {
            return;
        }
        nmd nmdVar = (nmd) obj;
        if (nmdVar == null) {
            this.c = null;
            this.o = null;
        } else {
            this.c = nmdVar.getVideoFrameMetadataListener();
            this.o = nmdVar.getCameraMotionListener();
        }
    }

    @Override // defpackage.nu1
    public final void b(long j, float[] fArr) {
        nu1 nu1Var = this.o;
        if (nu1Var != null) {
            nu1Var.b(j, fArr);
        }
        nu1 nu1Var2 = this.b;
        if (nu1Var2 != null) {
            nu1Var2.b(j, fArr);
        }
    }

    @Override // defpackage.nu1
    public final void c() {
        nu1 nu1Var = this.o;
        if (nu1Var != null) {
            nu1Var.c();
        }
        nu1 nu1Var2 = this.b;
        if (nu1Var2 != null) {
            nu1Var2.c();
        }
    }

    @Override // defpackage.e4f
    public final void d(long j, long j2, vu5 vu5Var, MediaFormat mediaFormat) {
        e4f e4fVar = this.c;
        if (e4fVar != null) {
            e4fVar.d(j, j2, vu5Var, mediaFormat);
        }
        e4f e4fVar2 = this.a;
        if (e4fVar2 != null) {
            e4fVar2.d(j, j2, vu5Var, mediaFormat);
        }
    }
}
