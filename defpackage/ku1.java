package defpackage;

import android.util.ArrayMap;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;

/* loaded from: classes.dex */
public final class ku1 {
    public final ibe a;
    public final ArrayMap b = new ArrayMap(4);

    public ku1(lu1 lu1Var) {
        this.a = lu1Var;
    }

    public final et1 a(String str) {
        et1 et1Var;
        synchronized (this.b) {
            et1Var = (et1) this.b.get(str);
            if (et1Var == null) {
                try {
                    et1 et1Var2 = new et1(this.a.E(str), str);
                    this.b.put(str, et1Var2);
                    et1Var = et1Var2;
                } catch (AssertionError e) {
                    throw new CameraAccessExceptionCompat(e.getMessage(), e);
                }
            }
        }
        return et1Var;
    }
}
