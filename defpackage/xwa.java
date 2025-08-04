package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.fresco.ui.common.ImagePerfDataListener;
import com.facebook.fresco.ui.common.d;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class xwa extends k0 {
    public final el8 A;
    public ov0 B;
    public o3e C;
    public boolean D;
    public zy E;
    public ur3 F;
    public HashSet G;
    public tr6 H;
    public tr6 I;
    public final q64 y;
    public final zy z;

    public xwa(Resources resources, bd4 bd4Var, h54 h54Var, ExecutorService executorService, qe4 qe4Var, zy zyVar) {
        super(bd4Var, executorService);
        this.y = new q64(resources, h54Var);
        this.z = zyVar;
        this.A = qe4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static glc s(Drawable drawable) {
        if (drawable == 0) {
            return null;
        }
        if (drawable instanceof glc) {
            return (glc) drawable;
        }
        if (drawable instanceof xm4) {
            return s(((xm4) drawable).j());
        }
        if (drawable instanceof nr) {
            nr nrVar = (nr) drawable;
            int length = nrVar.c.length;
            for (int i = 0; i < length; i++) {
                glc glcVarS = s(nrVar.a(i));
                if (glcVarS != null) {
                    return glcVarS;
                }
            }
        }
        return null;
    }

    public static Drawable u(zy zyVar, b13 b13Var) {
        Drawable drawableA;
        if (zyVar == null) {
            return null;
        }
        Iterator<E> it = zyVar.iterator();
        while (it.hasNext()) {
            wm4 wm4Var = (wm4) it.next();
            if (wm4Var.b(b13Var) && (drawableA = wm4Var.a(b13Var)) != null) {
                return drawableA;
            }
        }
        return null;
    }

    @Override // defpackage.k0
    public final Drawable b(Object obj) {
        e13 e13Var = (e13) obj;
        try {
            n06.s();
            ez3.o(e13.n0(e13Var));
            b13 b13Var = (b13) e13Var.e0();
            v(b13Var);
            Drawable drawableU = u(this.E, b13Var);
            if (drawableU == null && (drawableU = u(this.z, b13Var)) == null && (drawableU = this.y.a(b13Var)) == null) {
                throw new UnsupportedOperationException("Unrecognized image class: " + b13Var);
            }
            return drawableU;
        } finally {
            n06.s();
        }
    }

    @Override // defpackage.k0
    public final oq6 e(Object obj) {
        e13 e13Var = (e13) obj;
        ez3.o(e13.n0(e13Var));
        return ((b13) e13Var.e0()).getImageInfo();
    }

    public final synchronized void t(ImagePerfDataListener imagePerfDataListener, n0 n0Var) {
        try {
            ur3 ur3Var = this.F;
            if (ur3Var != null) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ur3Var.h;
                if (copyOnWriteArrayList != null) {
                    copyOnWriteArrayList.clear();
                }
                ur3Var.v(false);
                ((d) ur3Var.d).Z1();
            }
            if (imagePerfDataListener != null) {
                if (this.F == null) {
                    this.F = new ur3(AwakeTimeSinceBootClock.get(), this);
                }
                ur3 ur3Var2 = this.F;
                if (((CopyOnWriteArrayList) ur3Var2.h) == null) {
                    ur3Var2.h = new CopyOnWriteArrayList();
                }
                ((CopyOnWriteArrayList) ur3Var2.h).add(imagePerfDataListener);
                this.F.v(true);
            }
            this.H = (tr6) n0Var.e;
            this.I = (tr6) n0Var.f;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.k0
    public final String toString() {
        jg8 jg8VarX = at7.X(this);
        jg8VarX.h(super.toString(), "super");
        jg8VarX.h(this.C, "dataSourceSupplier");
        return jg8VarX.toString();
    }

    public final void v(b13 b13Var) {
        glc glcVarS;
        if (this.D) {
            if (this.i == null) {
                r14 r14Var = new r14();
                a(new yq6(r14Var));
                this.i = r14Var;
                y66 y66Var = this.h;
                if (y66Var != null) {
                    lfc lfcVar = y66Var.d;
                    lfcVar.X = r14Var;
                    lfcVar.invalidateSelf();
                }
            }
            Drawable drawable = this.i;
            if (drawable instanceof r14) {
                r14 r14Var2 = (r14) drawable;
                String str = this.j;
                r14Var2.getClass();
                if (str == null) {
                    str = "none";
                }
                r14Var2.a = str;
                r14Var2.invalidateSelf();
                y66 y66Var2 = this.h;
                r14Var2.X = (y66Var2 == null || (glcVarS = s(y66Var2.d)) == null) ? null : glcVarS.X;
                Object obj = this.k;
                String string = obj != null ? obj.toString() : null;
                if (string != null) {
                    r14Var2.Y.put("cc", string);
                }
                if (b13Var == null) {
                    r14Var2.b();
                    return;
                }
                int width = b13Var.getWidth();
                int height = b13Var.getHeight();
                r14Var2.b = width;
                r14Var2.c = height;
                r14Var2.invalidateSelf();
                r14Var2.o = b13Var.getSizeInBytes();
            }
        }
    }

    public final void w(ln4 ln4Var) {
        if (m75.a.i(2)) {
            m75.f(k0.x, "controller %x %s: setHierarchy: %s", Integer.valueOf(System.identityHashCode(this)), this.j, ln4Var);
        }
        this.a.a(ln4Var != null ? jn4.a : jn4.b);
        if (this.m) {
            this.b.b(this);
            n();
        }
        y66 y66Var = this.h;
        if (y66Var != null) {
            lfc lfcVar = y66Var.d;
            lfcVar.X = null;
            lfcVar.invalidateSelf();
            this.h = null;
        }
        if (ln4Var != null) {
            if (!(ln4Var instanceof y66)) {
                throw new IllegalArgumentException();
            }
            y66 y66Var2 = (y66) ln4Var;
            this.h = y66Var2;
            r14 r14Var = (r14) this.i;
            lfc lfcVar2 = y66Var2.d;
            lfcVar2.X = r14Var;
            lfcVar2.invalidateSelf();
        }
        v(null);
    }
}
