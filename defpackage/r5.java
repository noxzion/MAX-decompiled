package defpackage;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import one.me.android.MainActivity;
import ru.ok.messages.views.fragments.base.FrgBase;

/* loaded from: classes2.dex */
public abstract class r5 extends im implements the {
    public v2b O0;
    public g8 P0;
    public sna Q0;
    public wce R0;
    public int S0;
    public boolean T0;
    public q5 V0;
    public HashMap X0;
    public final HashSet U0 = new HashSet();
    public long W0 = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void X(wce wceVar, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar instanceof FrgBase) {
                FrgBase frgBase = (FrgBase) aVar;
                frgBase.v1 = wceVar;
                View view = frgBase.Y0;
                if (frgBase instanceof ade) {
                    ((ade) frgBase).z(wceVar);
                } else if (view != null) {
                    frgBase.j1();
                }
            } else if (aVar instanceof ade) {
                ((ade) aVar).z(wceVar);
            }
            X(wceVar, aVar.d0().c.f());
        }
    }

    @Override // defpackage.e83
    public final Object H() {
        return this.X0;
    }

    @Override // androidx.fragment.app.b
    public void U() {
        super.U();
        udd.q("r5", "onResumeFragments: " + getLocalClassName() + "@" + hashCode());
        this.T0 = true;
        if (((zy9) ((o2a) ((k93) this.O0.b)).getAccessor().c(zy9.class)).d()) {
            zs7 zs7VarR = ((o2a) ((k93) this.O0.b)).r();
            HashSet hashSet = this.U0;
            int i = wx3.h;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                zs7VarR.c((kh0) it.next());
            }
            hashSet.clear();
        } else {
            d0();
        }
        if (this.Q0 != null) {
            this.Q0 = null;
        }
        g8 g8Var = this.P0;
        if (g8Var != null) {
            c0(g8Var.a, g8Var.b, g8Var.c);
            this.P0 = null;
        }
    }

    public final void Y() {
        super.finish();
        if (((o2a) ((k93) this.O0.b)).n().c.s()) {
            overridePendingTransition(0, R.anim.fade_out);
        }
    }

    public abstract String Z();

    public void a0() {
    }

    @Override // defpackage.im, defpackage.e83, android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e0();
        super.addContentView(view, layoutParams);
    }

    @Override // android.view.ContextThemeWrapper
    public final void applyOverrideConfiguration(Configuration configuration) {
        if (configuration != null) {
            String strQ = ((o2a) vl.b()).n().a.q();
            if (!TextUtils.isEmpty(strQ)) {
                Context baseContext = getBaseContext();
                int i = fja.d;
                configuration.setTo(baseContext.getResources().getConfiguration());
                Locale locale = new Locale(strQ);
                Locale.setDefault(locale);
                configuration.fontScale = 0.0f;
                configuration.setLocale(locale);
            }
        }
        super.applyOverrideConfiguration(configuration);
    }

    @Override // defpackage.im, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        String strQ = ((o2a) vl.b()).n().a.q();
        if (TextUtils.isEmpty(strQ)) {
            super.attachBaseContext(context);
            return;
        }
        int i = fja.d;
        if (!r1g.p(strQ)) {
            Locale locale = new Locale(strQ);
            Locale.setDefault(locale);
            Configuration configuration = new Configuration();
            configuration.fontScale = 0.0f;
            configuration.setLocale(locale);
            configuration.setLayoutDirection(locale);
            context = context.createConfigurationContext(configuration);
        }
        super.attachBaseContext(context);
    }

    public final void b0(View.OnSystemUiVisibilityChangeListener onSystemUiVisibilityChangeListener) {
        View decorView = getWindow().getDecorView();
        decorView.setOnSystemUiVisibilityChangeListener(onSystemUiVisibilityChangeListener);
        decorView.setSystemUiVisibility(t().c ? 3846 : 3862);
    }

    public void c0(int i, int i2, Intent intent) {
    }

    public void d0() {
        udd.n("r5", "onLogout " + getLocalClassName());
        setResult(0);
        finishAffinity();
    }

    public final void e0() {
        xie.G(getWindow().getDecorView(), this);
        getWindow().getDecorView().setTag(frb.view_tree_view_model_store_owner, this);
        ete.X(getWindow().getDecorView(), this);
    }

    public final void f0(int i) {
        Window window = getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(i);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (((o2a) ((k93) this.O0.b)).n().c.s()) {
            return;
        }
        overridePendingTransition(0, 0);
    }

    public final void g0(View.OnSystemUiVisibilityChangeListener onSystemUiVisibilityChangeListener) {
        View decorView = getWindow().getDecorView();
        decorView.setOnSystemUiVisibilityChangeListener(onSystemUiVisibilityChangeListener);
        decorView.setSystemUiVisibility(t().c ? 1792 : 1808);
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        int i;
        Resources.Theme theme = super.getTheme();
        wce wceVarT = t();
        if (wceVarT != null && wceVarT.c && (i = this.S0) != dic.c && i != dic.d && i != dic.e && i != dic.f && i != dic.b) {
            theme.applyStyle(dic.a, true);
        }
        return theme;
    }

    public boolean h0() {
        return this instanceof MainActivity;
    }

    @Override // androidx.fragment.app.b, defpackage.e83, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (this.T0) {
            c0(i, i2, intent);
        } else {
            this.P0 = new g8(i, i2, intent);
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper
    public final void onApplyThemeResource(Resources.Theme theme, int i, boolean z) {
        this.S0 = i;
        super.onApplyThemeResource(theme, i, z);
    }

    @Override // defpackage.e83, android.app.Activity
    public void onBackPressed() {
        View view;
        if (this.T0) {
            for (a aVar : P().c.f()) {
                if (aVar != null && aVar.p0() && !aVar.q0() && (view = aVar.Y0) != null && view.getWindowToken() != null && aVar.Y0.getVisibility() == 0 && (aVar instanceof FrgBase) && ((FrgBase) aVar).o1()) {
                    return;
                }
            }
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.b, defpackage.e83, android.app.Activity
    public void onCreate(Bundle bundle) {
        gtf gtfVar = (gtf) ((o2a) vl.b()).getAccessor().c(gtf.class);
        gtfVar.getClass();
        udd.q("gtf", "enableWorkManager");
        gtfVar.b.d();
        a83 a83Var = (a83) getLastNonConfigurationInstance();
        Object obj = a83Var != null ? a83Var.a : null;
        if (obj == null || !(obj instanceof Map)) {
            this.X0 = new HashMap();
        } else {
            this.X0 = (HashMap) obj;
        }
        this.O0 = new v2b(vl.b());
        this.R0 = ((xce) ((o2a) vl.b()).getAccessor().c(xce.class)).c();
        P().p.add(new xx5() { // from class: p5
            @Override // defpackage.xx5
            public final void a(a aVar) {
                r5 r5Var = this.a;
                r5Var.getClass();
                try {
                    aVar.getClass();
                    ((b9e) ((o2a) ((k93) r5Var.O0.b)).getAccessor().c(b9e.class)).c().getClass();
                } catch (Throwable unused) {
                }
            }
        });
        if (((o2a) ((k93) this.O0.b)).n().c.g.getBoolean("app.pinLock.screenshotEnabled", true)) {
            getWindow().clearFlags(8192);
        } else {
            getWindow().addFlags(8192);
        }
        super.onCreate(bundle);
        udd.q("r5", "onCreate: " + getLocalClassName() + "@" + hashCode());
        if (!((o2a) ((k93) this.O0.b)).n().c.s()) {
            overridePendingTransition(0, 0);
        }
        if (bundle != null) {
            wx3.z(bundle, this.U0);
        }
        ((o2a) ((k93) this.O0.b)).r().d(this);
        this.V0 = new q5(this);
        ((o2a) ((k93) this.O0.b)).r().d(this.V0);
    }

    @Override // defpackage.im, androidx.fragment.app.b, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            ((o2a) ((k93) this.O0.b)).r().f(this);
            ((o2a) ((k93) this.O0.b)).r().f(this.V0);
        } catch (Exception unused) {
        }
        udd.q("r5", "onDestroy: " + getLocalClassName() + "@" + hashCode());
        if (isChangingConfigurations()) {
            return;
        }
        for (Object obj : this.X0.values()) {
            if (obj instanceof yj4) {
                ((yj4) obj).c = 0;
            }
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        for (zkc zkcVar : P().c.f()) {
            if (zkcVar instanceof q77) {
                ((q77) zkcVar).B0(i, keyEvent);
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // defpackage.e83, android.app.Activity
    public void onNewIntent(Intent intent) {
        udd.n("r5", "onNewIntent: intent =" + intent + " " + getLocalClassName() + "@" + hashCode());
        super.onNewIntent(intent);
    }

    @Override // androidx.fragment.app.b, android.app.Activity
    public void onPause() {
        super.onPause();
        udd.q("r5", "onPause: " + getLocalClassName() + "@" + hashCode());
        this.T0 = false;
        if (TextUtils.isEmpty(Z())) {
            return;
        }
        ((o2a) ((k93) this.O0.b)).b().l(SystemClock.elapsedRealtime() - this.W0, Z());
    }

    @Override // androidx.fragment.app.b, defpackage.e83, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        urd.A(this, strArr, iArr);
        if (!this.T0) {
            this.Q0 = new sna(i, strArr, iArr);
        }
        if (Arrays.asList(strArr).contains("android.permission.READ_CONTACTS") && urd.j(this, urd.d)) {
            ((o2a) ((k93) this.O0.b)).p().getClass();
            ((voa) ((noa) ((nqc) oae.b()).getAccessor().c(noa.class))).c();
        }
    }

    @Override // androidx.fragment.app.b, android.app.Activity
    public void onResume() {
        super.onResume();
        this.W0 = SystemClock.elapsedRealtime();
        udd.q("r5", "onResume: " + getLocalClassName() + "@" + hashCode());
        if (TextUtils.isEmpty(Z())) {
            return;
        }
        udd.q("r5", "sendScreen: onResume " + Z());
    }

    @Override // defpackage.e83, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        HashSet hashSet = this.U0;
        int i = wx3.h;
        udd.n("wx3", "onSaveInstanceState");
        bundle.putSerializable("ru.ok.tamtam.extra.EXTRA_UNHANDLED_EVENTS", new ArrayList(hashSet));
    }

    @Override // defpackage.im, androidx.fragment.app.b, android.app.Activity
    public void onStart() {
        super.onStart();
        udd.n("r5", "onStart: " + getLocalClassName() + "@" + hashCode());
    }

    @Override // defpackage.im, androidx.fragment.app.b, android.app.Activity
    public void onStop() {
        super.onStop();
        udd.n("r5", "onStop: " + getLocalClassName() + "@" + hashCode());
    }

    @Override // defpackage.e83, android.app.Activity
    public void onUserLeaveHint() {
        for (a aVar : P().c.f()) {
            if (aVar instanceof FrgBase) {
                ((FrgBase) aVar).getClass();
            }
        }
        super.onUserLeaveHint();
    }

    @Override // defpackage.im, defpackage.e83, android.app.Activity
    public final void setContentView(int i) {
        e0();
        super.setContentView(i);
    }

    @Override // defpackage.the
    public wce t() {
        return this.R0;
    }

    @Override // defpackage.im, defpackage.e83, android.app.Activity
    public void setContentView(View view) {
        e0();
        super.setContentView(view);
    }

    @Override // defpackage.im, defpackage.e83, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e0();
        super.setContentView(view, layoutParams);
    }
}
