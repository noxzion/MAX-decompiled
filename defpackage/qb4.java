package defpackage;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;

/* loaded from: classes.dex */
public final class qb4 implements Spatializer$OnSpatializerStateChangedListener {
    public final /* synthetic */ bc4 a;

    public qb4(bc4 bc4Var) {
        this.a = bc4Var;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
        bc4 bc4Var = this.a;
        kga kgaVar = bc4.j;
        bc4Var.g();
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
        bc4 bc4Var = this.a;
        kga kgaVar = bc4.j;
        bc4Var.g();
    }
}
