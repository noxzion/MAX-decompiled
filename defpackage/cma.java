package defpackage;

/* loaded from: classes2.dex */
public final class cma {
    public final boolean a;
    public final boolean b;
    public final String c;
    public final String d;
    public final Integer e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final bma j;
    public final boolean k;
    public final String l;

    public cma(boolean z, boolean z2, String str, String str2, Integer num, boolean z3, boolean z4, boolean z5, boolean z6, bma bmaVar, boolean z7, String str3) {
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = str2;
        this.e = num;
        this.f = z3;
        this.g = z4;
        this.h = z5;
        this.i = z6;
        this.j = bmaVar;
        this.k = z7;
        this.l = str3;
    }

    public static String a(boolean z) {
        return hr1.g(hr1.g(hr1.g(!z ? "CallsSDK-Audio-OpusNOLACE/Enabled/" : "", "WebRTC-AdjustOpusBandwidth/Enabled/"), "CallsSDK-DREDLowBitrate/Enabled/"), "WebRTC-Audio-StableTargetAdaptation/Enabled/");
    }

    public final ama b() {
        Integer num;
        bma bmaVar = this.j;
        if (bmaVar != null) {
            ama amaVar = (!bmaVar.a || bmaVar.f == null || (num = bmaVar.e) == null) ? null : new ama(Integer.valueOf(a24.X(num.intValue() / 1000.0f)), Integer.valueOf(a24.X(num.intValue() / 1000.0f)), Boolean.TRUE, null, null, null);
            if (amaVar != null) {
                return amaVar;
            }
        }
        return new ama(null, null, null, null, null, null);
    }
}
