package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class nic implements h73, bid {
    public final /* synthetic */ ou3 a = ha6.a;
    public final /* synthetic */ hu3 b;
    public final /* synthetic */ i26 c;

    public /* synthetic */ nic(hu3 hu3Var, ip3 ip3Var) {
        this.b = hu3Var;
        this.c = ip3Var;
    }

    @Override // defpackage.h73
    public void b(x63 x63Var) {
        mic micVar = new mic(xie.x(this.a, this.b), x63Var, 0);
        bj4.d(x63Var, new bw1(new lic(micVar)));
        micVar.start(ru3.a, micVar, this.c);
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) {
        mic micVar = new mic(xie.x(this.a, this.b), ihdVar, 1);
        bj4.d(ihdVar, new bw1(new lic(micVar)));
        micVar.start(ru3.a, micVar, this.c);
    }

    public /* synthetic */ nic(hu3 hu3Var, x8e x8eVar) {
        this.b = hu3Var;
        this.c = x8eVar;
    }
}
