package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class iee implements j26, v1b {
    public final /* synthetic */ jee a;
    public final /* synthetic */ List b;

    public /* synthetic */ iee(jee jeeVar, List list) {
        this.a = jeeVar;
        this.b = list;
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        jee jeeVar = this.a;
        jeeVar.getClass();
        if (!((Boolean) obj).booleanValue()) {
            return c73.a;
        }
        iee ieeVar = new iee(jeeVar, this.b);
        ajb ajbVar = jeeVar.c;
        ajbVar.getClass();
        return new iu9(new ps9(ajbVar, ieeVar, 3));
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        this.a.getClass();
        List list = this.b;
        return !((Boolean) new mhd(new mv9(2, new rz3(r3, 7, list)), new d52(28, list), 2).h(new kce(8)).e()).booleanValue();
    }
}
