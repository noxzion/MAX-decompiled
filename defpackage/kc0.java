package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public final class kc0 extends sg0 {
    public final /* synthetic */ qt9 a;
    public final /* synthetic */ lc0 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ g0 d;

    public kc0(at9 at9Var, lc0 lc0Var, Context context, g0 g0Var) {
        this.a = at9Var;
        this.b = lc0Var;
        this.c = context;
        this.d = g0Var;
    }

    @Override // defpackage.gh0
    public final void e(g0 g0Var) {
        Drawable drawableC = this.b.c(this.c);
        qt9 qt9Var = this.a;
        ((at9) qt9Var).c(drawableC);
        ((at9) qt9Var).b();
        g0Var.a();
    }

    @Override // defpackage.sg0
    public final void g(Bitmap bitmap) {
        g0 g0Var = this.d;
        Context context = this.c;
        qt9 qt9Var = this.a;
        if (bitmap == null) {
            ((at9) qt9Var).c(this.b.c(context));
            ((at9) qt9Var).b();
            g0Var.a();
            return;
        }
        igc igcVar = new igc(context.getResources(), Bitmap.createBitmap(bitmap));
        igcVar.d.setAntiAlias(true);
        igcVar.invalidateSelf();
        ((at9) qt9Var).c(igcVar);
        ((at9) qt9Var).b();
        g0Var.a();
    }
}
