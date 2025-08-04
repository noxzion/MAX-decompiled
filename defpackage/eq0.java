package defpackage;

import android.content.res.ColorStateList;
import android.view.View;
import android.view.Window;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class eq0 extends zp0 {
    public final Boolean a;
    public final nsf b;
    public Window c;
    public boolean d;

    public eq0(View view, nsf nsfVar) {
        ColorStateList colorStateListG;
        this.b = nsfVar;
        lw7 lw7Var = BottomSheetBehavior.C(view).i;
        if (lw7Var != null) {
            colorStateListG = lw7Var.a.c;
        } else {
            WeakHashMap weakHashMap = eaf.a;
            colorStateListG = t9f.g(view);
        }
        if (colorStateListG != null) {
            this.a = Boolean.valueOf(vx3.z(colorStateListG.getDefaultColor()));
            return;
        }
        ColorStateList colorStateListN = js.n(view.getBackground());
        Integer numValueOf = colorStateListN != null ? Integer.valueOf(colorStateListN.getDefaultColor()) : null;
        if (numValueOf != null) {
            this.a = Boolean.valueOf(vx3.z(numValueOf.intValue()));
        } else {
            this.a = null;
        }
    }

    @Override // defpackage.zp0
    public final void a(View view) {
        d(view);
    }

    @Override // defpackage.zp0
    public final void b(View view) {
        d(view);
    }

    @Override // defpackage.zp0
    public final void c(View view, int i) {
        d(view);
    }

    public final void d(View view) {
        int top = view.getTop();
        nsf nsfVar = this.b;
        if (top < nsfVar.d()) {
            Window window = this.c;
            if (window != null) {
                Boolean bool = this.a;
                new qsf(window, window.getDecorView()).b(bool == null ? this.d : bool.booleanValue());
            }
            view.setPadding(view.getPaddingLeft(), nsfVar.d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            return;
        }
        if (view.getTop() != 0) {
            Window window2 = this.c;
            if (window2 != null) {
                new qsf(window2, window2.getDecorView()).b(this.d);
            }
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public final void e(Window window) {
        if (this.c == window) {
            return;
        }
        this.c = window;
        if (window != null) {
            this.d = new qsf(window, window.getDecorView()).a.t();
        }
    }
}
