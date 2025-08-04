package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class z3e {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ a4e E;
    public final Menu a;
    public boolean h;
    public int i;
    public int j;
    public CharSequence k;
    public CharSequence l;
    public int m;
    public char n;
    public int o;
    public char p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public String x;
    public String y;
    public o7 z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public boolean f = true;
    public boolean g = true;

    public z3e(a4e a4eVar, Menu menu) {
        this.E = a4eVar;
        this.a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) throws NoSuchMethodException, SecurityException {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void b(MenuItem menuItem) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z = false;
        menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
        int i = this.v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        String str = this.y;
        a4e a4eVar = this.E;
        if (str != null) {
            if (a4eVar.c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (a4eVar.d == null) {
                a4eVar.d = a4e.a(a4eVar.c);
            }
            Object obj = a4eVar.d;
            String str2 = this.y;
            y3e y3eVar = new y3e();
            y3eVar.b = obj;
            Class<?> cls = obj.getClass();
            try {
                y3eVar.c = cls.getMethod(str2, y3e.d);
                menuItem.setOnMenuItemClickListener(y3eVar);
            } catch (Exception e) {
                StringBuilder sbM = hr1.m("Couldn't resolve menu item onClick handler ", str2, " in class ");
                sbM.append(cls.getName());
                InflateException inflateException = new InflateException(sbM.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.r >= 2) {
            if (menuItem instanceof ul8) {
                ul8 ul8Var = (ul8) menuItem;
                ul8Var.M0 = (ul8Var.M0 & (-5)) | 4;
            } else if (menuItem instanceof yl8) {
                yl8 yl8Var = (yl8) menuItem;
                try {
                    Method method = yl8Var.X;
                    b4e b4eVar = yl8Var.o;
                    if (method == null) {
                        yl8Var.X = b4eVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    yl8Var.X.invoke(b4eVar, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
        String str3 = this.x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, a4e.e, a4eVar.a));
            z = true;
        }
        int i2 = this.w;
        if (i2 > 0 && !z) {
            menuItem.setActionView(i2);
        }
        o7 o7Var = this.z;
        if (o7Var != null && (menuItem instanceof b4e)) {
            ((b4e) menuItem).a(o7Var);
        }
        CharSequence charSequence = this.A;
        boolean z2 = menuItem instanceof b4e;
        if (z2) {
            ((b4e) menuItem).setContentDescription(charSequence);
        } else {
            sl8.h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z2) {
            ((b4e) menuItem).setTooltipText(charSequence2);
        } else {
            sl8.m(menuItem, charSequence2);
        }
        char c = this.n;
        int i3 = this.o;
        if (z2) {
            ((b4e) menuItem).setAlphabeticShortcut(c, i3);
        } else {
            sl8.g(menuItem, c, i3);
        }
        char c2 = this.p;
        int i4 = this.q;
        if (z2) {
            ((b4e) menuItem).setNumericShortcut(c2, i4);
        } else {
            sl8.k(menuItem, c2, i4);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z2) {
                ((b4e) menuItem).setIconTintMode(mode);
            } else {
                sl8.j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z2) {
                ((b4e) menuItem).setIconTintList(colorStateList);
            } else {
                sl8.i(menuItem, colorStateList);
            }
        }
    }
}
