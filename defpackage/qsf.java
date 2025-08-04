package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* loaded from: classes.dex */
public final class qsf {
    public final mt0 a;

    public qsf(WindowInsetsController windowInsetsController) {
        this.a = new psf(windowInsetsController, new mod(windowInsetsController));
    }

    public final void a(boolean z) {
        this.a.G(z);
    }

    public final void b(boolean z) {
        this.a.H(z);
    }

    public qsf(Window window, View view) {
        mod modVar = new mod(view);
        if (Build.VERSION.SDK_INT >= 30) {
            psf psfVar = new psf(window.getInsetsController(), modVar);
            psfVar.l = window;
            this.a = psfVar;
            return;
        }
        this.a = new osf(window, modVar);
    }
}
