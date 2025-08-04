package defpackage;

import android.R;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class tw2 extends l6c implements mhe {
    public Drawable X;
    public final s16 a;
    public final u16 b;
    public final u16 c;
    public final u16 o;
    public final Rect Y = new Rect();
    public final Rect Z = new Rect();
    public final int[] w0 = {R.attr.state_checked};
    public final int[] x0 = {-16842912};

    public tw2(s16 s16Var, u16 u16Var, u16 u16Var2, u16 u16Var3) {
        this.a = s16Var;
        this.b = u16Var;
        this.c = u16Var2;
        this.o = u16Var3;
        this.X = (Drawable) s16Var.invoke();
    }

    @Override // defpackage.l6c
    public final void f(Rect rect, View view, RecyclerView recyclerView, x6c x6cVar) {
        recyclerView.getClass();
        if (((Boolean) this.c.invoke(Integer.valueOf(RecyclerView.R(view)))).booleanValue()) {
            rect.left = me4.c(36, dh4.c().getDisplayMetrics().density, rect.left);
        }
    }

    @Override // defpackage.l6c
    public final void g(Canvas canvas, RecyclerView recyclerView, x6c x6cVar) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((Boolean) this.c.invoke(Integer.valueOf(i))).booleanValue()) {
                Drawable background = recyclerView.getChildAt(i).getBackground();
                RippleDrawable rippleDrawable = background instanceof RippleDrawable ? (RippleDrawable) background : null;
                if (rippleDrawable != null) {
                    d8.G(rippleDrawable, a24.X((-36) * dh4.c().getDisplayMetrics().density), 0, 0, 14);
                }
            }
        }
    }

    @Override // defpackage.l6c
    public final void h(Canvas canvas, RecyclerView recyclerView) {
        int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
        int iX2 = a24.X(24 * dh4.c().getDisplayMetrics().density) / 2;
        int i = 0;
        while (true) {
            if (!(i < recyclerView.getChildCount())) {
                return;
            }
            int i2 = i + 1;
            View childAt = recyclerView.getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            recyclerView.getClass();
            int iR = RecyclerView.R(childAt);
            if (((Boolean) this.o.invoke(Integer.valueOf(iR))).booleanValue()) {
                Rect rect = this.Y;
                RecyclerView.V(rect, childAt);
                Rect rect2 = this.Z;
                childAt.getDrawingRect(rect2);
                int iHeight = (rect.height() - rect2.height()) / 2;
                this.X.setAlpha(a24.X(childAt.getAlpha() * 255));
                if (((Boolean) this.b.invoke(Integer.valueOf(iR))).booleanValue()) {
                    Drawable drawable = this.X;
                    drawable.setState(this.w0);
                    drawable.setBounds(rect.left + iX, (rect.centerY() - iX2) + iHeight, (iX2 * 2) + rect.left + iX, rect.centerY() + iX2 + iHeight);
                    drawable.draw(canvas);
                } else {
                    Drawable drawable2 = this.X;
                    drawable2.setState(this.x0);
                    drawable2.setBounds(rect.left + iX, (rect.centerY() - iX2) + iHeight, (iX2 * 2) + rect.left + iX, rect.centerY() + iX2 + iHeight);
                    drawable2.draw(canvas);
                }
            }
            i = i2;
        }
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.X = (Drawable) this.a.invoke();
    }
}
