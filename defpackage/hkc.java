package defpackage;

import android.graphics.Bitmap;
import android.os.Environment;

/* loaded from: classes2.dex */
public final class hkc extends sg0 {
    public final /* synthetic */ g0 a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ ikc c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    public hkc(g0 g0Var, zv1 zv1Var, ikc ikcVar, boolean z, boolean z2) {
        this.a = g0Var;
        this.b = zv1Var;
        this.c = ikcVar;
        this.d = z;
        this.e = z2;
    }

    @Override // defpackage.gh0, defpackage.zz3
    public final void d() {
        yv1 yv1Var = this.b;
        if (yv1Var.isActive()) {
            yv1Var.cancel(new Throwable("Cancelled with fresco pipeline"));
        }
    }

    @Override // defpackage.gh0
    public final void e(g0 g0Var) {
        this.b.resumeWith(null);
    }

    @Override // defpackage.sg0
    public final void g(Bitmap bitmap) {
        String string;
        boolean zH = this.a.h();
        yv1 yv1Var = this.b;
        if (!zH) {
            yv1Var.resumeWith(null);
            return;
        }
        if (bitmap == null) {
            yv1Var.resumeWith(null);
            return;
        }
        ikc ikcVar = this.c;
        boolean z = this.d;
        if (z) {
            StringBuilder sbL = hr1.l(ikcVar.c.a.getCacheDir().getPath());
            sbL.append(cla.b);
            string = sbL.toString();
        } else {
            ikcVar.getClass();
            string = Environment.DIRECTORY_PICTURES;
        }
        yv1Var.resumeWith(ikcVar.d(new kn0(string, bitmap), this.e, z));
    }
}
