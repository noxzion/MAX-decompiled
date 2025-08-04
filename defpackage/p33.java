package defpackage;

/* loaded from: classes.dex */
public final class p33 extends b97 implements i26 {
    public static final p33 b = new p33(2, 0);
    public static final p33 c = new p33(2, 1);
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p33(int i, int i2) {
        super(i);
        this.a = i2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        q33 q33Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                fu3 fu3Var = (fu3) obj2;
                if (str.length() == 0) {
                    return fu3Var.toString();
                }
                return str + ", " + fu3Var;
            default:
                fu3 fu3Var2 = (fu3) obj2;
                hu3 hu3VarMinusKey = ((hu3) obj).minusKey(fu3Var2.getKey());
                bw4 bw4Var = bw4.a;
                if (hu3VarMinusKey == bw4Var) {
                    return fu3Var2;
                }
                cqc cqcVar = cqc.c;
                fr3 fr3Var = (fr3) hu3VarMinusKey.get(cqcVar);
                if (fr3Var == null) {
                    q33Var = new q33(hu3VarMinusKey, fu3Var2);
                } else {
                    hu3 hu3VarMinusKey2 = hu3VarMinusKey.minusKey(cqcVar);
                    if (hu3VarMinusKey2 == bw4Var) {
                        return new q33(fu3Var2, fr3Var);
                    }
                    q33Var = new q33(new q33(hu3VarMinusKey2, fu3Var2), fr3Var);
                }
                return q33Var;
        }
    }
}
