package defpackage;

import ru.ok.android.externcalls.sdk.audio.CallsAudioDeviceInfo;

/* loaded from: classes.dex */
public final class h31 implements l31 {
    public final CallsAudioDeviceInfo a;
    public final int b = o1a.H;
    public final int c = n1a.s0;
    public final int d = n1a.E0;
    public final hge e;
    public final hge f;

    public h31(CallsAudioDeviceInfo callsAudioDeviceInfo) {
        this.a = callsAudioDeviceInfo;
        hge hgeVar = new hge(r1a.a2);
        this.e = hgeVar;
        this.f = hgeVar;
    }

    @Override // defpackage.l31
    public final int a() {
        return this.c;
    }

    @Override // defpackage.l31
    public final CallsAudioDeviceInfo b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h31) && hhd.f(this.a, ((h31) obj).a);
    }

    @Override // defpackage.l31
    public final mge getContentDescription() {
        return this.f;
    }

    @Override // defpackage.l31
    public final int getIcon() {
        return this.d;
    }

    @Override // defpackage.l31
    public final int getId() {
        return this.b;
    }

    @Override // defpackage.l31
    public final mge getTitle() {
        return this.e;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Earpiece(device=" + this.a + ")";
    }
}
