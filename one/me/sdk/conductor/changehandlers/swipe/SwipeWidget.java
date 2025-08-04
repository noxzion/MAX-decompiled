package one.me.sdk.conductor.changehandlers.swipe;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import defpackage.d7e;
import defpackage.e78;
import defpackage.fn6;
import defpackage.h87;
import defpackage.k61;
import defpackage.o23;
import defpackage.p23;
import defpackage.q6e;
import defpackage.rr3;
import defpackage.sgc;
import defpackage.t6e;
import defpackage.tn7;
import defpackage.udd;
import defpackage.vgc;
import defpackage.wr3;
import defpackage.xr3;
import defpackage.y6e;
import defpackage.zr3;
import java.lang.reflect.Method;
import java.util.Iterator;
import kotlin.Metadata;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lone/me/sdk/conductor/changehandlers/swipe/SwipeWidget;", "Lone/me/sdk/arch/Widget;", "Lt6e;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "conductor_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public abstract class SwipeWidget extends Widget implements t6e {
    public static final /* synthetic */ int c = 0;
    public final String a;
    public boolean b;

    public SwipeWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = "SwipeWidget";
    }

    public static void q0(rr3 rr3Var) {
        Iterator<T> it = rr3Var.getChildRouters().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((sgc) it.next()).e().iterator();
            while (it2.hasNext()) {
                vgc vgcVar = (vgc) it2.next();
                rr3 rr3Var2 = vgcVar.a;
                Method method = (Method) zr3.d.T0(null, zr3.a[2]);
                if (method == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                method.invoke(rr3Var2, Boolean.TRUE);
                q0(vgcVar.a);
            }
        }
    }

    @Override // defpackage.rr3
    public boolean handleBack() {
        return this.b || super.handleBack();
    }

    public final rr3 l0() {
        vgc vgcVar = (vgc) o23.Y(p23.A(getRouter().e()) - 1, getRouter().e());
        rr3 rr3Var = vgcVar != null ? vgcVar.a : null;
        if (rr3Var == null) {
            String str = this.a;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.Z, str, "No underlying controller! Swiping won't work properly", null);
            }
        }
        return rr3Var;
    }

    public boolean m0() {
        return !(this instanceof ChatMediaViewerScreen);
    }

    public void n0() {
    }

    public void o0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.rr3
    public final void onChangeEnded(wr3 wr3Var, xr3 xr3Var) {
        super.onChangeEnded(wr3Var, xr3Var);
        if (!R()) {
            String str = this.a;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, str, "onChangeEnded: swipe is disabled", null);
                return;
            }
            return;
        }
        View view = getView();
        if (view == 0) {
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        rr3 rr3VarL0 = l0();
        k61 k61Var = rr3VarL0 == null ? null : new k61(rr3VarL0, this, viewGroup, 13);
        if (k61Var != null && xr3Var.b) {
            String str2 = this.a;
            fn6 fn6Var2 = udd.e;
            if (fn6Var2 != null && fn6Var2.c()) {
                fn6Var2.d(tn7.X, str2, "onChangeEnded: setup swipe callbacks on new view", null);
            }
            boolean z = view instanceof d7e;
            if (!z) {
                throw new IllegalStateException("'To' view must realize SwipeTouchHandler for work".toString());
            }
            y6e y6eVar = new y6e(s0(), new q6e(2, this), view, viewGroup, k61Var, m0() ? 2 : 1);
            y6eVar.q = this;
            y6eVar.r = r0();
            d7e d7eVar = z ? (d7e) view : null;
            if (d7eVar != null) {
                d7eVar.setOnTouch(new h87(1, y6eVar, y6e.class, "onTouchEvent", "onTouchEvent(Landroid/view/MotionEvent;)Z", 0, 16));
                d7eVar.setOnRequestInterceptTouchEvent(new e78(0, y6eVar, y6e.class, "resetDraggingState", "resetDraggingState()V", 0, 14));
            }
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public void onChangeStarted(wr3 wr3Var, xr3 xr3Var) {
        super.onChangeStarted(wr3Var, xr3Var);
        if (xr3Var.b) {
            return;
        }
        KeyEvent.Callback view = getView();
        d7e d7eVar = view instanceof d7e ? (d7e) view : null;
        if (d7eVar != null) {
            d7eVar.setOnTouch(null);
            d7eVar.setOnRequestInterceptTouchEvent(null);
        }
    }

    public void p0() {
    }

    public Long r0() {
        return null;
    }

    public Integer s0() {
        return null;
    }
}
