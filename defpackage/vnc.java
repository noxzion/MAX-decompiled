package defpackage;

import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* loaded from: classes.dex */
public final class vnc extends View {
    public st1 a;
    public Window b;
    public unc c;

    /* JADX INFO: Access modifiers changed from: private */
    public float getBrightness() {
        Window window = this.b;
        if (window == null) {
            return Float.NaN;
        }
        return window.getAttributes().screenBrightness;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightness(float f) {
        if (this.b == null || Float.isNaN(f)) {
            return;
        }
        WindowManager.LayoutParams attributes = this.b.getAttributes();
        attributes.screenBrightness = f;
        this.b.setAttributes(attributes);
    }

    private void setScreenFlashUiInfo(aq6 aq6Var) {
        st1 st1Var = this.a;
        if (st1Var == null) {
            return;
        }
        snc sncVar = snc.b;
        tnc tncVar = new tnc(sncVar, aq6Var);
        tnc tncVarF = st1Var.f();
        st1Var.C.put(sncVar, tncVar);
        tnc tncVarF2 = st1Var.f();
        if (tncVarF2 == null || tncVarF2.equals(tncVarF)) {
            return;
        }
        tnc tncVarF3 = st1Var.f();
        if (tncVarF3 == null) {
            bq6 bq6Var = st1Var.d;
            qt1 qt1Var = st1.D;
            bq6Var.getClass();
            wnc wncVar = new wnc(qt1Var);
            bq6Var.u = wncVar;
            bq6Var.d().g(wncVar);
            return;
        }
        bq6 bq6Var2 = st1Var.d;
        bq6Var2.getClass();
        wnc wncVar2 = new wnc(tncVarF3.b);
        bq6Var2.u = wncVar2;
        bq6Var2.d().g(wncVar2);
        tncVarF3.a.name();
    }

    public aq6 getScreenFlash() {
        return this.c;
    }

    public long getVisibilityRampUpAnimationDurationMillis() {
        return 1000L;
    }

    public void setController(st1 st1Var) {
        gt0.i();
        st1 st1Var2 = this.a;
        if (st1Var2 != null && st1Var2 != st1Var) {
            setScreenFlashUiInfo(null);
        }
        this.a = st1Var;
        if (st1Var == null) {
            return;
        }
        gt0.i();
        if (st1Var.d.H() == 3 && this.b == null) {
            throw new IllegalStateException("No window set despite setting FLASH_MODE_SCREEN in CameraController");
        }
        setScreenFlashUiInfo(getScreenFlash());
    }

    public void setScreenFlashWindow(Window window) {
        gt0.i();
        if (this.b != window) {
            this.c = window == null ? null : new unc(this);
        }
        this.b = window;
        setScreenFlashUiInfo(getScreenFlash());
    }
}
