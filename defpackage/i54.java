package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class i54 implements Runnable {
    public final Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ int a = 1;
    public final int b;
    public final int c;
    public final Object o;

    public i54(j54 j54Var, vf vfVar, rm0 rm0Var, int i, int i2) {
        this.Y = j54Var;
        this.o = vfVar;
        this.X = rm0Var;
        this.b = i;
        this.c = i2;
    }

    public boolean a(int i, int i2) {
        e13 e13VarU;
        j54 j54Var = (j54) this.Y;
        int i3 = 2;
        vf vfVar = (vf) this.o;
        try {
            if (i2 == 1) {
                rm0 rm0Var = (rm0) this.X;
                vfVar.F();
                vfVar.s();
                e13VarU = rm0Var.u();
            } else {
                if (i2 != 2) {
                    return false;
                }
                try {
                    e13VarU = ((mxa) j54Var.a).c(vfVar.F(), vfVar.s(), (Bitmap.Config) j54Var.c);
                    i3 = -1;
                } catch (RuntimeException e) {
                    j54Var.getClass();
                    m75.i(j54.class, "Failed to create frame bitmap", e);
                    return false;
                }
            }
            boolean zB = b(i, e13VarU, i2);
            e13.S(e13VarU);
            return (zB || i3 == -1) ? zB : a(i, i3);
        } catch (Throwable th) {
            e13.S(null);
            throw th;
        }
    }

    public boolean b(int i, e13 e13Var, int i2) {
        if (!e13.n0(e13Var) || e13Var == null || !((te) ((j54) this.Y).b).d((Bitmap) e13Var.e0(), i)) {
            return false;
        }
        ((j54) this.Y).getClass();
        m75.d(j54.class, Integer.valueOf(i), "Frame %d ready.");
        synchronized (((SparseArray) ((j54) this.Y).X)) {
            ((rm0) this.X).s(i, e13Var);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() throws RemoteException {
        SparseArray sparseArray;
        l18 l18Var;
        switch (this.a) {
            case 0:
                try {
                    if (((rm0) this.X).p(this.b)) {
                        ((j54) this.Y).getClass();
                        m75.d(j54.class, Integer.valueOf(this.b), "Frame %d is cached already.");
                        j54 j54Var = (j54) this.Y;
                        sparseArray = (SparseArray) j54Var.X;
                        synchronized (sparseArray) {
                            ((SparseArray) j54Var.X).remove(this.c);
                        }
                    } else {
                        if (a(this.b, 1)) {
                            ((j54) this.Y).getClass();
                            m75.d(j54.class, Integer.valueOf(this.b), "Prepared frame %d.");
                        } else {
                            ((j54) this.Y).getClass();
                            m75.b(j54.class, "Could not prepare frame %d.", Integer.valueOf(this.b));
                        }
                        j54 j54Var2 = (j54) this.Y;
                        sparseArray = (SparseArray) j54Var2.X;
                        synchronized (sparseArray) {
                            ((SparseArray) j54Var2.X).remove(this.c);
                        }
                    }
                    return;
                } catch (Throwable th) {
                    j54 j54Var3 = (j54) this.Y;
                    synchronized (((SparseArray) j54Var3.X)) {
                        ((SparseArray) j54Var3.X).remove(this.c);
                        throw th;
                    }
                }
            default:
                u18 u18Var = (u18) this.o;
                IBinder binder = ((v18) u18Var).a.getBinder();
                x3a x3aVar = (x3a) this.Y;
                ((wd8) x3aVar.b).X.remove(binder);
                wd8 wd8Var = (wd8) x3aVar.b;
                Iterator it = wd8Var.o.iterator();
                while (true) {
                    l18Var = null;
                    if (it.hasNext()) {
                        l18 l18Var2 = (l18) it.next();
                        if (l18Var2.c == this.b) {
                            if (TextUtils.isEmpty((String) this.X) || this.c <= 0) {
                                l18Var = new l18((wd8) x3aVar.b, l18Var2.a, l18Var2.b, l18Var2.c, (v18) u18Var);
                            }
                            it.remove();
                        }
                    }
                }
                if (l18Var == null) {
                    l18Var = new l18((wd8) x3aVar.b, (String) this.X, this.c, this.b, (v18) u18Var);
                }
                wd8Var.X.put(binder, l18Var);
                try {
                    binder.linkToDeath(l18Var, 0);
                    return;
                } catch (RemoteException unused) {
                    return;
                }
        }
    }

    public i54(int i, int i2, v18 v18Var, x3a x3aVar, Bundle bundle, String str) {
        this.Y = x3aVar;
        this.o = v18Var;
        this.b = i;
        this.X = str;
        this.c = i2;
    }
}
