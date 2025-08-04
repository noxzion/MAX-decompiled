package defpackage;

import android.content.Context;
import java.io.IOException;

/* loaded from: classes2.dex */
public final class sma {
    public final vf4 a;
    public final boolean b;

    public sma(Context context) throws IOException {
        vf4 vf4VarD = swb.D(context);
        this.a = vf4VarD;
        this.b = vf4VarD.compareTo(vf4.o) >= 0;
    }

    public final String toString() {
        return i0e.D("\n        PerformanceConfig(\n            perfClass=" + this.a + ",\n        )\n    ");
    }
}
