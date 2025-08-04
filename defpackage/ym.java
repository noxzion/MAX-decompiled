package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class ym implements Window.Callback {
    public boolean X;
    public final /* synthetic */ dn Y;
    public final Window.Callback a;
    public mv4 b;
    public boolean c;
    public boolean o;

    public ym(dn dnVar, Window.Callback callback) {
        this.Y = dnVar;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.a = callback;
    }

    public final void a(Window.Callback callback) {
        try {
            this.c = true;
            callback.onContentChanged();
        } finally {
            this.c = false;
        }
    }

    public final boolean b(int i, Menu menu) {
        return this.a.onMenuOpened(i, menu);
    }

    public final void c(int i, Menu menu) {
        this.a.onPanelClosed(i, menu);
    }

    public final void d(List list, Menu menu, int i) {
        orf.a(this.a, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.o;
        Window.Callback callback = this.a;
        return z ? callback.dispatchKeyEvent(keyEvent) : this.Y.t(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.a.dispatchKeyShortcutEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        dn dnVar = this.Y;
        dnVar.z();
        n1g n1gVar = dnVar.D0;
        if (n1gVar != null && n1gVar.J(keyCode, keyEvent)) {
            return true;
        }
        cn cnVar = dnVar.b1;
        if (cnVar != null && dnVar.E(cnVar, keyEvent.getKeyCode(), keyEvent)) {
            cn cnVar2 = dnVar.b1;
            if (cnVar2 == null) {
                return true;
            }
            cnVar2.l = true;
            return true;
        }
        if (dnVar.b1 == null) {
            cn cnVarY = dnVar.y(0);
            dnVar.F(cnVarY, keyEvent);
            boolean zE = dnVar.E(cnVarY, keyEvent.getKeyCode(), keyEvent);
            cnVarY.k = false;
            if (zE) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.c) {
            this.a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof pl8)) {
            return this.a.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        mv4 mv4Var = this.b;
        if (mv4Var != null) {
            View view = i == 0 ? new View(((wle) mv4Var.b).f.a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.a.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.a.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        b(i, menu);
        dn dnVar = this.Y;
        if (i == 108) {
            dnVar.z();
            n1g n1gVar = dnVar.D0;
            if (n1gVar != null) {
                n1gVar.j(true);
            }
        } else {
            dnVar.getClass();
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.X) {
            this.a.onPanelClosed(i, menu);
            return;
        }
        c(i, menu);
        dn dnVar = this.Y;
        if (i == 108) {
            dnVar.z();
            n1g n1gVar = dnVar.D0;
            if (n1gVar != null) {
                n1gVar.j(false);
                return;
            }
            return;
        }
        if (i != 0) {
            dnVar.getClass();
            return;
        }
        cn cnVarY = dnVar.y(i);
        if (cnVarY.m) {
            dnVar.q(cnVarY, false);
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        prf.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        pl8 pl8Var = menu instanceof pl8 ? (pl8) menu : null;
        if (i == 0 && pl8Var == null) {
            return false;
        }
        if (pl8Var != null) {
            pl8Var.M0 = true;
        }
        mv4 mv4Var = this.b;
        if (mv4Var != null && i == 0) {
            wle wleVar = (wle) mv4Var.b;
            if (!wleVar.i) {
                wleVar.f.l = true;
                wleVar.i = true;
            }
        }
        boolean zOnPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (pl8Var != null) {
            pl8Var.M0 = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        pl8 pl8Var = this.Y.y(0).h;
        if (pl8Var != null) {
            d(list, pl8Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return nrf.a(this.a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.a.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        int i2 = 1;
        dn dnVar = this.Y;
        dnVar.getClass();
        if (i != 0) {
            return nrf.b(this.a, callback, i);
        }
        Context context = dnVar.z0;
        stf stfVar = new stf();
        stfVar.b = context;
        stfVar.a = callback;
        stfVar.c = new ArrayList();
        stfVar.o = new kgd();
        n7 n7Var = dnVar.J0;
        if (n7Var != null) {
            n7Var.a();
        }
        b2b b2bVar = new b2b(dnVar, 3, stfVar);
        dnVar.z();
        n1g n1gVar = dnVar.D0;
        if (n1gVar != null) {
            dnVar.J0 = n1gVar.Y(b2bVar);
        }
        if (dnVar.J0 == null) {
            zbf zbfVar = dnVar.N0;
            if (zbfVar != null) {
                zbfVar.b();
            }
            n7 n7Var2 = dnVar.J0;
            if (n7Var2 != null) {
                n7Var2.a();
            }
            if (dnVar.C0 != null) {
                boolean z = dnVar.f1;
            }
            if (dnVar.K0 == null) {
                boolean z2 = dnVar.X0;
                Context context2 = dnVar.z0;
                if (z2) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context2.getTheme();
                    theme.resolveAttribute(ylb.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context2.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        ar3 ar3Var = new ar3(context2, 0);
                        ar3Var.getTheme().setTo(themeNewTheme);
                        context2 = ar3Var;
                    }
                    dnVar.K0 = new ActionBarContextView(context2, null);
                    PopupWindow popupWindow = new PopupWindow(context2, (AttributeSet) null, ylb.actionModePopupWindowStyle);
                    dnVar.L0 = popupWindow;
                    c1b.d(popupWindow, 2);
                    dnVar.L0.setContentView(dnVar.K0);
                    dnVar.L0.setWidth(-1);
                    context2.getTheme().resolveAttribute(ylb.actionBarSize, typedValue, true);
                    dnVar.K0.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context2.getResources().getDisplayMetrics()));
                    dnVar.L0.setHeight(-2);
                    dnVar.M0 = new sm(dnVar, i2);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) dnVar.P0.findViewById(pob.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        dnVar.z();
                        n1g n1gVar2 = dnVar.D0;
                        Context contextW = n1gVar2 != null ? n1gVar2.w() : null;
                        if (contextW != null) {
                            context2 = contextW;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context2));
                        dnVar.K0 = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (dnVar.K0 != null) {
                zbf zbfVar2 = dnVar.N0;
                if (zbfVar2 != null) {
                    zbfVar2.b();
                }
                dnVar.K0.e();
                Context context3 = dnVar.K0.getContext();
                ActionBarContextView actionBarContextView = dnVar.K0;
                pod podVar = new pod();
                podVar.c = context3;
                podVar.o = actionBarContextView;
                podVar.X = b2bVar;
                pl8 pl8Var = new pl8(actionBarContextView.getContext());
                pl8Var.A0 = 1;
                podVar.w0 = pl8Var;
                pl8Var.X = podVar;
                if (((m7) b2bVar.b).k(podVar, pl8Var)) {
                    podVar.h();
                    dnVar.K0.c(podVar);
                    dnVar.J0 = podVar;
                    if (dnVar.O0 && (viewGroup = dnVar.P0) != null && viewGroup.isLaidOut()) {
                        dnVar.K0.setAlpha(0.0f);
                        zbf zbfVarA = eaf.a(dnVar.K0);
                        zbfVarA.a(1.0f);
                        dnVar.N0 = zbfVarA;
                        zbfVarA.d(new tm(i2, dnVar));
                    } else {
                        dnVar.K0.setAlpha(1.0f);
                        dnVar.K0.setVisibility(0);
                        if (dnVar.K0.getParent() instanceof View) {
                            View view = (View) dnVar.K0.getParent();
                            WeakHashMap weakHashMap = eaf.a;
                            r9f.c(view);
                        }
                    }
                    if (dnVar.L0 != null) {
                        dnVar.A0.getDecorView().post(dnVar.M0);
                    }
                } else {
                    dnVar.J0 = null;
                }
            }
            dnVar.H();
            dnVar.J0 = dnVar.J0;
        }
        dnVar.H();
        n7 n7Var3 = dnVar.J0;
        if (n7Var3 != null) {
            return stfVar.q(n7Var3);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
