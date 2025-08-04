package defpackage;

import android.hardware.display.DisplayManager;
import android.view.Display;

/* loaded from: classes.dex */
public final class g3b implements DisplayManager.DisplayListener {
    public final /* synthetic */ k3b a;

    public g3b(k3b k3bVar) {
        this.a = k3bVar;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        k3b k3bVar = this.a;
        Display display = k3bVar.getDisplay();
        if (display == null || display.getDisplayId() != i) {
            return;
        }
        k3bVar.b();
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
