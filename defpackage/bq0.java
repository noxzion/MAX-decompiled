package defpackage;

import android.content.Context;
import android.opengl.GLES20;
import android.view.View;
import androidx.media3.common.util.GlUtil$GlException;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class bq0 {
    public final /* synthetic */ int a;
    public int b;
    public boolean c;
    public Object d;
    public Object e;

    public /* synthetic */ bq0() {
        this.a = 3;
    }

    public szf a() {
        a24.h("execute parameter required", ((n8c) this.d) != null);
        return new szf(this, (ib5[]) this.e, this.c, this.b);
    }

    public void b(int i) {
        switch (this.a) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.e;
                WeakReference weakReference = bottomSheetBehavior.U;
                if (weakReference != null && weakReference.get() != null) {
                    this.b = i;
                    if (!this.c) {
                        View view = (View) bottomSheetBehavior.U.get();
                        WeakHashMap weakHashMap = eaf.a;
                        view.postOnAnimation((re) this.d);
                        this.c = true;
                        break;
                    }
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.e;
                WeakReference weakReference2 = sideSheetBehavior.p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.b = i;
                    if (!this.c) {
                        View view2 = (View) sideSheetBehavior.p.get();
                        WeakHashMap weakHashMap2 = eaf.a;
                        view2.postOnAnimation((pzb) this.d);
                        this.c = true;
                        break;
                    }
                }
                break;
        }
    }

    public void c(h96 h96Var, int i, int i2) throws GlUtil$GlException {
        int i3;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        oyb.k(arrayDeque.isEmpty());
        oyb.k(((ArrayDeque) this.e).isEmpty());
        for (int i4 = 0; i4 < this.b; i4++) {
            if (this.c) {
                gt0.d(i, i2);
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                gt0.g();
                i3 = iArr[0];
                gt0.e(3553, i3, 9729);
                GLES20.glTexImage2D(3553, 0, 34842, i, i2, 0, 6408, 5131, null);
                gt0.g();
            } else {
                gt0.d(i, i2);
                int[] iArr2 = new int[1];
                GLES20.glGenTextures(1, iArr2, 0);
                gt0.g();
                i3 = iArr2[0];
                gt0.e(3553, i3, 9729);
                GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
                gt0.g();
            }
            arrayDeque.add(h96Var.o(i3, i, i2));
        }
    }

    public void d() throws GlUtil$GlException {
        Iterator itG = g();
        while (true) {
            w27 w27Var = (w27) itG;
            if (!w27Var.hasNext()) {
                ((ArrayDeque) this.d).clear();
                ((ArrayDeque) this.e).clear();
                return;
            }
            ((p96) w27Var.next()).a();
        }
    }

    public void e(h96 h96Var, int i, int i2) throws GlUtil$GlException {
        if (!((w27) g()).hasNext()) {
            c(h96Var, i, i2);
            return;
        }
        p96 p96Var = (p96) ((w27) g()).next();
        if (p96Var.c == i && p96Var.d == i2) {
            return;
        }
        d();
        c(h96Var, i, i2);
    }

    public int f() {
        return !g().hasNext() ? this.b : ((ArrayDeque) this.d).size();
    }

    public Iterator g() {
        Iterable[] iterableArr = {(ArrayDeque) this.d, (ArrayDeque) this.e};
        for (int i = 0; i < 2; i++) {
            iterableArr[i].getClass();
        }
        return new qo5(iterableArr).iterator();
    }

    public p96 h() {
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        if (arrayDeque.isEmpty()) {
            throw new IllegalStateException("Textures are all in use. Please release in-use textures before calling useTexture.");
        }
        p96 p96Var = (p96) arrayDeque.remove();
        ((ArrayDeque) this.e).add(p96Var);
        return p96Var;
    }

    public bq0(boolean z, int i) {
        this.a = 4;
        this.b = i;
        this.c = z;
        this.d = new ArrayDeque(i);
        this.e = new ArrayDeque(i);
    }

    public bq0(Context context) {
        this.a = 1;
        this.d = context;
        this.e = new hs1();
        this.b = i94.g;
    }

    public bq0(SideSheetBehavior sideSheetBehavior) {
        this.a = 2;
        this.e = sideSheetBehavior;
        this.d = new pzb(13, this);
    }

    public bq0(BottomSheetBehavior bottomSheetBehavior) {
        this.a = 0;
        this.e = bottomSheetBehavior;
        this.d = new re(6, this);
    }
}
