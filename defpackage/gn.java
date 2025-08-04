package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* loaded from: classes.dex */
public final class gn {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static gn c;
    public mbc a;

    public static synchronized gn a() {
        try {
            if (c == null) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static synchronized PorterDuffColorFilter c(int i, PorterDuff.Mode mode) {
        return mbc.g(i, mode);
    }

    public static synchronized void d() {
        if (c == null) {
            gn gnVar = new gn();
            c = gnVar;
            gnVar.a = mbc.c();
            mbc mbcVar = c.a;
            s30 s30Var = new s30();
            synchronized (mbcVar) {
                mbcVar.e = s30Var;
            }
        }
    }

    public static void e(Drawable drawable, od3 od3Var, int[] iArr) {
        PorterDuff.Mode mode = mbc.f;
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z = od3Var.c;
            if (!z && !od3Var.b) {
                drawable.clearColorFilter();
                return;
            }
            PorterDuffColorFilter porterDuffColorFilterG = null;
            ColorStateList colorStateList = z ? (ColorStateList) od3Var.d : null;
            PorterDuff.Mode mode2 = od3Var.b ? (PorterDuff.Mode) od3Var.e : mbc.f;
            if (colorStateList != null && mode2 != null) {
                porterDuffColorFilterG = mbc.g(colorStateList.getColorForState(iArr, 0), mode2);
            }
            drawable.setColorFilter(porterDuffColorFilterG);
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.f(context, i);
    }
}
