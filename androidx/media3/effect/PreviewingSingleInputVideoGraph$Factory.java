package androidx.media3.effect;

import android.content.Context;
import defpackage.c93;
import defpackage.e8c;
import defpackage.k4f;
import defpackage.lk9;
import defpackage.m3b;
import defpackage.n3b;
import defpackage.pv0;
import defpackage.u2b;
import defpackage.uw7;
import defpackage.z23;
import defpackage.z4f;

/* loaded from: classes.dex */
public final class PreviewingSingleInputVideoGraph$Factory implements n3b {
    public final k4f a;

    public PreviewingSingleInputVideoGraph$Factory(k4f k4fVar) {
        this.a = k4fVar;
    }

    @Override // defpackage.n3b
    public final m3b a(Context context, z23 z23Var, z4f z4fVar, c93 c93Var, e8c e8cVar) {
        pv0 pv0Var = pv0.o;
        u2b u2bVar = null;
        for (int i = 0; i < e8cVar.o; i++) {
            uw7 uw7Var = (uw7) e8cVar.get(i);
            if (uw7Var instanceof u2b) {
                u2bVar = (u2b) uw7Var;
            }
        }
        return new m3b(context, this.a, z23Var, z4fVar, pv0Var, c93Var, lk9.Z, false, u2bVar, 0L);
    }
}
