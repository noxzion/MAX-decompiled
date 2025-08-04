package defpackage;

import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class hj5 implements Drawable.Callback {
    public final oc4 a;
    public final ii4 b;
    public final /* synthetic */ ij5 c;

    public hj5(ij5 ij5Var) {
        this.c = ij5Var;
        this.a = new oc4(19, ij5Var);
        this.b = new ii4(ij5Var, 29, this);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        ij5 ij5Var = this.c;
        RecyclerView recyclerView = ij5Var.x0;
        ii4 ii4Var = this.b;
        if (recyclerView != null) {
            recyclerView.removeCallbacks(ii4Var);
        }
        RecyclerView recyclerView2 = ij5Var.x0;
        if (recyclerView2 != null) {
            recyclerView2.post(ii4Var);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        ij5 ij5Var = this.c;
        RecyclerView recyclerView = ij5Var.x0;
        ii4 ii4Var = this.b;
        if (recyclerView != null) {
            recyclerView.removeCallbacks(ii4Var);
        }
        RecyclerView recyclerView2 = ij5Var.x0;
        if (recyclerView2 != null) {
            recyclerView2.postDelayed(ii4Var, j - System.currentTimeMillis());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        RecyclerView recyclerView = this.c.x0;
        if (recyclerView != null) {
            recyclerView.removeCallbacks(this.b);
        }
    }
}
