package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class zve implements j6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ fwe b;

    public /* synthetic */ zve(fwe fweVar, int i) {
        this.a = i;
        this.b = fweVar;
    }

    @Override // defpackage.j6
    public final void run() {
        fwe fweVar = this.b;
        switch (this.a) {
            case 0:
                udd.p("ewe", "getUploadFromRepository: upload not found in cache,  uploadData=%s", fweVar);
                break;
            default:
                udd.n("ewe", "removeUploadFromRepository: finished for data=" + fweVar);
                break;
        }
    }
}
