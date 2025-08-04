package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class chc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ dhc b;
    public final /* synthetic */ long c;

    public /* synthetic */ chc(dhc dhcVar, long j, int i) {
        this.a = i;
        this.b = dhcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                dhc dhcVar = this.b;
                dhcVar.m.offer(Long.valueOf(this.c));
                dhcVar.b();
                break;
            default:
                dhc dhcVar2 = this.b;
                dhcVar2.getClass();
                dhcVar2.f.post(new chc(dhcVar2, this.c, 0));
                break;
        }
    }
}
