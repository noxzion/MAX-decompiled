package defpackage;

import ru.ok.android.externcalls.sdk.audio.ProximityTracker;

/* loaded from: classes.dex */
public final class nib implements ProximityTracker {
    public final t97 a;

    public nib(t97 t97Var) {
        this.a = t97Var;
    }

    @Override // ru.ok.android.externcalls.sdk.audio.ProximityTracker
    public final boolean getCanUseSpeaker() {
        t97 t97Var = this.a;
        return (((mib) t97Var.getValue()).f == null || ((mib) t97Var.getValue()).e) ? false : true;
    }

    @Override // ru.ok.android.externcalls.sdk.audio.ProximityTracker
    public final void startTrackingProximity() {
        ((mib) this.a.getValue()).a();
    }

    @Override // ru.ok.android.externcalls.sdk.audio.ProximityTracker
    public final void stopTrackingProximity() {
        ((mib) this.a.getValue()).b();
    }
}
