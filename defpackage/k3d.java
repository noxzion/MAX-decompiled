package defpackage;

/* loaded from: classes2.dex */
public final class k3d {
    public final bde a;

    public k3d(cde cdeVar) {
        bde bdeVar = cdeVar instanceof bde ? (bde) cdeVar : null;
        this.a = bdeVar == null ? new bde(cdeVar) : bdeVar;
    }

    public final Thread a(String str, Runnable runnable) {
        return this.a.a(str).newThread(runnable);
    }
}
