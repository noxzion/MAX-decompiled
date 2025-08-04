package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;

/* loaded from: classes.dex */
public abstract class uuf {
    public static final ColorDrawable a = new ColorDrawable(0);

    public static Drawable a(Drawable drawable, pgc pgcVar, Resources resources) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            Paint paint = bitmapDrawable.getPaint();
            pgcVar.getClass();
            hgc hgcVar = new hgc(resources, bitmap, paint);
            b(hgcVar, pgcVar);
            return hgcVar;
        }
        if (drawable instanceof NinePatchDrawable) {
            ngc ngcVar = new ngc((NinePatchDrawable) drawable);
            b(ngcVar, pgcVar);
            return ngcVar;
        }
        if (!(drawable instanceof ColorDrawable)) {
            m75.m("WrappingUtils", "Don't know how to round that drawable: %s", drawable);
            return drawable;
        }
        jgc jgcVar = new jgc(((ColorDrawable) drawable).getColor());
        b(jgcVar, pgcVar);
        return jgcVar;
    }

    public static void b(ggc ggcVar, pgc pgcVar) {
        ggcVar.b(pgcVar.b);
        ggcVar.m(pgcVar.c);
        ggcVar.a(pgcVar.f, pgcVar.e);
        ggcVar.i(pgcVar.g);
        ggcVar.k();
        ggcVar.e(pgcVar.h);
        ggcVar.g();
    }

    public static Drawable c(Drawable drawable, pgc pgcVar, Resources resources) {
        try {
            n06.s();
            if (drawable != null && pgcVar != null && pgcVar.a == 2) {
                if (!(drawable instanceof ow5)) {
                    return a(drawable, pgcVar, resources);
                }
                xm4 xm4Var = (ow5) drawable;
                while (true) {
                    Object objJ = xm4Var.j();
                    if (objJ == xm4Var || !(objJ instanceof xm4)) {
                        break;
                    }
                    xm4Var = (xm4) objJ;
                }
                xm4Var.f(a(xm4Var.f(a), pgcVar, resources));
                return drawable;
            }
            return drawable;
        } finally {
            n06.s();
        }
    }

    public static Drawable d(Drawable drawable, pgc pgcVar) {
        try {
            n06.s();
            if (drawable != null && pgcVar != null && pgcVar.a == 1) {
                lgc lgcVar = new lgc(drawable);
                b(lgcVar, pgcVar);
                lgcVar.D0 = pgcVar.d;
                lgcVar.invalidateSelf();
                return lgcVar;
            }
            return drawable;
        } finally {
            n06.s();
        }
    }

    public static Drawable e(Drawable drawable, ilc ilcVar) {
        n06.s();
        if (drawable == null || ilcVar == null) {
            n06.s();
            return drawable;
        }
        glc glcVar = new glc(drawable, ilcVar);
        n06.s();
        return glcVar;
    }
}
