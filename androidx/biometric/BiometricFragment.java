package androidx.biometric;

import android.content.Context;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.a;
import androidx.fragment.app.c;
import defpackage.b2b;
import defpackage.bm0;
import defpackage.c27;
import defpackage.cm0;
import defpackage.ex;
import defpackage.fw1;
import defpackage.fzd;
import defpackage.gtb;
import defpackage.h2g;
import defpackage.hd0;
import defpackage.k70;
import defpackage.lp;
import defpackage.m70;
import defpackage.m7c;
import defpackage.mn;
import defpackage.nlb;
import defpackage.oa2;
import defpackage.pl0;
import defpackage.ql0;
import defpackage.rl0;
import defpackage.sl0;
import defpackage.stf;
import defpackage.tl0;
import defpackage.ul0;
import defpackage.vb9;
import defpackage.vl0;
import defpackage.yl0;

/* loaded from: classes.dex */
public class BiometricFragment extends a {
    public final Handler p1 = new Handler(Looper.getMainLooper());
    public BiometricViewModel q1;

    @Override // androidx.fragment.app.a
    public final void N0() {
        int i;
        this.W0 = true;
        if (Build.VERSION.SDK_INT == 29) {
            BiometricViewModel biometricViewModel = this.q1;
            ex exVar = biometricViewModel.c;
            if (exVar != null) {
                stf stfVar = biometricViewModel.d;
                i = exVar.c;
                if (i == 0) {
                    i = stfVar != null ? 15 : 255;
                }
            } else {
                i = 0;
            }
            if (h2g.p(i)) {
                BiometricViewModel biometricViewModel2 = this.q1;
                biometricViewModel2.m = true;
                this.p1.postDelayed(new vl0(biometricViewModel2, 2), 250L);
            }
        }
    }

    @Override // androidx.fragment.app.a
    public final void O0() {
        this.W0 = true;
    }

    public final void f1(int i) {
        if (i == 3 || !this.q1.m) {
            h1();
            BiometricViewModel biometricViewModel = this.q1;
            if (biometricViewModel.f == null) {
                biometricViewModel.f = new mn(8);
            }
            mn mnVar = biometricViewModel.f;
            CancellationSignal cancellationSignal = (CancellationSignal) mnVar.c;
            if (cancellationSignal != null) {
                try {
                    fw1.a(cancellationSignal);
                } catch (NullPointerException unused) {
                }
                mnVar.c = null;
            }
            mnVar.getClass();
        }
    }

    public final void g1() {
        BiometricViewModel biometricViewModel = this.q1;
        biometricViewModel.i = false;
        biometricViewModel.i = false;
        if (p0()) {
            c cVarG0 = g0();
            FingerprintDialogFragment fingerprintDialogFragment = (FingerprintDialogFragment) cVarG0.E("androidx.biometric.FingerprintDialogFragment");
            if (fingerprintDialogFragment != null) {
                if (fingerprintDialogFragment.p0()) {
                    fingerprintDialogFragment.f1();
                } else {
                    hd0 hd0Var = new hd0(cVarG0);
                    hd0Var.h(fingerprintDialogFragment);
                    hd0Var.d(true);
                }
            }
        }
        if (!this.q1.k && p0()) {
            hd0 hd0Var2 = new hd0(g0());
            hd0Var2.h(this);
            hd0Var2.d(true);
        }
        Context contextE0 = e0();
        if (contextE0 != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT != 29) {
                return;
            }
            int i = nlb.delay_showing_prompt_models;
            if (str == null) {
                return;
            }
            for (String str2 : contextE0.getResources().getStringArray(i)) {
                if (str.equals(str2)) {
                    BiometricViewModel biometricViewModel2 = this.q1;
                    biometricViewModel2.l = true;
                    this.p1.postDelayed(new vl0(biometricViewModel2, 1), 600L);
                    return;
                }
            }
        }
    }

    public final void h1() {
        if (c0() == null || this.q1.d == null) {
            return;
        }
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
    }

    public final void i1(int i, CharSequence charSequence) {
        BiometricViewModel biometricViewModel = this.q1;
        if (!biometricViewModel.k && biometricViewModel.j) {
            biometricViewModel.j = false;
            new Handler(Looper.getMainLooper()).post(new pl0(this, i, charSequence));
        }
        g1();
    }

    public final void j1(yl0 yl0Var) {
        BiometricViewModel biometricViewModel = this.q1;
        if (biometricViewModel.j) {
            biometricViewModel.j = false;
            new Handler(Looper.getMainLooper()).post(new pl0(this, yl0Var));
        }
        g1();
    }

    public final void k1() {
        if (this.q1.i || e0() == null) {
            return;
        }
        BiometricViewModel biometricViewModel = this.q1;
        biometricViewModel.i = true;
        biometricViewModel.j = true;
        h1();
        BiometricPrompt.Builder builderD = rl0.d(V0().getApplicationContext());
        BiometricViewModel biometricViewModel2 = this.q1;
        ex exVar = biometricViewModel2.c;
        CharSequence charSequence = exVar != null ? (CharSequence) exVar.o : null;
        biometricViewModel2.getClass();
        ex exVar2 = this.q1.c;
        CharSequence charSequence2 = exVar2 != null ? (CharSequence) exVar2.X : null;
        if (charSequence != null) {
            rl0.g(builderD, charSequence);
        }
        if (charSequence2 != null) {
            rl0.e(builderD, charSequence2);
        }
        CharSequence charSequenceE = this.q1.e();
        if (!TextUtils.isEmpty(charSequenceE)) {
            this.q1.getClass();
            c27 c27Var = new c27(1);
            BiometricViewModel biometricViewModel3 = this.q1;
            if (biometricViewModel3.g == null) {
                biometricViewModel3.g = new cm0(biometricViewModel3);
            }
            rl0.f(builderD, charSequenceE, c27Var, biometricViewModel3.g);
        }
        int i = Build.VERSION.SDK_INT;
        ex exVar3 = this.q1.c;
        int i2 = 0;
        sl0.a(builderD, exVar3 == null || exVar3.b);
        BiometricViewModel biometricViewModel4 = this.q1;
        ex exVar4 = biometricViewModel4.c;
        if (exVar4 != null) {
            stf stfVar = biometricViewModel4.d;
            i2 = exVar4.c;
            if (i2 == 0) {
                i2 = stfVar != null ? 15 : 255;
            }
        }
        if (i >= 30) {
            tl0.a(builderD, i2);
        } else {
            sl0.b(builderD, h2g.p(i2));
        }
        BiometricPrompt biometricPromptC = rl0.c(builderD);
        Context contextE0 = e0();
        BiometricPrompt.CryptoObject cryptoObjectW = lp.W(this.q1.d);
        BiometricViewModel biometricViewModel5 = this.q1;
        if (biometricViewModel5.f == null) {
            biometricViewModel5.f = new mn(8);
        }
        mn mnVar = biometricViewModel5.f;
        if (((CancellationSignal) mnVar.c) == null) {
            ((oa2) mnVar.b).getClass();
            mnVar.c = fw1.b();
        }
        CancellationSignal cancellationSignal = (CancellationSignal) mnVar.c;
        ul0 ul0Var = new ul0();
        BiometricViewModel biometricViewModel6 = this.q1;
        if (biometricViewModel6.e == null) {
            biometricViewModel6.e = new b2b(new bm0(biometricViewModel6));
        }
        b2b b2bVar = biometricViewModel6.e;
        if (((BiometricPrompt.AuthenticationCallback) b2bVar.b) == null) {
            b2bVar.b = k70.a((m70) b2bVar.c);
        }
        BiometricPrompt.AuthenticationCallback authenticationCallback = (BiometricPrompt.AuthenticationCallback) b2bVar.b;
        try {
            if (cryptoObjectW == null) {
                rl0.b(biometricPromptC, cancellationSignal, ul0Var, authenticationCallback);
            } else {
                rl0.a(biometricPromptC, cryptoObjectW, cancellationSignal, ul0Var, authenticationCallback);
            }
        } catch (NullPointerException unused) {
            i1(1, contextE0 != null ? contextE0.getString(gtb.default_error_msg) : "");
        }
    }

    @Override // androidx.fragment.app.a
    public final void t0(int i, int i2, Intent intent) {
        super.t0(i, i2, intent);
        if (i == 1) {
            this.q1.k = false;
            if (i2 == -1) {
                j1(new yl0(null, 1));
            } else {
                i1(10, i0(gtb.generic_error_user_canceled));
            }
        }
    }

    @Override // androidx.fragment.app.a
    public final void w0(Bundle bundle) {
        super.w0(bundle);
        if (c0() == null) {
            return;
        }
        BiometricViewModel biometricViewModel = (BiometricViewModel) new fzd(c0()).a(m7c.a(BiometricViewModel.class));
        this.q1 = biometricViewModel;
        if (biometricViewModel.n == null) {
            biometricViewModel.n = new vb9();
        }
        biometricViewModel.n.e(this, new ql0(this, 0));
        BiometricViewModel biometricViewModel2 = this.q1;
        if (biometricViewModel2.o == null) {
            biometricViewModel2.o = new vb9();
        }
        biometricViewModel2.o.e(this, new ql0(this, 1));
        BiometricViewModel biometricViewModel3 = this.q1;
        if (biometricViewModel3.p == null) {
            biometricViewModel3.p = new vb9();
        }
        biometricViewModel3.p.e(this, new ql0(this, 2));
        BiometricViewModel biometricViewModel4 = this.q1;
        if (biometricViewModel4.q == null) {
            biometricViewModel4.q = new vb9();
        }
        biometricViewModel4.q.e(this, new ql0(this, 3));
        BiometricViewModel biometricViewModel5 = this.q1;
        if (biometricViewModel5.r == null) {
            biometricViewModel5.r = new vb9();
        }
        biometricViewModel5.r.e(this, new ql0(this, 4));
        BiometricViewModel biometricViewModel6 = this.q1;
        if (biometricViewModel6.s == null) {
            biometricViewModel6.s = new vb9();
        }
        biometricViewModel6.s.e(this, new ql0(this, 5));
    }
}
