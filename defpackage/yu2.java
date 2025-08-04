package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class yu2 extends View implements mhe {
    public final uy2 a;
    public xu2 b;
    public final pv6 c;

    public yu2(Context context) {
        super(context);
        uy2 uy2Var = new uy2(context, null);
        float f = 28;
        uy2Var.h = a24.X(dh4.c().getDisplayMetrics().density * f);
        uy2Var.j = 0;
        uy2Var.c = new int[]{km4.y0.n(context).g().d().f.g};
        uy2Var.b = a24.X(20 * dh4.c().getDisplayMetrics().density);
        uy2Var.a = a24.X(3 * dh4.c().getDisplayMetrics().density);
        uy2Var.g = a24.X(2 * dh4.c().getDisplayMetrics().density);
        this.a = uy2Var;
        pv6 pv6Var = new pv6(context, uy2Var, new oy2(uy2Var), new qy2(uy2Var));
        Resources resources = context.getResources();
        int i = bob.indeterminate_static;
        o0f o0fVar = new o0f();
        ThreadLocal threadLocal = ubc.a;
        o0fVar.a = obc.a(resources, i, null);
        new n0f(o0fVar.a.getConstantState());
        pv6Var.C0 = o0fVar;
        pv6Var.setBounds(0, 0, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f));
        pv6Var.d(true, true, true);
        pv6Var.setCallback(this);
        this.c = pv6Var;
        setLayerType(2, null);
        float f2 = 10;
        setPadding(0, a24.X(dh4.c().getDisplayMetrics().density * f2), 0, a24.X(f2 * dh4.c().getDisplayMetrics().density));
        setLayoutParams(new ViewGroup.LayoutParams(-1, me4.c(f, dh4.c().getDisplayMetrics().density, getPaddingBottom() + getPaddingTop())));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        pv6 pv6Var = this.c;
        int iSave = canvas.save();
        canvas.translate((getWidth() / 2.0f) - (pv6Var.getBounds().width() / 2.0f), (getHeight() / 2.0f) - (pv6Var.getBounds().height() / 2.0f));
        try {
            pv6Var.draw(canvas);
            canvas.restoreToCount(iSave);
            pv6Var.invalidateSelf();
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.a.c = new int[]{pdaVar.d().f.g};
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.c;
    }
}
