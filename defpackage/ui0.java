package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.android.material.datepicker.MaterialCalendar;

/* loaded from: classes.dex */
public final class ui0 implements Runnable {
    public final /* synthetic */ int a;
    public int b;
    public final Object c;

    public /* synthetic */ ui0(int i, int i2, Object obj) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((xi0) this.c).z0.x(this.b, 4);
                break;
            case 1:
                vx3 vx3Var = (vx3) ((fte) this.c).a;
                if (vx3Var != null) {
                    vx3Var.D(this.b);
                    break;
                }
                break;
            case 2:
                ((MaterialCalendar) this.c).w1.B0(this.b);
                break;
            case 3:
                ((SystemForegroundService) this.c).X.cancel(this.b);
                break;
            case 4:
                ((RecyclerView) this.c).B0(this.b);
                break;
            default:
                ((dzf) this.c).f(this.b);
                break;
        }
    }

    public ui0(RecyclerView recyclerView, int i) {
        this.a = 4;
        this.b = i;
        this.c = recyclerView;
    }

    public ui0(xi0 xi0Var) {
        this.a = 0;
        this.c = xi0Var;
        this.b = -1;
    }
}
