package defpackage;

import android.os.Handler;
import android.widget.FrameLayout;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class z84 implements dc7 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ z84(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.dc7
    public final void m(nc7 nc7Var, nb7 nb7Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        switch (this.a) {
            case 0:
                int i = y84.$EnumSwitchMapping$0[nb7Var.ordinal()];
                x84 x84Var = (x84) this.b;
                switch (i) {
                    case 1:
                        x84Var.getClass();
                        break;
                    case 2:
                        x84Var.onStart(nc7Var);
                        break;
                    case 3:
                        x84Var.onResume(nc7Var);
                        break;
                    case 4:
                        x84Var.onPause(nc7Var);
                        break;
                    case 5:
                        x84Var.onStop(nc7Var);
                        break;
                    case 6:
                        x84Var.onDestroy(nc7Var);
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                }
                dc7 dc7Var = (dc7) this.c;
                if (dc7Var != null) {
                    dc7Var.m(nc7Var, nb7Var);
                    return;
                }
                return;
            case 1:
                o88 o88Var = (o88) this.c;
                if (o88Var.X.Q()) {
                    return;
                }
                nc7Var.R().f(this);
                ey5 ey5Var = (ey5) this.b;
                if (((FrameLayout) ey5Var.a).isAttachedToWindow()) {
                    o88Var.H(ey5Var);
                    return;
                }
                return;
            case 2:
                if (nb7Var == nb7.ON_DESTROY) {
                    ((Handler) this.b).removeCallbacks((Runnable) this.c);
                    nc7Var.R().f(this);
                    return;
                }
                return;
            case 3:
                if (nb7Var == nb7.ON_START) {
                    ((pc7) this.b).f(this);
                    ((mm) this.c).g();
                    return;
                }
                return;
            default:
                HashMap map = ((yy2) this.c).a;
                List list = (List) map.get(nb7Var);
                Object obj = this.b;
                yy2.a(list, nc7Var, nb7Var, obj);
                yy2.a((List) map.get(nb7.ON_ANY), nc7Var, nb7Var, obj);
                return;
        }
    }

    public z84(Object obj) {
        this.a = 4;
        this.b = obj;
        az2 az2Var = az2.c;
        Class<?> cls = obj.getClass();
        yy2 yy2Var = (yy2) az2Var.a.get(cls);
        this.c = yy2Var == null ? az2Var.a(cls, null) : yy2Var;
    }

    public z84(o88 o88Var, ey5 ey5Var) {
        this.a = 1;
        this.c = o88Var;
        this.b = ey5Var;
    }
}
