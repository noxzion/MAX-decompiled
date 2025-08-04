package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class dn extends rm implements nl8, LayoutInflater.Factory2 {
    public static final kgd w1 = new kgd(0);
    public static final int[] x1 = {R.attr.windowBackground};
    public static final boolean y1 = !"robolectric".equals(Build.FINGERPRINT);
    public Window A0;
    public ym B0;
    public final km C0;
    public n1g D0;
    public a4e E0;
    public CharSequence F0;
    public s24 G0;
    public u5g H0;
    public nfc I0;
    public n7 J0;
    public ActionBarContextView K0;
    public PopupWindow L0;
    public sm M0;
    public boolean O0;
    public ViewGroup P0;
    public TextView Q0;
    public View R0;
    public boolean S0;
    public boolean T0;
    public boolean U0;
    public boolean V0;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public boolean Z0;
    public cn[] a1;
    public cn b1;
    public boolean c1;
    public boolean d1;
    public boolean e1;
    public boolean f1;
    public Configuration g1;
    public final int h1;
    public int i1;
    public int j1;
    public boolean k1;
    public zm l1;
    public zm m1;
    public boolean n1;
    public int o1;
    public boolean q1;
    public Rect r1;
    public Rect s1;
    public to t1;
    public OnBackInvokedDispatcher u1;
    public OnBackInvokedCallback v1;
    public final Object y0;
    public final Context z0;
    public zbf N0 = null;
    public final sm p1 = new sm(this, 0);

    public dn(Context context, Window window, km kmVar, Object obj) {
        im imVar = null;
        this.h1 = -100;
        this.z0 = context;
        this.C0 = kmVar;
        this.y0 = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof im)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } else {
                        imVar = (im) context;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (imVar != null) {
                this.h1 = ((dn) imVar.V()).h1;
            }
        }
        if (this.h1 == -100) {
            kgd kgdVar = w1;
            Integer num = (Integer) kgdVar.get(this.y0.getClass().getName());
            if (num != null) {
                this.h1 = num.intValue();
                kgdVar.remove(this.y0.getClass().getName());
            }
        }
        if (window != null) {
            m(window);
        }
        gn.d();
    }

    public static xl7 n(Context context) {
        xl7 xl7Var;
        xl7 xl7Var2;
        if (Build.VERSION.SDK_INT >= 33 || (xl7Var = rm.c) == null) {
            return null;
        }
        xl7 xl7VarB = vm.b(context.getApplicationContext().getResources().getConfiguration());
        yl7 yl7Var = xl7Var.a;
        if (yl7Var.a.isEmpty()) {
            xl7Var2 = xl7.b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < xl7VarB.a.a.size() + yl7Var.a.size()) {
                Locale locale = i < yl7Var.a.size() ? yl7Var.a.get(i) : xl7VarB.a.a.get(i - yl7Var.a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i++;
            }
            xl7Var2 = new xl7(new yl7(wl7.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return xl7Var2.a.a.isEmpty() ? xl7VarB : xl7Var2;
    }

    public static Configuration s(Context context, int i, xl7 xl7Var, Configuration configuration, boolean z) {
        int i2 = i != 1 ? i != 2 ? z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (xl7Var != null) {
            vm.d(configuration2, xl7Var);
        }
        return configuration2;
    }

    public final void A(int i) {
        this.o1 = (1 << i) | this.o1;
        if (this.n1) {
            return;
        }
        View decorView = this.A0.getDecorView();
        WeakHashMap weakHashMap = eaf.a;
        decorView.postOnAnimation(this.p1);
        this.n1 = true;
    }

    public final int B(Context context, int i) {
        if (i == -100) {
            return -1;
        }
        if (i != -1) {
            if (i == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return x(context).D();
            }
            if (i != 1 && i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
                if (this.m1 == null) {
                    this.m1 = new zm(this, context);
                }
                return this.m1.D();
            }
        }
        return i;
    }

    public final boolean C() {
        boolean z = this.c1;
        this.c1 = false;
        cn cnVarY = y(0);
        if (cnVarY.m) {
            if (!z) {
                q(cnVarY, true);
            }
            return true;
        }
        n7 n7Var = this.J0;
        if (n7Var != null) {
            n7Var.a();
            return true;
        }
        z();
        n1g n1gVar = this.D0;
        return n1gVar != null && n1gVar.e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0173, code lost:
    
        if (r3.Z.getCount() > 0) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D(defpackage.cn r18, android.view.KeyEvent r19) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn.D(cn, android.view.KeyEvent):void");
    }

    public final boolean E(cn cnVar, int i, KeyEvent keyEvent) {
        pl8 pl8Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((cnVar.k || F(cnVar, keyEvent)) && (pl8Var = cnVar.h) != null) {
            return pl8Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    public final boolean F(cn cnVar, KeyEvent keyEvent) {
        s24 s24Var;
        s24 s24Var2;
        Resources.Theme themeNewTheme;
        s24 s24Var3;
        s24 s24Var4;
        if (this.f1) {
            return false;
        }
        if (cnVar.k) {
            return true;
        }
        cn cnVar2 = this.b1;
        if (cnVar2 != null && cnVar2 != cnVar) {
            q(cnVar2, false);
        }
        Window.Callback callback = this.A0.getCallback();
        int i = cnVar.a;
        if (callback != null) {
            cnVar.g = callback.onCreatePanelView(i);
        }
        boolean z = i == 0 || i == 108;
        if (z && (s24Var4 = this.G0) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) s24Var4;
            actionBarOverlayLayout.e();
            ((cme) actionBarOverlayLayout.w0).l = true;
        }
        if (cnVar.g == null && (!z || !(this.D0 instanceof wle))) {
            pl8 pl8Var = cnVar.h;
            if (pl8Var == null || cnVar.o) {
                if (pl8Var == null) {
                    Context context = this.z0;
                    if ((i == 0 || i == 108) && this.G0 != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(ylb.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(ylb.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme.resolveAttribute(ylb.actionBarWidgetTheme, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            ar3 ar3Var = new ar3(context, 0);
                            ar3Var.getTheme().setTo(themeNewTheme);
                            context = ar3Var;
                        }
                    }
                    pl8 pl8Var2 = new pl8(context);
                    pl8Var2.X = this;
                    pl8 pl8Var3 = cnVar.h;
                    if (pl8Var2 != pl8Var3) {
                        if (pl8Var3 != null) {
                            pl8Var3.r(cnVar.i);
                        }
                        cnVar.h = pl8Var2;
                        rg7 rg7Var = cnVar.i;
                        if (rg7Var != null) {
                            pl8Var2.b(rg7Var, pl8Var2.a);
                        }
                    }
                    if (cnVar.h == null) {
                        return false;
                    }
                }
                if (z && (s24Var2 = this.G0) != null) {
                    if (this.H0 == null) {
                        this.H0 = new u5g(2, this);
                    }
                    ((ActionBarOverlayLayout) s24Var2).f(cnVar.h, this.H0);
                }
                cnVar.h.w();
                if (!callback.onCreatePanelMenu(i, cnVar.h)) {
                    pl8 pl8Var4 = cnVar.h;
                    if (pl8Var4 != null) {
                        if (pl8Var4 != null) {
                            pl8Var4.r(cnVar.i);
                        }
                        cnVar.h = null;
                    }
                    if (z && (s24Var = this.G0) != null) {
                        ((ActionBarOverlayLayout) s24Var).f(null, this.H0);
                    }
                    return false;
                }
                cnVar.o = false;
            }
            cnVar.h.w();
            Bundle bundle = cnVar.p;
            if (bundle != null) {
                cnVar.h.s(bundle);
                cnVar.p = null;
            }
            if (!callback.onPreparePanel(0, cnVar.g, cnVar.h)) {
                if (z && (s24Var3 = this.G0) != null) {
                    ((ActionBarOverlayLayout) s24Var3).f(null, this.H0);
                }
                cnVar.h.v();
                return false;
            }
            cnVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            cnVar.h.v();
        }
        cnVar.k = true;
        cnVar.l = false;
        this.b1 = cnVar;
        return true;
    }

    public final void G() {
        if (this.O0) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void H() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.u1 != null && (y(0).m || this.J0 != null)) {
                z = true;
            }
            if (z && this.v1 == null) {
                this.v1 = xm.b(this.u1, this);
            } else {
                if (z || (onBackInvokedCallback = this.v1) == null) {
                    return;
                }
                xm.c(this.u1, onBackInvokedCallback);
                this.v1 = null;
            }
        }
    }

    @Override // defpackage.rm
    public final void a() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.D0 != null) {
            z();
            if (this.D0.z()) {
                return;
            }
            A(0);
        }
    }

    @Override // defpackage.rm
    public final void c() throws PackageManager.NameNotFoundException {
        String strM;
        this.d1 = true;
        l(false, true);
        w();
        Object obj = this.y0;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strM = a24.M(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                strM = null;
            }
            if (strM != null) {
                n1g n1gVar = this.D0;
                if (n1gVar == null) {
                    this.q1 = true;
                } else {
                    n1gVar.V(true);
                }
            }
            synchronized (rm.w0) {
                rm.f(this);
                rm.Z.add(new WeakReference(this));
            }
        }
        this.g1 = new Configuration(this.z0.getResources().getConfiguration());
        this.e1 = true;
    }

    @Override // defpackage.nl8
    public final boolean d(pl8 pl8Var, MenuItem menuItem) {
        cn cnVar;
        Window.Callback callback = this.A0.getCallback();
        if (callback != null && !this.f1) {
            pl8 pl8VarK = pl8Var.k();
            cn[] cnVarArr = this.a1;
            int length = cnVarArr != null ? cnVarArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    cnVar = cnVarArr[i];
                    if (cnVar != null && cnVar.h == pl8VarK) {
                        break;
                    }
                    i++;
                } else {
                    cnVar = null;
                    break;
                }
            }
            if (cnVar != null) {
                return callback.onMenuItemSelected(cnVar.a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    @Override // defpackage.rm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.y0
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L11
            java.lang.Object r0 = defpackage.rm.w0
            monitor-enter(r0)
            defpackage.rm.f(r3)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r3
        L11:
            boolean r0 = r3.n1
            if (r0 == 0) goto L20
            android.view.Window r0 = r3.A0
            android.view.View r0 = r0.getDecorView()
            sm r1 = r3.p1
            r0.removeCallbacks(r1)
        L20:
            r0 = 1
            r3.f1 = r0
            int r0 = r3.h1
            r1 = -100
            if (r0 == r1) goto L4d
            java.lang.Object r0 = r3.y0
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L4d
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L4d
            kgd r0 = defpackage.dn.w1
            java.lang.Object r1 = r3.y0
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.h1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L5c
        L4d:
            kgd r0 = defpackage.dn.w1
            java.lang.Object r1 = r3.y0
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L5c:
            n1g r0 = r3.D0
            if (r0 == 0) goto L63
            r0.I()
        L63:
            zm r0 = r3.l1
            if (r0 == 0) goto L6a
            r0.y()
        L6a:
            zm r3 = r3.m1
            if (r3 == 0) goto L71
            r3.y()
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn.e():void");
    }

    @Override // defpackage.rm
    public final boolean g(int i) {
        if (i == 8) {
            i = 108;
        } else if (i == 9) {
            i = 109;
        }
        if (this.Y0 && i == 108) {
            return false;
        }
        if (this.U0 && i == 1) {
            this.U0 = false;
        }
        if (i == 1) {
            G();
            this.Y0 = true;
            return true;
        }
        if (i == 2) {
            G();
            this.S0 = true;
            return true;
        }
        if (i == 5) {
            G();
            this.T0 = true;
            return true;
        }
        if (i == 10) {
            G();
            this.W0 = true;
            return true;
        }
        if (i == 108) {
            G();
            this.U0 = true;
            return true;
        }
        if (i != 109) {
            return this.A0.requestFeature(i);
        }
        G();
        this.V0 = true;
        return true;
    }

    @Override // defpackage.rm
    public final void h(int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        v();
        ViewGroup viewGroup = (ViewGroup) this.P0.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.z0).inflate(i, viewGroup);
        this.B0.a(this.A0.getCallback());
    }

    @Override // defpackage.rm
    public final void i(View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        v();
        ViewGroup viewGroup = (ViewGroup) this.P0.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.B0.a(this.A0.getCallback());
    }

    @Override // defpackage.rm
    public final void j(View view, ViewGroup.LayoutParams layoutParams) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        v();
        ViewGroup viewGroup = (ViewGroup) this.P0.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.B0.a(this.A0.getCallback());
    }

    @Override // defpackage.rm
    public final void k(CharSequence charSequence) {
        this.F0 = charSequence;
        s24 s24Var = this.G0;
        if (s24Var != null) {
            s24Var.setWindowTitle(charSequence);
            return;
        }
        n1g n1gVar = this.D0;
        if (n1gVar != null) {
            n1gVar.X(charSequence);
            return;
        }
        TextView textView = this.Q0;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean l(boolean r13, boolean r14) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn.l(boolean, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(android.view.Window r8) {
        /*
            r7 = this;
            android.view.Window r0 = r7.A0
            java.lang.String r1 = "AppCompat has already installed itself into the Window"
            if (r0 != 0) goto L80
            android.view.Window$Callback r0 = r8.getCallback()
            boolean r2 = r0 instanceof defpackage.ym
            if (r2 != 0) goto L7a
            ym r1 = new ym
            r1.<init>(r7, r0)
            r7.B0 = r1
            r8.setCallback(r1)
            int[] r0 = defpackage.dn.x1
            android.content.Context r1 = r7.z0
            r2 = 0
            android.content.res.TypedArray r0 = r1.obtainStyledAttributes(r2, r0)
            r3 = 0
            boolean r4 = r0.hasValue(r3)
            if (r4 == 0) goto L3f
            int r3 = r0.getResourceId(r3, r3)
            if (r3 == 0) goto L3f
            gn r4 = defpackage.gn.a()
            monitor-enter(r4)
            mbc r5 = r4.a     // Catch: java.lang.Throwable -> L3c
            r6 = 1
            android.graphics.drawable.Drawable r1 = r5.e(r3, r1, r6)     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)
            goto L40
        L3c:
            r7 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r7
        L3f:
            r1 = r2
        L40:
            if (r1 == 0) goto L45
            r8.setBackgroundDrawable(r1)
        L45:
            r0.recycle()
            r7.A0 = r8
            int r8 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r8 < r0) goto L79
            android.window.OnBackInvokedDispatcher r8 = r7.u1
            if (r8 != 0) goto L79
            if (r8 == 0) goto L5f
            android.window.OnBackInvokedCallback r0 = r7.v1
            if (r0 == 0) goto L5f
            defpackage.xm.c(r8, r0)
            r7.v1 = r2
        L5f:
            java.lang.Object r8 = r7.y0
            boolean r0 = r8 instanceof android.app.Activity
            if (r0 == 0) goto L74
            android.app.Activity r8 = (android.app.Activity) r8
            android.view.Window r0 = r8.getWindow()
            if (r0 == 0) goto L74
            android.window.OnBackInvokedDispatcher r8 = defpackage.xm.a(r8)
            r7.u1 = r8
            goto L76
        L74:
            r7.u1 = r2
        L76:
            r7.H()
        L79:
            return
        L7a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r1)
            throw r7
        L80:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn.m(android.view.Window):void");
    }

    public final void o(int i, cn cnVar, pl8 pl8Var) {
        if (pl8Var == null) {
            if (cnVar == null && i >= 0) {
                cn[] cnVarArr = this.a1;
                if (i < cnVarArr.length) {
                    cnVar = cnVarArr[i];
                }
            }
            if (cnVar != null) {
                pl8Var = cnVar.h;
            }
        }
        if ((cnVar == null || cnVar.m) && !this.f1) {
            ym ymVar = this.B0;
            Window.Callback callback = this.A0.getCallback();
            ymVar.getClass();
            try {
                ymVar.X = true;
                callback.onPanelClosed(i, pl8Var);
            } finally {
                ymVar.X = false;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View onCreateView(android.view.View r8, java.lang.String r9, android.content.Context r10, android.util.AttributeSet r11) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    public final void p(pl8 pl8Var) {
        i7 i7Var;
        if (this.Z0) {
            return;
        }
        this.Z0 = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.G0;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((cme) actionBarOverlayLayout.w0).a.a;
        if (actionMenuView != null && (i7Var = actionMenuView.w0) != null) {
            i7Var.g();
            f7 f7Var = i7Var.I0;
            if (f7Var != null && f7Var.b()) {
                f7Var.j.dismiss();
            }
        }
        Window.Callback callback = this.A0.getCallback();
        if (callback != null && !this.f1) {
            callback.onPanelClosed(108, pl8Var);
        }
        this.Z0 = false;
    }

    public final void q(cn cnVar, boolean z) {
        bn bnVar;
        s24 s24Var;
        if (z && cnVar.a == 0 && (s24Var = this.G0) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) s24Var;
            actionBarOverlayLayout.e();
            if (((cme) actionBarOverlayLayout.w0).a.p()) {
                p(cnVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.z0.getSystemService("window");
        if (windowManager != null && cnVar.m && (bnVar = cnVar.e) != null) {
            windowManager.removeView(bnVar);
            if (z) {
                o(cnVar.a, cnVar, null);
            }
        }
        cnVar.k = false;
        cnVar.l = false;
        cnVar.m = false;
        cnVar.f = null;
        cnVar.n = true;
        if (this.b1 == cnVar) {
            this.b1 = null;
        }
        if (cnVar.a == 0) {
            H();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r6.j() != false) goto L20;
     */
    @Override // defpackage.nl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(defpackage.pl8 r6) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r5 = this;
            s24 r6 = r5.G0
            r0 = 1
            r1 = 0
            if (r6 == 0) goto Ld3
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.e()
            t24 r6 = r6.w0
            cme r6 = (defpackage.cme) r6
            androidx.appcompat.widget.Toolbar r6 = r6.a
            int r2 = r6.getVisibility()
            if (r2 != 0) goto Ld3
            androidx.appcompat.widget.ActionMenuView r6 = r6.a
            if (r6 == 0) goto Ld3
            boolean r6 = r6.o
            if (r6 == 0) goto Ld3
            android.content.Context r6 = r5.z0
            android.view.ViewConfiguration r6 = android.view.ViewConfiguration.get(r6)
            boolean r6 = r6.hasPermanentMenuKey()
            if (r6 == 0) goto L4a
            s24 r6 = r5.G0
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.e()
            t24 r6 = r6.w0
            cme r6 = (defpackage.cme) r6
            androidx.appcompat.widget.Toolbar r6 = r6.a
            androidx.appcompat.widget.ActionMenuView r6 = r6.a
            if (r6 == 0) goto Ld3
            i7 r6 = r6.w0
            if (r6 == 0) goto Ld3
            q36 r2 = r6.J0
            if (r2 != 0) goto L4a
            boolean r6 = r6.j()
            if (r6 == 0) goto Ld3
        L4a:
            android.view.Window r6 = r5.A0
            android.view.Window$Callback r6 = r6.getCallback()
            s24 r2 = r5.G0
            androidx.appcompat.widget.ActionBarOverlayLayout r2 = (androidx.appcompat.widget.ActionBarOverlayLayout) r2
            r2.e()
            t24 r2 = r2.w0
            cme r2 = (defpackage.cme) r2
            androidx.appcompat.widget.Toolbar r2 = r2.a
            boolean r2 = r2.p()
            r3 = 108(0x6c, float:1.51E-43)
            if (r2 == 0) goto L8c
            s24 r0 = r5.G0
            androidx.appcompat.widget.ActionBarOverlayLayout r0 = (androidx.appcompat.widget.ActionBarOverlayLayout) r0
            r0.e()
            t24 r0 = r0.w0
            cme r0 = (defpackage.cme) r0
            androidx.appcompat.widget.Toolbar r0 = r0.a
            androidx.appcompat.widget.ActionMenuView r0 = r0.a
            if (r0 == 0) goto L7e
            i7 r0 = r0.w0
            if (r0 == 0) goto L7e
            boolean r0 = r0.g()
        L7e:
            boolean r0 = r5.f1
            if (r0 != 0) goto Le0
            cn r5 = r5.y(r1)
            pl8 r5 = r5.h
            r6.onPanelClosed(r3, r5)
            goto Le0
        L8c:
            if (r6 == 0) goto Le0
            boolean r2 = r5.f1
            if (r2 != 0) goto Le0
            boolean r2 = r5.n1
            if (r2 == 0) goto La9
            int r2 = r5.o1
            r0 = r0 & r2
            if (r0 == 0) goto La9
            android.view.Window r0 = r5.A0
            android.view.View r0 = r0.getDecorView()
            sm r2 = r5.p1
            r0.removeCallbacks(r2)
            r2.run()
        La9:
            cn r0 = r5.y(r1)
            pl8 r2 = r0.h
            if (r2 == 0) goto Le0
            boolean r4 = r0.o
            if (r4 != 0) goto Le0
            android.view.View r4 = r0.g
            boolean r1 = r6.onPreparePanel(r1, r4, r2)
            if (r1 == 0) goto Le0
            pl8 r0 = r0.h
            r6.onMenuOpened(r3, r0)
            s24 r5 = r5.G0
            androidx.appcompat.widget.ActionBarOverlayLayout r5 = (androidx.appcompat.widget.ActionBarOverlayLayout) r5
            r5.e()
            t24 r5 = r5.w0
            cme r5 = (defpackage.cme) r5
            androidx.appcompat.widget.Toolbar r5 = r5.a
            r5.w()
            goto Le0
        Ld3:
            cn r6 = r5.y(r1)
            r6.n = r0
            r5.q(r6, r1)
            r0 = 0
            r5.D(r6, r0)
        Le0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn.r(pl8):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean t(android.view.KeyEvent r7) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn.t(android.view.KeyEvent):boolean");
    }

    public final void u(int i) {
        cn cnVarY = y(i);
        if (cnVarY.h != null) {
            Bundle bundle = new Bundle();
            cnVarY.h.t(bundle);
            if (bundle.size() > 0) {
                cnVarY.p = bundle;
            }
            cnVarY.h.w();
            cnVarY.h.clear();
        }
        cnVarY.o = true;
        cnVarY.n = true;
        if ((i == 108 || i == 0) && this.G0 != null) {
            cn cnVarY2 = y(0);
            cnVarY2.k = false;
            F(cnVarY2, null);
        }
    }

    public final void v() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        int i = 2;
        int i2 = 1;
        if (this.O0) {
            return;
        }
        int[] iArr = nwb.AppCompatTheme;
        Context context = this.z0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(nwb.AppCompatTheme_windowActionBar)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(nwb.AppCompatTheme_windowNoTitle, false)) {
            g(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(nwb.AppCompatTheme_windowActionBar, false)) {
            g(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(nwb.AppCompatTheme_windowActionBarOverlay, false)) {
            g(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(nwb.AppCompatTheme_windowActionModeOverlay, false)) {
            g(10);
        }
        this.X0 = typedArrayObtainStyledAttributes.getBoolean(nwb.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        w();
        this.A0.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.Y0) {
            viewGroup = this.W0 ? (ViewGroup) layoutInflaterFrom.inflate(asb.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(asb.abc_screen_simple, (ViewGroup) null);
        } else if (this.X0) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(asb.abc_dialog_title_material, (ViewGroup) null);
            this.V0 = false;
            this.U0 = false;
        } else if (this.U0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(ylb.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new ar3(context, typedValue.resourceId) : context).inflate(asb.abc_screen_toolbar, (ViewGroup) null);
            s24 s24Var = (s24) viewGroup.findViewById(pob.decor_content_parent);
            this.G0 = s24Var;
            s24Var.setWindowCallback(this.A0.getCallback());
            if (this.V0) {
                ((ActionBarOverlayLayout) this.G0).d(109);
            }
            if (this.S0) {
                ((ActionBarOverlayLayout) this.G0).d(2);
            }
            if (this.T0) {
                ((ActionBarOverlayLayout) this.G0).d(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sb = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
            sb.append(this.U0);
            sb.append(", windowActionBarOverlay: ");
            sb.append(this.V0);
            sb.append(", android:windowIsFloating: ");
            sb.append(this.X0);
            sb.append(", windowActionModeOverlay: ");
            sb.append(this.W0);
            sb.append(", windowNoTitle: ");
            throw new IllegalArgumentException(hr1.j(sb, this.Y0, " }"));
        }
        gvf gvfVar = new gvf(i, this);
        WeakHashMap weakHashMap = eaf.a;
        t9f.u(viewGroup, gvfVar);
        if (this.G0 == null) {
            this.Q0 = (TextView) viewGroup.findViewById(pob.title);
        }
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(pob.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.A0.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.A0.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c9(i2, this));
        this.P0 = viewGroup;
        Object obj = this.y0;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.F0;
        if (!TextUtils.isEmpty(title)) {
            s24 s24Var2 = this.G0;
            if (s24Var2 != null) {
                s24Var2.setWindowTitle(title);
            } else {
                n1g n1gVar = this.D0;
                if (n1gVar != null) {
                    n1gVar.X(title);
                } else {
                    TextView textView = this.Q0;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.P0.findViewById(R.id.content);
        View decorView = this.A0.getDecorView();
        contentFrameLayout2.y0.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(nwb.AppCompatTheme);
        typedArrayObtainStyledAttributes2.getValue(nwb.AppCompatTheme_windowMinWidthMajor, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(nwb.AppCompatTheme_windowMinWidthMinor, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(nwb.AppCompatTheme_windowFixedWidthMajor)) {
            typedArrayObtainStyledAttributes2.getValue(nwb.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(nwb.AppCompatTheme_windowFixedWidthMinor)) {
            typedArrayObtainStyledAttributes2.getValue(nwb.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(nwb.AppCompatTheme_windowFixedHeightMajor)) {
            typedArrayObtainStyledAttributes2.getValue(nwb.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(nwb.AppCompatTheme_windowFixedHeightMinor)) {
            typedArrayObtainStyledAttributes2.getValue(nwb.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.O0 = true;
        cn cnVarY = y(0);
        if (this.f1 || cnVarY.h != null) {
            return;
        }
        A(108);
    }

    public final void w() {
        if (this.A0 == null) {
            Object obj = this.y0;
            if (obj instanceof Activity) {
                m(((Activity) obj).getWindow());
            }
        }
        if (this.A0 == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final ibe x(Context context) {
        if (this.l1 == null) {
            if (it4.X == null) {
                Context applicationContext = context.getApplicationContext();
                LocationManager locationManager = (LocationManager) applicationContext.getSystemService("location");
                it4 it4Var = new it4();
                it4Var.c = new t1e();
                it4Var.a = applicationContext;
                it4Var.b = locationManager;
                it4.X = it4Var;
            }
            this.l1 = new zm(this, it4.X);
        }
        return this.l1;
    }

    public final cn y(int i) {
        cn[] cnVarArr = this.a1;
        if (cnVarArr == null || cnVarArr.length <= i) {
            cn[] cnVarArr2 = new cn[i + 1];
            if (cnVarArr != null) {
                System.arraycopy(cnVarArr, 0, cnVarArr2, 0, cnVarArr.length);
            }
            this.a1 = cnVarArr2;
            cnVarArr = cnVarArr2;
        }
        cn cnVar = cnVarArr[i];
        if (cnVar != null) {
            return cnVar;
        }
        cn cnVar2 = new cn();
        cnVar2.a = i;
        cnVar2.n = false;
        cnVarArr[i] = cnVar2;
        return cnVar2;
    }

    public final void z() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        v();
        if (this.U0 && this.D0 == null) {
            Object obj = this.y0;
            if (obj instanceof Activity) {
                this.D0 = new trf((Activity) obj, this.V0);
            } else if (obj instanceof Dialog) {
                this.D0 = new trf((Dialog) obj);
            }
            n1g n1gVar = this.D0;
            if (n1gVar != null) {
                n1gVar.V(this.q1);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
