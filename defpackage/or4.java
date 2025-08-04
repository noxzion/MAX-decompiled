package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public class or4 extends nr4 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.mr4
    public void a(x7e x7eVar, x7e x7eVar2, Window window, View view, boolean z, boolean z2) {
        osf osfVar;
        gt0.J(window, false);
        x7eVar.getClass();
        window.setStatusBarColor(0);
        x7eVar2.getClass();
        window.setNavigationBarColor(0);
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(true);
        mod modVar = new mod(view);
        if (Build.VERSION.SDK_INT >= 30) {
            psf psfVar = new psf(window.getInsetsController(), modVar);
            psfVar.l = window;
            osfVar = psfVar;
        } else {
            osfVar = new osf(window, modVar);
        }
        osfVar.H(!z);
        osfVar.G(true ^ z2);
    }
}
