package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public final /* synthetic */ class m52 implements of3 {
    public final /* synthetic */ long X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ t52 a;
    public final /* synthetic */ Set b;
    public final /* synthetic */ eb2 c;
    public final /* synthetic */ int o;
    public final /* synthetic */ long w0;

    public /* synthetic */ m52(t52 t52Var, Set set, eb2 eb2Var, int i, long j, int i2, long j2, long j3) {
        this.a = t52Var;
        this.b = set;
        this.c = eb2Var;
        this.o = i;
        this.X = j;
        this.Y = i2;
        this.Z = j2;
        this.w0 = j3;
    }

    @Override // defpackage.of3
    public final void accept(Object obj) {
        y52 y52Var = (y52) obj;
        t52 t52Var = this.a;
        t52Var.getClass();
        Set set = this.b;
        a62 a62VarA = t52.G(y52Var, set).a();
        eb2 eb2Var = this.c;
        a62VarA.a = eb2Var.X;
        boolean zIsEmpty = eb2Var.c().isEmpty();
        int i = this.o;
        int i2 = this.Y;
        long j = this.w0;
        if (zIsEmpty) {
            long j2 = this.X;
            if (i > 0) {
                a62VarA.b = j2;
            }
            if (i2 > 0) {
                a62VarA.c = j2;
            }
        } else {
            a62VarA.X = oyb.v((List) a62VarA.X, eb2Var.c(), this.Z, i, 0L, i2, 0L);
            nj4 nj4Var = t52Var.s;
            if (i > 0 && eb2Var.c().size() < i) {
                udd.q("t52", "onChatMediaNew firstMessageUpdate");
                vo8 vo8VarJ = ((to8) nj4Var.get()).j(j, ((ym8) eb2Var.c().get(0)).a);
                if (vo8VarJ != null) {
                    a62VarA.b = vo8VarJ.b;
                } else {
                    udd.R("t52", null, "onChatMediaNew can't find message to update firstMessage", Arrays.copyOf(new Object[0], 0));
                }
            }
            if (i2 > 0 && eb2Var.c().size() < i2) {
                udd.q("t52", "onChatMediaNew lastMessageUpdate");
                vo8 vo8VarJ2 = ((to8) nj4Var.get()).j(j, ((ym8) eb2Var.c().get(eb2Var.c().size() - 1)).a);
                if (vo8VarJ2 != null) {
                    a62VarA.c = vo8VarJ2.b;
                } else {
                    udd.R("t52", null, "onChatMediaNew can't find message to update lastMessage", Arrays.copyOf(new Object[0], 0));
                }
            }
        }
        t52Var.I(j).setValue(new s78(eb2Var.Z, eb2Var.Y, set, j));
        t52.a0(y52Var, set, a62VarA.a());
    }
}
