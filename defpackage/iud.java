package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class iud implements j26, of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ lud b;

    public /* synthetic */ iud(lud ludVar, int i) {
        this.a = i;
        this.b = ludVar;
    }

    @Override // defpackage.of3
    public void accept(Object obj) throws InterruptedException {
        List list = (List) obj;
        nud nudVar = this.b.a;
        nudVar.getClass();
        iu7.a0(new w63(new au9(ms9.j(list), new xsd(25), 3).v(), 2, new kud(nudVar, 1)).l(), z3d.j, new d52(26, list), new b95(6, list));
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 0:
                this.b.getClass();
                return lud.e((ytd) obj);
            default:
                bud budVar = (bud) obj;
                lud ludVar = this.b;
                ludVar.getClass();
                return ((zsd) ludVar.b).b(budVar.h).h(new joc(ludVar, 3, budVar));
        }
    }
}
