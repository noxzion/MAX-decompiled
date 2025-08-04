package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import java.util.HashSet;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class jr7 implements cn0 {
    public int X;
    public final nu7 a = new nu7(6, false);
    public final int b = 0;
    public final int c;
    public final i0b o;

    public jr7(int i, mk9 mk9Var) {
        this.c = i;
        this.o = mk9Var;
    }

    public final synchronized void a() {
        Bitmap bitmap;
        while (this.X > 0 && (bitmap = (Bitmap) this.a.y()) != null) {
            this.a.getClass();
            this.X -= mn0.d(bitmap);
            this.o.getClass();
        }
    }

    @Override // defpackage.nbc
    public final void g(Object obj) {
        boolean zAdd;
        Bitmap bitmap = (Bitmap) obj;
        this.a.getClass();
        int iD = mn0.d(bitmap);
        if (iD <= this.c) {
            this.o.getClass();
            nu7 nu7Var = this.a;
            nu7Var.getClass();
            if (nu7.v(bitmap)) {
                synchronized (nu7Var) {
                    zAdd = ((HashSet) nu7Var.a).add(bitmap);
                }
                if (zAdd) {
                    jj7 jj7Var = (jj7) nu7Var.b;
                    int iD2 = mn0.d(bitmap);
                    synchronized (jj7Var) {
                        try {
                            lr0 lr0Var = (lr0) ((SparseArray) jj7Var.a).get(iD2);
                            if (lr0Var == null) {
                                LinkedList linkedList = new LinkedList();
                                lr0Var = new lr0();
                                lr0Var.a = null;
                                lr0Var.b = iD2;
                                lr0Var.c = linkedList;
                                lr0Var.d = null;
                                ((SparseArray) jj7Var.a).put(iD2, lr0Var);
                            }
                            lr0Var.c.addLast(bitmap);
                            if (((lr0) jj7Var.b) != lr0Var) {
                                jj7Var.E(lr0Var);
                                lr0 lr0Var2 = (lr0) jj7Var.b;
                                if (lr0Var2 == null) {
                                    jj7Var.b = lr0Var;
                                    jj7Var.c = lr0Var;
                                } else {
                                    lr0Var.d = lr0Var2;
                                    lr0Var2.a = lr0Var;
                                    jj7Var.b = lr0Var;
                                }
                            }
                        } finally {
                        }
                    }
                }
            }
            synchronized (this) {
                this.X += iD;
            }
        }
    }

    @Override // defpackage.e0b
    public final Object get(int i) {
        Bitmap bitmapR;
        synchronized (this) {
            try {
                if (this.X > this.b) {
                    a();
                }
                bitmapR = this.a.r(i);
                if (bitmapR != null) {
                    this.a.getClass();
                    this.X -= mn0.d(bitmapR);
                    this.o.getClass();
                } else {
                    this.o.getClass();
                    bitmapR = Bitmap.createBitmap(1, i, Bitmap.Config.ALPHA_8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bitmapR;
    }
}
