package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;

/* loaded from: classes2.dex */
public final class gye extends Drawable {
    public final mn4 a;
    public final qcc b;
    public u16 c;
    public final o5 d;
    public tr6 e;
    public tr6 f;
    public final int g;
    public String h;

    public gye(Context context) {
        z66 z66Var = new z66(context.getResources());
        z66Var.b = 0;
        mn4 mn4Var = new mn4(z66Var.a());
        lfc lfcVarE = mn4Var.e();
        if (lfcVarE != null) {
            lfcVarE.setCallback(new pf(4, this));
        }
        this.a = mn4Var;
        this.b = new qcc();
        this.d = new o5(4, this);
        this.g = a24.X(32 * dh4.c().getDisplayMetrics().density);
        d();
    }

    public static tr6 b(tr6 tr6Var, int i, int i2) {
        ur6 ur6VarB = ur6.b(tr6Var);
        ur6VarB.d = (i <= 0 || i2 <= 0) ? null : new hbc(0.0f, i, i2, 12);
        return ur6VarB.a();
    }

    public final void a(tr6 tr6Var, tr6 tr6Var2) {
        int iX;
        o3e er6Var;
        mn4 mn4Var = this.a;
        if (tr6Var == null) {
            mn4Var.i(null);
            return;
        }
        boolean zIsEmpty = getBounds().isEmpty();
        int iX2 = this.g;
        if (zIsEmpty) {
            iX = iX2;
        } else if (getBounds().width() < getBounds().height()) {
            int iWidth = getBounds().width();
            if (iWidth >= iX2) {
                iX2 = iWidth;
            }
            iX = a24.X((iX2 / getBounds().width()) * getBounds().height());
        } else {
            int iHeight = getBounds().height();
            if (iHeight >= iX2) {
                iX2 = iHeight;
            }
            int i = iX2;
            iX2 = a24.X((iX2 / getBounds().height()) * getBounds().width());
            iX = i;
        }
        if (tr6Var2 != null) {
            fr6 fr6VarU = a06.u();
            tr6 tr6VarB = b(tr6Var, iX2, iX);
            fr6VarU.getClass();
            er6 er6Var2 = new er6(fr6VarU, tr6VarB, null);
            fr6 fr6VarU2 = a06.u();
            tr6 tr6VarB2 = b(tr6Var2, iX2, iX);
            fr6VarU2.getClass();
            er6Var = new nv6(p23.B(er6Var2, new er6(fr6VarU2, tr6VarB2, null)), false);
        } else {
            fr6 fr6VarU3 = a06.u();
            tr6 tr6VarB3 = b(tr6Var, iX2, iX);
            fr6VarU3.getClass();
            er6Var = new er6(fr6VarU3, tr6VarB3, null);
        }
        this.b.a(er6Var);
        if (mn4Var.X == null) {
            d();
        }
    }

    public final void c(Uri uri, String str) {
        Uri uriD;
        if (hhd.f(this.h, str)) {
            return;
        }
        this.h = str;
        this.e = (str == null || (uriD = ez3.d(str)) == null) ? null : ur6.d(uriD).a();
        tr6 tr6VarA = uri != null ? ur6.d(uri).a() : null;
        this.f = tr6VarA;
        tr6 tr6Var = this.e;
        mn4 mn4Var = this.a;
        if (tr6Var == null && tr6VarA == null) {
            mn4Var.h();
        } else {
            mn4Var.g();
        }
        a(this.e, this.f);
        invalidateSelf();
    }

    public final void d() {
        ywa ywaVar = a06.a.get();
        ywaVar.g = this.b;
        ywaVar.h = this.d;
        mn4 mn4Var = this.a;
        ywaVar.l = mn4Var.X;
        ywaVar.k = true;
        mn4Var.i(ywaVar.a());
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        lfc lfcVarE = this.a.e();
        if (lfcVarE != null) {
            lfcVarE.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        lfc lfcVarE = this.a.e();
        if (lfcVarE != null) {
            return lfcVarE.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        lfc lfcVarE = this.a.e();
        if (lfcVarE != null) {
            lfcVarE.setBounds(0, 0, rect.width(), rect.height());
        }
        a(this.e, this.f);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        lfc lfcVarE = this.a.e();
        if (lfcVarE != null) {
            lfcVarE.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        lfc lfcVarE = this.a.e();
        if (lfcVarE != null) {
            lfcVarE.setColorFilter(colorFilter);
        }
    }

    public gye(Context context, Uri uri, String str) {
        this(context);
        c(uri, str);
    }
}
