package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class y66 implements ln4 {
    public final ColorDrawable a;
    public final Resources b;
    public pgc c;
    public final lfc d;
    public final r75 e;
    public final ow5 f;

    public y66(z66 z66Var) {
        int i;
        ColorDrawable colorDrawable = new ColorDrawable(0);
        this.a = colorDrawable;
        n06.s();
        this.b = z66Var.a;
        this.c = z66Var.p;
        ow5 ow5Var = new ow5(colorDrawable);
        this.f = ow5Var;
        List list = z66Var.n;
        int size = list != null ? list.size() : 1;
        int i2 = (size == 0 ? 1 : size) + (z66Var.o != null ? 1 : 0);
        Drawable[] drawableArr = new Drawable[i2 + 6];
        drawableArr[0] = a(z66Var.m, null);
        drawableArr[1] = a(z66Var.d, z66Var.e);
        ilc ilcVar = z66Var.l;
        ow5Var.setColorFilter(null);
        drawableArr[2] = uuf.e(ow5Var, ilcVar);
        drawableArr[3] = a(z66Var.j, z66Var.k);
        drawableArr[4] = a(z66Var.f, z66Var.g);
        drawableArr[5] = a(z66Var.h, z66Var.i);
        if (i2 > 0) {
            List list2 = z66Var.n;
            if (list2 != null) {
                Iterator it = list2.iterator();
                i = 0;
                while (it.hasNext()) {
                    drawableArr[i + 6] = a((Drawable) it.next(), null);
                    i++;
                }
            } else {
                i = 1;
            }
            StateListDrawable stateListDrawable = z66Var.o;
            if (stateListDrawable != null) {
                drawableArr[i + 6] = a(stateListDrawable, null);
            }
        }
        r75 r75Var = new r75(drawableArr);
        this.e = r75Var;
        r75Var.A0 = z66Var.b;
        if (r75Var.z0 == 1) {
            r75Var.z0 = 0;
        }
        lfc lfcVar = new lfc(uuf.d(r75Var, this.c));
        lfcVar.X = null;
        this.d = lfcVar;
        lfcVar.mutate();
        g();
        n06.s();
    }

    public final Drawable a(Drawable drawable, ilc ilcVar) {
        return uuf.e(uuf.c(drawable, this.c, this.b), ilcVar);
    }

    public final void b(int i) {
        if (i >= 0) {
            r75 r75Var = this.e;
            r75Var.z0 = 0;
            r75Var.F0[i] = true;
            r75Var.invalidateSelf();
        }
    }

    public final void c() {
        d(1);
        d(2);
        d(3);
        d(4);
        d(5);
    }

    public final void d(int i) {
        if (i >= 0) {
            r75 r75Var = this.e;
            r75Var.z0 = 0;
            r75Var.F0[i] = false;
            r75Var.invalidateSelf();
        }
    }

    public final xm4 e(int i) {
        r75 r75Var = this.e;
        r75Var.getClass();
        ez3.j(Boolean.valueOf(i >= 0));
        xm4[] xm4VarArr = r75Var.o;
        ez3.j(Boolean.valueOf(i < xm4VarArr.length));
        if (xm4VarArr[i] == null) {
            xm4VarArr[i] = new mr(r75Var, i);
        }
        xm4 xm4Var = xm4VarArr[i];
        xm4Var.j();
        return xm4Var.j() instanceof glc ? (glc) xm4Var.j() : xm4Var;
    }

    public final glc f(int i) {
        xm4 xm4VarE = e(i);
        if (xm4VarE instanceof glc) {
            return (glc) xm4VarE;
        }
        Drawable drawableE = uuf.e(xm4VarE.f(uuf.a), jlc.m);
        xm4VarE.f(drawableE);
        ez3.n(drawableE, "Parent has no child drawable!");
        return (glc) drawableE;
    }

    public final void g() {
        r75 r75Var = this.e;
        if (r75Var != null) {
            r75Var.G0++;
            r75Var.z0 = 0;
            Arrays.fill(r75Var.F0, true);
            r75Var.invalidateSelf();
            c();
            b(1);
            r75Var.e();
            r75Var.c();
        }
    }

    public final void h(ilc ilcVar) {
        ilcVar.getClass();
        glc glcVarF = f(2);
        if (at7.o(glcVarF.X, ilcVar)) {
            return;
        }
        glcVarF.X = ilcVar;
        glcVarF.Y = null;
        glcVarF.p();
        glcVarF.invalidateSelf();
    }

    public final void i(Drawable drawable, int i) {
        if (drawable == null) {
            this.e.b(null, i);
        } else {
            e(i).f(uuf.c(drawable, this.c, this.b));
        }
    }

    public final void j(Drawable drawable, float f, boolean z) {
        Drawable drawableC = uuf.c(drawable, this.c, this.b);
        drawableC.mutate();
        this.f.o(drawableC);
        r75 r75Var = this.e;
        r75Var.G0++;
        c();
        b(2);
        l(f);
        if (z) {
            r75Var.e();
        }
        r75Var.c();
    }

    public final void k(Drawable drawable) {
        ez3.k("The given index does not correspond to an overlay image.", 6 < this.e.c.length);
        i(drawable, 6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(float f) {
        Drawable drawableA = this.e.a(3);
        if (drawableA == 0) {
            return;
        }
        if (f >= 0.999f) {
            if (drawableA instanceof Animatable) {
                ((Animatable) drawableA).stop();
            }
            d(3);
        } else {
            if (drawableA instanceof Animatable) {
                ((Animatable) drawableA).start();
            }
            b(3);
        }
        drawableA.setLevel(Math.round(f * 10000.0f));
    }

    public final void m(float f, boolean z) {
        r75 r75Var = this.e;
        if (r75Var.a(3) == null) {
            return;
        }
        r75Var.G0++;
        l(f);
        if (z) {
            r75Var.e();
        }
        r75Var.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(pgc pgcVar) {
        this.c = pgcVar;
        ColorDrawable colorDrawable = uuf.a;
        lfc lfcVar = this.d;
        Drawable drawable = lfcVar.a;
        ColorDrawable colorDrawable2 = uuf.a;
        if (pgcVar == null || pgcVar.a != 1) {
            if (drawable instanceof lgc) {
                lfcVar.o(((lgc) drawable).o(colorDrawable2));
                colorDrawable2.setCallback(null);
            }
        } else if (drawable instanceof lgc) {
            lgc lgcVar = (lgc) drawable;
            uuf.b(lgcVar, pgcVar);
            lgcVar.D0 = pgcVar.d;
            lgcVar.invalidateSelf();
        } else {
            lfcVar.o(uuf.d(lfcVar.o(colorDrawable2), pgcVar));
        }
        for (int i = 0; i < this.e.c.length; i++) {
            xm4 xm4VarE = e(i);
            pgc pgcVar2 = this.c;
            while (true) {
                Object objJ = xm4VarE.j();
                if (objJ == xm4VarE || !(objJ instanceof xm4)) {
                    break;
                } else {
                    xm4VarE = (xm4) objJ;
                }
            }
            Drawable drawableJ = xm4VarE.j();
            if (pgcVar2 == null || pgcVar2.a != 2) {
                if (drawableJ instanceof ggc) {
                    ggc ggcVar = (ggc) drawableJ;
                    ggcVar.b(false);
                    ggcVar.c();
                    ggcVar.a(0, 0.0f);
                    ggcVar.i(0.0f);
                    ggcVar.k();
                    ggcVar.e(false);
                    int i2 = hgc.Y0;
                    ggcVar.g();
                }
            } else if (drawableJ instanceof ggc) {
                uuf.b((ggc) drawableJ, pgcVar2);
            } else if (drawableJ != 0) {
                xm4VarE.f(uuf.a);
                xm4VarE.f(uuf.a(drawableJ, pgcVar2, this.b));
            }
        }
    }
}
