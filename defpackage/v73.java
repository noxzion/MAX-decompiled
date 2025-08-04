package defpackage;

import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public final /* synthetic */ class v73 implements dc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v73(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.dc7
    public final void m(nc7 nc7Var, nb7 nb7Var) {
        Window window;
        View viewPeekDecorView;
        switch (this.a) {
            case 0:
                if (nb7Var == nb7.ON_STOP && (window = ((e83) this.b).getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                    viewPeekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                e83 e83Var = (e83) this.b;
                if (nb7Var == nb7.ON_DESTROY) {
                    e83Var.b.b = null;
                    if (!e83Var.isChangingConfigurations()) {
                        e83Var.v().a();
                    }
                    b83 b83Var = e83Var.Y;
                    e83 e83Var2 = b83Var.o;
                    e83Var2.getWindow().getDecorView().removeCallbacks(b83Var);
                    e83Var2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(b83Var);
                    break;
                }
                break;
            default:
                nb7 nb7Var2 = nb7.ON_START;
                mm mmVar = (mm) this.b;
                if (nb7Var != nb7Var2) {
                    if (nb7Var == nb7.ON_STOP) {
                        mmVar.e = false;
                        break;
                    }
                } else {
                    mmVar.e = true;
                    break;
                }
                break;
        }
    }
}
