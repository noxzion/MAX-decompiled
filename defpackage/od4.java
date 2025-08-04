package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class od4 extends wr3 {
    public wc3 Y;
    public final long o = 1000;
    public final Handler X = new Handler(Looper.getMainLooper());

    @Override // defpackage.wr3
    public final void a() throws Throwable {
        wc3 wc3Var = this.Y;
        if (wc3Var != null) {
            this.X.removeCallbacks(wc3Var);
        }
        wc3 wc3Var2 = this.Y;
        if (wc3Var2 != null) {
            wc3Var2.run();
        }
        this.Y = null;
    }

    @Override // defpackage.wr3
    public final void f(wr3 wr3Var, rr3 rr3Var) {
        wc3 wc3Var = this.Y;
        if (wc3Var != null) {
            this.X.removeCallbacks(wc3Var);
        }
        this.Y = null;
    }

    @Override // defpackage.wr3
    public final void g(ViewGroup viewGroup, View view, View view2, boolean z, ur3 ur3Var) {
        wc3 wc3Var = this.Y;
        Handler handler = this.X;
        if (wc3Var != null) {
            handler.removeCallbacks(wc3Var);
        }
        wc3 wc3Var2 = new wc3(view, z, this, viewGroup, view2, ur3Var);
        handler.postDelayed(wc3Var2, this.o);
        this.Y = wc3Var2;
    }
}
