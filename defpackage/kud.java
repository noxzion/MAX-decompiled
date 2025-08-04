package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class kud implements j26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ nud b;

    public /* synthetic */ kud(nud nudVar, int i) {
        this.a = i;
        this.b = nudVar;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public final Object mo45apply(Object obj) {
        List list = (List) obj;
        switch (this.a) {
            case 0:
                nud nudVar = this.b;
                nudVar.getClass();
                return new w63(new au9(ms9.j(list), new xsd(25), 3).v(), 2, new kud(nudVar, 1));
            default:
                return new w63(this.b.a.n().h(new xsd(24)), 2, new d52(27, list));
        }
    }
}
