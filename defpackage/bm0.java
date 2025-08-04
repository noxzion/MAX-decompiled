package defpackage;

import androidx.biometric.BiometricViewModel;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class bm0 extends m70 {
    public final WeakReference a;

    public bm0(BiometricViewModel biometricViewModel) {
        this.a = new WeakReference(biometricViewModel);
    }

    @Override // defpackage.m70
    public final void a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.a;
        if (weakReference.get() == null || ((BiometricViewModel) weakReference.get()).k || !((BiometricViewModel) weakReference.get()).j) {
            return;
        }
        ((BiometricViewModel) weakReference.get()).f(new ol0(i, charSequence));
    }

    @Override // defpackage.m70
    public final void b(yl0 yl0Var) {
        int i;
        WeakReference weakReference = this.a;
        if (weakReference.get() == null || !((BiometricViewModel) weakReference.get()).j) {
            return;
        }
        int i2 = -1;
        if (yl0Var.b == -1) {
            BiometricViewModel biometricViewModel = (BiometricViewModel) weakReference.get();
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
            if ((i & 32767) != 0 && !h2g.p(i)) {
                i2 = 2;
            }
            yl0Var = new yl0(yl0Var.a, i2);
        }
        BiometricViewModel biometricViewModel2 = (BiometricViewModel) weakReference.get();
        if (biometricViewModel2.n == null) {
            biometricViewModel2.n = new vb9();
        }
        BiometricViewModel.j(biometricViewModel2.n, yl0Var);
    }
}
