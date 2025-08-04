package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public final class wu3 extends n07 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wu3(String[] strArr, Object obj, int i) {
        super(strArr);
        this.b = i;
        this.c = obj;
    }

    @Override // defpackage.n07
    public final void a(Set set) {
        switch (this.b) {
            case 0:
                ((i02) this.c).n(jue.a);
                break;
            case 1:
                hr hrVarU = hr.U();
                cfc cfcVar = ((dfc) this.c).u;
                if (!hrVarU.V()) {
                    hrVarU.W(cfcVar);
                    break;
                } else {
                    cfcVar.run();
                    break;
                }
            default:
                ((at9) ((qt9) this.c)).c(js.c);
                break;
        }
    }
}
