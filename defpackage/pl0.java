package defpackage;

import androidx.biometric.BiometricFragment;
import androidx.biometric.BiometricViewModel;

/* loaded from: classes.dex */
public final class pl0 implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ BiometricFragment b;

    public pl0(BiometricFragment biometricFragment, yl0 yl0Var) {
        this.b = biometricFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                BiometricViewModel biometricViewModel = this.b.q1;
                if (biometricViewModel.b == null) {
                    biometricViewModel.b = new am0();
                }
                biometricViewModel.b.x();
                break;
            case 1:
                BiometricViewModel biometricViewModel2 = this.b.q1;
                if (biometricViewModel2.b == null) {
                    biometricViewModel2.b = new am0();
                }
                biometricViewModel2.b.y();
                break;
            default:
                BiometricViewModel biometricViewModel3 = this.b.q1;
                if (biometricViewModel3.b == null) {
                    biometricViewModel3.b = new am0();
                }
                biometricViewModel3.b.z();
                break;
        }
    }

    public pl0(BiometricFragment biometricFragment, int i, CharSequence charSequence) {
        this.b = biometricFragment;
    }

    public pl0(BiometricFragment biometricFragment) {
        this.b = biometricFragment;
    }
}
