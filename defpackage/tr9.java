package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class tr9 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;
    public final /* synthetic */ ur9 c;

    public /* synthetic */ tr9(ur9 ur9Var, ArrayList arrayList, int i) {
        this.a = i;
        this.c = ur9Var;
        this.b = arrayList;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        aec aecVar;
        switch (this.a) {
            case 0:
                ur9 ur9Var = this.c;
                aecVar = ur9Var.a;
                aecVar.c();
                try {
                    ur9Var.b.B(this.b);
                    aecVar.r();
                    aecVar.l();
                    return jue.a;
                } finally {
                }
            default:
                StringBuilder sbL = hr1.l("DELETE FROM notifications_tracker_messages WHERE chat_id||'_'||message_id in (");
                List<String> list = this.b;
                a06.e(sbL, list.size());
                sbL.append(")");
                String string = sbL.toString();
                ur9 ur9Var2 = this.c;
                yz5 yz5VarD = ur9Var2.a.d(string);
                int i = 1;
                for (String str : list) {
                    if (str == null) {
                        yz5VarD.W(i);
                    } else {
                        yz5VarD.f(i, str);
                    }
                    i++;
                }
                aecVar = ur9Var2.a;
                aecVar.c();
                try {
                    Integer numValueOf = Integer.valueOf(yz5VarD.n());
                    aecVar.r();
                    return numValueOf;
                } finally {
                }
        }
    }
}
