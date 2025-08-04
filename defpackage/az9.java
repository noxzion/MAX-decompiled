package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public final class az9 extends Drawable {
    public final Context a;
    public final gz9 b;
    public final String c;
    public final mn4 d;
    public int e;
    public final qcc f;
    public final o5 g;
    public String h;
    public tr6 i;
    public final int j;

    public /* synthetic */ az9(Context context) {
        this(context, dz9.a);
    }

    public final void a(tr6 tr6Var) throws NumberFormatException {
        int iX;
        mn4 mn4Var = this.d;
        if (tr6Var == null) {
            mn4Var.i(null);
        } else {
            boolean zIsEmpty = getBounds().isEmpty();
            int iX2 = this.j;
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
            vb0 vb0Var = bz9.a;
            hbc hbcVar = (iX2 <= 0 || iX <= 0) ? null : new hbc(0.0f, iX2, iX, 12);
            gz9 gz9Var = this.b;
            ur6 ur6VarD = ur6.d(tr6Var.b);
            ur6VarD.g = rr6.b;
            ur6VarD.l = bz9.a(gz9Var);
            if (hbcVar != null) {
                ur6VarD.d = hbcVar;
            }
            ur6VarD.k = u3b.c;
            tr6 tr6VarA = ur6VarD.a();
            fr6 fr6VarU = a06.u();
            fr6VarU.getClass();
            er6 er6Var = new er6(fr6VarU, tr6VarA, null);
            qcc qccVar = this.f;
            qccVar.a(er6Var);
            if (mn4Var.X == null) {
                ywa ywaVarA = a06.a.get();
                ywaVarA.g = qccVar;
                ywaVarA.h = this.g;
                ywaVarA.l = mn4Var.X;
                ywaVarA.k = true;
                mn4Var.i(ywaVarA.a());
            }
        }
        invalidateSelf();
    }

    public final void b(ub0 ub0Var) {
        mn4 mn4Var = this.d;
        if (ub0Var != null && (ub0Var.a != 0 || ub0Var.b.length() != 0)) {
            tb0 tb0Var = new tb0(this.b, ub0Var, km4.y0.n(this.a).g());
            ln4 ln4Var = mn4Var.o;
            ln4Var.getClass();
            ((y66) ln4Var).i(tb0Var, 1);
            this.e = 3;
        } else if (this.e == 3) {
            ln4 ln4Var2 = mn4Var.o;
            ln4Var2.getClass();
            ((y66) ln4Var2).i(null, 1);
            this.e = 1;
        }
        invalidateSelf();
    }

    public final void c(String str) throws NumberFormatException {
        tr6 tr6VarB;
        if (hhd.f(this.h, str)) {
            return;
        }
        this.h = str;
        if (str == null || str.length() == 0) {
            tr6VarB = null;
        } else {
            vb0 vb0Var = bz9.a;
            tr6VarB = bz9.b(str, this.b, 4);
        }
        this.i = tr6VarB;
        mn4 mn4Var = this.d;
        if (tr6VarB != null) {
            mn4Var.g();
        } else {
            mn4Var.h();
        }
        a(this.i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        lfc lfcVarE = this.d.e();
        if (lfcVarE != null) {
            Drawable.Callback callback = lfcVarE.getCallback();
            lfcVarE.setCallback(null);
            lfcVarE.draw(canvas);
            lfcVarE.setCallback(callback);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof az9)) {
            return false;
        }
        az9 az9Var = (az9) obj;
        return hhd.f(this.b, az9Var.b) && hhd.f(this.h, az9Var.h);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        lfc lfcVarE = this.d.e();
        return lfcVarE != null ? lfcVarE.getAlpha() : super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        this.d.getClass();
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        this.d.getClass();
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.h;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) throws NumberFormatException {
        super.onBoundsChange(rect);
        lfc lfcVarE = this.d.e();
        if (lfcVarE != null) {
            Drawable.Callback callback = lfcVarE.getCallback();
            lfcVarE.setCallback(null);
            lfcVarE.setBounds(0, 0, rect.width(), rect.height());
            lfcVarE.setCallback(callback);
        }
        a(this.i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        lfc lfcVarE = this.d.e();
        if (lfcVarE != null) {
            lfcVarE.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        lfc lfcVarE = this.d.e();
        if (lfcVarE != null) {
            lfcVarE.setColorFilter(colorFilter);
        }
    }

    public az9(Context context, gz9 gz9Var) {
        this.a = context;
        this.b = gz9Var;
        this.c = az9.class.getName();
        z66 z66Var = new z66(context.getResources());
        z66Var.b = 0;
        mn4 mn4Var = new mn4(z66Var.a());
        lfc lfcVarE = mn4Var.e();
        if (lfcVarE != null) {
            lfcVarE.setCallback(new pf(2, this));
        }
        this.d = mn4Var;
        this.e = 1;
        qcc qccVar = new qcc();
        this.f = qccVar;
        o5 o5Var = new o5(1, this);
        this.g = o5Var;
        this.j = a24.X(32 * dh4.c().getDisplayMetrics().density);
        ywa ywaVarA = a06.a.get();
        ywaVarA.g = qccVar;
        ywaVarA.h = o5Var;
        ywaVarA.l = mn4Var.X;
        ywaVarA.k = true;
        mn4Var.i(ywaVarA.a());
    }
}
