package defpackage;

import java.util.HashMap;

/* loaded from: classes2.dex */
public final class qad extends fy {
    public final String X;
    public final String Y;
    public final String Z;
    public final long o;
    public final String w0;
    public final fpa x0;
    public final fy y0;

    public qad(long j, String str, String str2, String str3, String str4, fpa fpaVar, fy fyVar, boolean z, boolean z2) {
        super(e00.SHARE, z, z2);
        this.o = j;
        this.X = str;
        this.Y = str2;
        this.Z = str3;
        this.w0 = str4;
        this.x0 = fpaVar;
        this.y0 = fyVar;
    }

    @Override // defpackage.fy
    public final HashMap a() {
        HashMap mapA = super.a();
        mapA.put("shareId", Long.valueOf(this.o));
        mapA.put("url", this.X);
        return mapA;
    }
}
