package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class hsf extends gsf {
    public hsf(nsf nsfVar, WindowInsets windowInsets) {
        super(nsfVar, windowInsets);
    }

    @Override // defpackage.lsf
    public nsf a() {
        return nsf.f(null, this.c.consumeDisplayCutout());
    }

    @Override // defpackage.lsf
    public ri4 e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new ri4(displayCutout);
    }

    @Override // defpackage.lsf
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hsf)) {
            return false;
        }
        hsf hsfVar = (hsf) obj;
        return Objects.equals(this.c, hsfVar.c) && Objects.equals(this.g, hsfVar.g);
    }

    @Override // defpackage.lsf
    public int hashCode() {
        return this.c.hashCode();
    }
}
