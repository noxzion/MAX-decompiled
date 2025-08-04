package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public abstract class mr4 {
    /* JADX WARN: Multi-variable type inference failed */
    public void a(x7e x7eVar, x7e x7eVar2, Window window, View view, boolean z, boolean z2) {
        osf osfVar;
        gt0.J(window, false);
        window.setStatusBarColor(z ? x7eVar.b : x7eVar.a);
        window.setNavigationBarColor(z2 ? x7eVar2.b : x7eVar2.a);
        mod modVar = new mod(view);
        if (Build.VERSION.SDK_INT >= 30) {
            psf psfVar = new psf(window.getInsetsController(), modVar);
            psfVar.l = window;
            osfVar = psfVar;
        } else {
            osfVar = new osf(window, modVar);
        }
        osfVar.H(!z);
        osfVar.G(!z2);
    }
}
