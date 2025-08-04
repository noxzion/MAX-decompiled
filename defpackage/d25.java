package defpackage;

import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class d25 implements Callable {
    public final /* synthetic */ int a = 0;
    public final Object b;
    public final Object c;
    public final Object o;

    public d25(Callable callable, z15 z15Var, a25 a25Var) {
        this.b = callable;
        this.c = z15Var;
        this.o = a25Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                a25 a25Var = (a25) this.o;
                long jA = ((z15) this.c).a();
                try {
                    return ((Callable) this.b).call();
                } finally {
                    a25Var.a(jA);
                }
            default:
                StringBuilder sbL = hr1.l("DELETE FROM folder_and_chats WHERE folderId = ? AND chatId IN (");
                List<Long> list = (List) this.b;
                a06.e(sbL, list.size());
                sbL.append(")");
                String string = sbL.toString();
                udc udcVar = (udc) this.o;
                yz5 yz5VarD = udcVar.a.d(string);
                String str = (String) this.c;
                if (str == null) {
                    yz5VarD.W(1);
                } else {
                    yz5VarD.f(1, str);
                }
                int i = 2;
                for (Long l : list) {
                    if (l == null) {
                        yz5VarD.W(i);
                    } else {
                        yz5VarD.j(i, l.longValue());
                    }
                    i++;
                }
                aec aecVar = udcVar.a;
                aecVar.c();
                try {
                    yz5VarD.n();
                    aecVar.r();
                    aecVar.l();
                    return jue.a;
                } catch (Throwable th) {
                    aecVar.l();
                    throw th;
                }
        }
    }

    public d25(udc udcVar, List list, String str) {
        this.o = udcVar;
        this.b = list;
        this.c = str;
    }
}
