package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.biometric.BiometricFragment;
import androidx.biometric.BiometricViewModel;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class ql0 implements cw9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BiometricFragment b;

    public /* synthetic */ ql0(BiometricFragment biometricFragment, int i) {
        this.a = i;
        this.b = biometricFragment;
    }

    @Override // defpackage.cw9
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                yl0 yl0Var = (yl0) obj;
                if (yl0Var != null) {
                    BiometricFragment biometricFragment = this.b;
                    biometricFragment.j1(yl0Var);
                    BiometricViewModel biometricViewModel = biometricFragment.q1;
                    if (biometricViewModel.n == null) {
                        biometricViewModel.n = new vb9();
                    }
                    BiometricViewModel.j(biometricViewModel.n, null);
                    break;
                }
                break;
            case 1:
                ol0 ol0Var = (ol0) obj;
                if (ol0Var != null) {
                    BiometricFragment biometricFragment2 = this.b;
                    biometricFragment2.getClass();
                    int i = ol0Var.a;
                    switch (i) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                        case 13:
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                            break;
                        case 6:
                        default:
                            i = 8;
                            break;
                    }
                    biometricFragment2.e0();
                    biometricFragment2.h1();
                    CharSequence charSequence = ol0Var.b;
                    if (charSequence == null) {
                        charSequence = biometricFragment2.i0(gtb.default_error_msg) + " " + i;
                    }
                    biometricFragment2.i1(i, charSequence);
                    biometricFragment2.q1.f(null);
                    break;
                }
                break;
            case 2:
                if (((CharSequence) obj) != null) {
                    BiometricFragment biometricFragment3 = this.b;
                    biometricFragment3.h1();
                    biometricFragment3.q1.f(null);
                    break;
                }
                break;
            case 3:
                if (((Boolean) obj).booleanValue()) {
                    BiometricFragment biometricFragment4 = this.b;
                    biometricFragment4.h1();
                    if (biometricFragment4.q1.j) {
                        new Handler(Looper.getMainLooper()).post(new pl0(biometricFragment4));
                    }
                    BiometricViewModel biometricViewModel2 = biometricFragment4.q1;
                    if (biometricViewModel2.q == null) {
                        biometricViewModel2.q = new vb9();
                    }
                    BiometricViewModel.j(biometricViewModel2.q, Boolean.FALSE);
                    break;
                }
                break;
            case 4:
                if (((Boolean) obj).booleanValue()) {
                    BiometricFragment biometricFragment5 = this.b;
                    biometricFragment5.getClass();
                    CharSequence charSequenceE = biometricFragment5.q1.e();
                    if (charSequenceE == null) {
                        charSequenceE = biometricFragment5.i0(gtb.default_error_msg);
                    }
                    biometricFragment5.i1(13, charSequenceE);
                    biometricFragment5.f1(2);
                    biometricFragment5.q1.i(false);
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    BiometricFragment biometricFragment6 = this.b;
                    biometricFragment6.f1(1);
                    biometricFragment6.g1();
                    BiometricViewModel biometricViewModel3 = biometricFragment6.q1;
                    if (biometricViewModel3.s == null) {
                        biometricViewModel3.s = new vb9();
                    }
                    BiometricViewModel.j(biometricViewModel3.s, Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
