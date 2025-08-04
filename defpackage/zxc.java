package defpackage;

import android.text.Layout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class zxc {
    public final ViewGroup a;
    public final t97 b = ez3.O(3, new u5b(19, this));

    public zxc(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    public final int a() {
        return ((xxc) this.b.getValue()).getMeasuredHeight();
    }

    public final int b() {
        return ((xxc) this.b.getValue()).getMeasuredWidth();
    }

    public final void c(int i, int i2) {
        n1g.D((View) this.b.getValue(), i, i2, 0, 12);
    }

    public final void d(int i, int i2) {
        ((xxc) this.b.getValue()).measure(i, i2);
    }

    public final void e(Layout layout) {
        t97 t97Var = this.b;
        if (layout == null) {
            if (t97Var.a()) {
                ((xxc) t97Var.getValue()).setVisibility(8);
                return;
            }
            return;
        }
        xxc xxcVar = (xxc) t97Var.getValue();
        xxcVar.a = layout;
        TextPaint paint = layout.getPaint();
        if (paint != null) {
            paint.setColor(xxcVar.b);
        }
        xxcVar.requestLayout();
        xxcVar.invalidate();
        if (xxcVar.getParent() == null) {
            this.a.addView(xxcVar, new ViewGroup.LayoutParams(-2, -2));
        }
        xxcVar.setVisibility(0);
    }

    public final void f(int i) {
        TextPaint paint;
        t97 t97Var = this.b;
        if (t97Var.a()) {
            xxc xxcVar = (xxc) t97Var.getValue();
            xxcVar.b = i;
            Layout layout = xxcVar.a;
            if (layout != null && (paint = layout.getPaint()) != null) {
                paint.setColor(i);
            }
            xxcVar.invalidate();
        }
    }
}
