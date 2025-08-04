package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.security.identity.IdentityCredential;
import androidx.biometric.BiometricViewModel;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* loaded from: classes.dex */
public final class j70 extends BiometricPrompt.AuthenticationCallback {
    public final /* synthetic */ m70 a;

    public j70(m70 m70Var) {
        this.a = m70Var;
    }

    @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.a.a(i, charSequence);
    }

    @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationFailed() {
        WeakReference weakReference = ((bm0) this.a).a;
        if (weakReference.get() == null || !((BiometricViewModel) weakReference.get()).j) {
            return;
        }
        BiometricViewModel biometricViewModel = (BiometricViewModel) weakReference.get();
        if (biometricViewModel.q == null) {
            biometricViewModel.q = new vb9();
        }
        BiometricViewModel.j(biometricViewModel.q, Boolean.TRUE);
    }

    @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }

    @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential identityCredentialB;
        stf stfVar = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher cipherD = pw3.d(cryptoObject);
            if (cipherD != null) {
                stfVar = new stf(cipherD);
            } else {
                Signature signatureF = pw3.f(cryptoObject);
                if (signatureF != null) {
                    stfVar = new stf();
                    stfVar.a = signatureF;
                    stfVar.b = null;
                    stfVar.c = null;
                    stfVar.o = null;
                } else {
                    Mac macE = pw3.e(cryptoObject);
                    if (macE != null) {
                        stfVar = new stf();
                        stfVar.a = null;
                        stfVar.b = null;
                        stfVar.c = macE;
                        stfVar.o = null;
                    } else if (Build.VERSION.SDK_INT >= 30 && (identityCredentialB = qw3.b(cryptoObject)) != null) {
                        stfVar = new stf();
                        stfVar.a = null;
                        stfVar.b = null;
                        stfVar.c = null;
                        stfVar.o = identityCredentialB;
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        int iA = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                iA = l70.a(authenticationResult);
            }
        } else if (i != 29) {
            iA = 2;
        }
        this.a.b(new yl0(stfVar, iA));
    }
}
