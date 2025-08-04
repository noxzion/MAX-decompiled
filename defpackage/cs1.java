package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class cs1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cs1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final void a() {
        switch (this.a) {
            case 0:
                ((sn1) this.b).b(null);
                return;
            default:
                wnc wncVar = (wnc) this.b;
                synchronized (wncVar.b) {
                    wncVar.c();
                }
                return;
        }
    }
}
