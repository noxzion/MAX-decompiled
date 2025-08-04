package defpackage;

import android.graphics.Point;

/* loaded from: classes2.dex */
public final /* synthetic */ class hl7 implements ml7 {
    public final /* synthetic */ jl7 a;

    public /* synthetic */ hl7(jl7 jl7Var) {
        this.a = jl7Var;
    }

    @Override // defpackage.ml7
    public void a(int i, int i2) {
        pnc pncVar = this.a.t;
        if (pncVar != null) {
            Point pointA = d59.a(i, i2);
            pncVar.a(pointA.x, pointA.y);
        }
    }
}
