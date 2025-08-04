package defpackage;

import android.hardware.camera2.CaptureResult;
import java.util.ArrayList;

/* loaded from: classes.dex */
public interface ws1 {
    default void c(m25 m25Var) {
        int i;
        int iG = g();
        if (iG == 1) {
            return;
        }
        int iT = hr1.t(iG);
        if (iT == 1) {
            i = 32;
        } else if (iT == 2) {
            i = 0;
        } else {
            if (iT != 3) {
                if (iG != 1 && iG != 2 && iG != 3 && iG != 4) {
                    throw null;
                }
                return;
            }
            i = 1;
        }
        int i2 = i & 1;
        ArrayList arrayList = m25Var.a;
        if (i2 == 1) {
            m25Var.c("LightSource", String.valueOf(4), arrayList);
        }
        m25Var.c("Flash", String.valueOf(i), arrayList);
    }

    s9e e();

    us1 f();

    int g();

    long getTimestamp();

    ss1 m();

    default CaptureResult o() {
        return null;
    }

    ts1 s();
}
