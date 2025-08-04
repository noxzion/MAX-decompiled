package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;

/* loaded from: classes.dex */
public class bm8 {
    public final Context a;
    public final pl8 b;
    public final boolean c;
    public final int d;
    public final int e;
    public View f;
    public boolean h;
    public gm8 i;
    public zl8 j;
    public PopupWindow.OnDismissListener k;
    public int g = 8388611;
    public final am8 l = new am8(0, this);

    public bm8(int i, int i2, pl8 pl8Var, Context context, View view, boolean z) {
        this.a = context;
        this.b = pl8Var;
        this.f = view;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    public final zl8 a() {
        zl8 todVar;
        if (this.j == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(anb.abc_cascading_menus_min_smallest_width)) {
                todVar = new dx1(this.a, this.f, this.d, this.e, this.c);
            } else {
                View view = this.f;
                int i = this.e;
                boolean z = this.c;
                Context context2 = this.a;
                todVar = new tod(this.d, i, this.b, context2, view, z);
            }
            todVar.l(this.b);
            todVar.r(this.l);
            todVar.n(this.f);
            todVar.e(this.i);
            todVar.o(this.h);
            todVar.p(this.g);
            this.j = todVar;
        }
        return this.j;
    }

    public final boolean b() {
        zl8 zl8Var = this.j;
        return zl8Var != null && zl8Var.a();
    }

    public void c() {
        this.j = null;
        PopupWindow.OnDismissListener onDismissListener = this.k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        zl8 zl8VarA = a();
        zl8VarA.s(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.g, this.f.getLayoutDirection()) & 7) == 5) {
                i -= this.f.getWidth();
            }
            zl8VarA.q(i);
            zl8VarA.t(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            zl8VarA.a = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        zl8VarA.g();
    }
}
