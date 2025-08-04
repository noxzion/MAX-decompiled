package defpackage;

/* loaded from: classes2.dex */
public final class jhc implements ihc {
    public final xwb a;

    public jhc(xwb xwbVar) {
        if (xwbVar == null) {
            throw new IllegalArgumentException("Illegal 'logger' value: null");
        }
        this.a = xwbVar;
    }

    @Override // defpackage.ihc
    public final void a(int i, byte[] bArr) {
        int i2 = cxf.a[hr1.t(i)];
        this.a.log("RtcNotifications", "<- ".concat(i2 != 1 ? i2 != 2 ? "<unknown>" : tf6.a(bArr) : new String(bArr)));
    }

    @Override // defpackage.ihc
    public final void b(hhc hhcVar) {
        this.a.log("RtcNotifications", "<- " + hhcVar);
    }

    @Override // defpackage.ihc
    public final void c(Throwable th) {
        this.a.log("RtcNotifications", "<- " + th);
    }
}
