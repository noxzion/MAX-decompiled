package defpackage;

import android.os.Handler;
import android.widget.AbsListView;

/* loaded from: classes.dex */
public final class wg7 implements AbsListView.OnScrollListener {
    public final /* synthetic */ xg7 a;

    public wg7(xg7 xg7Var) {
        this.a = xg7Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 1) {
            xg7 xg7Var = this.a;
            if (xg7Var.O0.getInputMethodMode() == 2 || xg7Var.O0.getContentView() == null) {
                return;
            }
            Handler handler = xg7Var.K0;
            vg7 vg7Var = xg7Var.G0;
            handler.removeCallbacks(vg7Var);
            vg7Var.run();
        }
    }
}
