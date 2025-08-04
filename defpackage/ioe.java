package defpackage;

/* loaded from: classes2.dex */
public final class ioe implements xwb {
    public final aoe a;
    public final xwb b;

    public ioe(aoe aoeVar, xwb xwbVar) {
        this.a = aoeVar;
        this.b = xwbVar;
    }

    @Override // defpackage.xwb
    public final void log(String str, String str2) {
        this.b.log(str, str2);
    }

    @Override // defpackage.xwb
    public final void logException(String str, String str2, Throwable th) {
        this.b.logException(str, str2, th);
    }

    @Override // defpackage.xwb
    public final void reportException(String str, String str2, Throwable th) {
        this.b.reportException(str, str2, th);
        aoe aoeVar = this.a;
        aoeVar.getClass();
        try {
            ((tne) aoeVar.b.getValue()).a(null, th);
        } catch (Throwable unused) {
        }
    }
}
