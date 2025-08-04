package defpackage;

import android.os.Build;
import androidx.biometric.BiometricFragment;
import androidx.biometric.BiometricViewModel;
import androidx.fragment.app.c;

/* loaded from: classes.dex */
public final class zl0 {
    public c a;

    public final void a(ex exVar, stf stfVar) {
        c cVar = this.a;
        if (cVar == null || cVar.Q()) {
            return;
        }
        c cVar2 = this.a;
        BiometricFragment biometricFragment = (BiometricFragment) cVar2.E("androidx.biometric.BiometricFragment");
        if (biometricFragment == null) {
            biometricFragment = new BiometricFragment();
            hd0 hd0Var = new hd0(cVar2);
            hd0Var.f(0, biometricFragment, "androidx.biometric.BiometricFragment", 1);
            hd0Var.d(true);
            cVar2.A(true);
            cVar2.F();
        }
        if (biometricFragment.c0() == null) {
            return;
        }
        BiometricViewModel biometricViewModel = biometricFragment.q1;
        biometricViewModel.c = exVar;
        int i = exVar.c;
        if (i == 0) {
            i = stfVar != null ? 15 : 255;
        }
        if (Build.VERSION.SDK_INT < 30 && i == 15 && stfVar == null) {
            biometricViewModel.d = lp.k();
        } else {
            biometricViewModel.d = stfVar;
        }
        BiometricViewModel biometricViewModel2 = biometricFragment.q1;
        biometricViewModel2.h = null;
        if (biometricViewModel2.l) {
            biometricFragment.p1.postDelayed(new vl0(biometricFragment), 600L);
        } else {
            biometricFragment.k1();
        }
    }
}
