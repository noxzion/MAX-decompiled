package defpackage;

import android.hardware.display.DisplayManager;
import android.os.Handler;

/* loaded from: classes.dex */
public final class r4f implements DisplayManager.DisplayListener, q4f {
    public final /* synthetic */ int a = 1;
    public final DisplayManager b;
    public Object c;

    public r4f(u4f u4fVar, DisplayManager displayManager) {
        this.c = u4fVar;
        this.b = displayManager;
    }

    private final void a(int i) {
    }

    private final void d(int i) {
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }

    @Override // defpackage.q4f
    public void b(xle xleVar) {
        this.c = xleVar;
        Handler handlerM = mze.m(null);
        DisplayManager displayManager = this.b;
        displayManager.registerDisplayListener(this, handlerM);
        xleVar.c(displayManager.getDisplay(0));
    }

    @Override // defpackage.q4f
    public void c() {
        this.b.unregisterDisplayListener(this);
        this.c = null;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
        int i2 = this.a;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        switch (this.a) {
            case 0:
                if (i == 0) {
                    u4f.a((u4f) this.c, this.b.getDisplay(0));
                    break;
                }
                break;
            default:
                xle xleVar = (xle) this.c;
                if (xleVar != null && i == 0) {
                    xleVar.c(this.b.getDisplay(0));
                    break;
                }
                break;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
        int i2 = this.a;
    }

    public r4f(DisplayManager displayManager) {
        this.b = displayManager;
    }
}
