package defpackage;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class fsf extends lsf {
    public static boolean h = false;
    public static Method i;
    public static Class j;
    public static Field k;
    public static Field l;
    public final WindowInsets c;
    public qy6[] d;
    public qy6 e;
    public nsf f;
    public qy6 g;

    public fsf(nsf nsfVar, WindowInsets windowInsets) {
        super(nsfVar);
        this.e = null;
        this.c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    private qy6 r(int i2, boolean z) {
        qy6 qy6VarA = qy6.e;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                qy6VarA = qy6.a(qy6VarA, s(i3, z));
            }
        }
        return qy6VarA;
    }

    private qy6 t() {
        nsf nsfVar = this.f;
        return nsfVar != null ? nsfVar.a.h() : qy6.e;
    }

    private qy6 u(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!h) {
            w();
        }
        Method method = i;
        if (method != null && j != null && k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    return null;
                }
                Rect rect = (Rect) k.get(l.get(objInvoke));
                if (rect != null) {
                    return qy6.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                e.getMessage();
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void w() throws ClassNotFoundException, SecurityException {
        try {
            i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            j = cls;
            k = cls.getDeclaredField("mVisibleInsets");
            l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            k.setAccessible(true);
            l.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            e.getMessage();
        }
        h = true;
    }

    @Override // defpackage.lsf
    public void d(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        qy6 qy6VarU = u(view);
        if (qy6VarU == null) {
            qy6VarU = qy6.e;
        }
        x(qy6VarU);
    }

    @Override // defpackage.lsf
    public qy6 f(int i2) {
        return r(i2, false);
    }

    @Override // defpackage.lsf
    public final qy6 j() {
        if (this.e == null) {
            WindowInsets windowInsets = this.c;
            this.e = qy6.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // defpackage.lsf
    public boolean n() {
        return this.c.isRound();
    }

    @Override // defpackage.lsf
    @SuppressLint({"WrongConstant"})
    public boolean o(int i2) {
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0 && !v(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.lsf
    public void p(qy6[] qy6VarArr) {
        this.d = qy6VarArr;
    }

    @Override // defpackage.lsf
    public void q(nsf nsfVar) {
        this.f = nsfVar;
    }

    public qy6 s(int i2, boolean z) {
        qy6 qy6VarH;
        int i3;
        if (i2 == 1) {
            return z ? qy6.b(0, Math.max(t().b, j().b), 0, 0) : qy6.b(0, j().b, 0, 0);
        }
        if (i2 == 2) {
            if (z) {
                qy6 qy6VarT = t();
                qy6 qy6VarH2 = h();
                return qy6.b(Math.max(qy6VarT.a, qy6VarH2.a), 0, Math.max(qy6VarT.c, qy6VarH2.c), Math.max(qy6VarT.d, qy6VarH2.d));
            }
            qy6 qy6VarJ = j();
            nsf nsfVar = this.f;
            qy6VarH = nsfVar != null ? nsfVar.a.h() : null;
            int iMin = qy6VarJ.d;
            if (qy6VarH != null) {
                iMin = Math.min(iMin, qy6VarH.d);
            }
            return qy6.b(qy6VarJ.a, 0, qy6VarJ.c, iMin);
        }
        qy6 qy6Var = qy6.e;
        if (i2 == 8) {
            qy6[] qy6VarArr = this.d;
            qy6VarH = qy6VarArr != null ? qy6VarArr[3] : null;
            if (qy6VarH != null) {
                return qy6VarH;
            }
            qy6 qy6VarJ2 = j();
            qy6 qy6VarT2 = t();
            int i4 = qy6VarJ2.d;
            if (i4 > qy6VarT2.d) {
                return qy6.b(0, 0, 0, i4);
            }
            qy6 qy6Var2 = this.g;
            return (qy6Var2 == null || qy6Var2.equals(qy6Var) || (i3 = this.g.d) <= qy6VarT2.d) ? qy6Var : qy6.b(0, 0, 0, i3);
        }
        if (i2 == 16) {
            return i();
        }
        if (i2 == 32) {
            return g();
        }
        if (i2 == 64) {
            return k();
        }
        if (i2 != 128) {
            return qy6Var;
        }
        nsf nsfVar2 = this.f;
        ri4 ri4VarE = nsfVar2 != null ? nsfVar2.a.e() : e();
        if (ri4VarE == null) {
            return qy6Var;
        }
        DisplayCutout displayCutout = ri4VarE.a;
        return qy6.b(qi4.d(displayCutout), qi4.f(displayCutout), qi4.e(displayCutout), qi4.c(displayCutout));
    }

    public boolean v(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !s(i2, false).equals(qy6.e);
    }

    public void x(qy6 qy6Var) {
        this.g = qy6Var;
    }
}
