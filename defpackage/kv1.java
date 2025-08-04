package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class kv1 implements cw9, u26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ u16 b;

    public /* synthetic */ kv1(int i, u16 u16Var) {
        this.a = i;
        this.b = u16Var;
    }

    @Override // defpackage.cw9
    public final /* synthetic */ void a(Object obj) {
        switch (this.a) {
            case 0:
                this.b.invoke(obj);
                break;
            default:
                this.b.invoke(obj);
                break;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                if ((obj instanceof cw9) && (obj instanceof u26)) {
                    break;
                }
                break;
            default:
                if ((obj instanceof cw9) && (obj instanceof u26)) {
                    break;
                }
                break;
        }
        return hhd.f(getFunctionDelegate(), ((u26) obj).getFunctionDelegate());
    }

    @Override // defpackage.u26
    public final n26 getFunctionDelegate() {
        switch (this.a) {
        }
        return this.b;
    }

    public final int hashCode() {
        switch (this.a) {
        }
        return getFunctionDelegate().hashCode();
    }
}
