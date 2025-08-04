package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class lm4 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ lm4(Object obj, long j, String str, int i) {
        this.a = i;
        this.o = obj;
        this.b = j;
        this.c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        aec aecVar;
        switch (this.a) {
            case 0:
                nm4 nm4Var = (nm4) this.o;
                th thVar = nm4Var.c;
                aec aecVar2 = nm4Var.a;
                yz5 yz5VarF = thVar.f();
                yz5VarF.j(1, this.b);
                String str = (String) this.c;
                if (str == null) {
                    yz5VarF.W(2);
                } else {
                    yz5VarF.f(2, str);
                }
                try {
                    aecVar2.c();
                    try {
                        yz5VarF.n();
                        aecVar2.r();
                        thVar.u(yz5VarF);
                        return null;
                    } finally {
                        aecVar2.l();
                    }
                } catch (Throwable th) {
                    thVar.u(yz5VarF);
                    throw th;
                }
            case 1:
                StringBuilder sbL = hr1.l("DELETE FROM messages WHERE chat_id = ? AND id in (");
                List<Long> list = (List) this.c;
                a06.e(sbL, list.size());
                sbL.append(")");
                String string = sbL.toString();
                cw8 cw8Var = (cw8) this.o;
                yz5 yz5VarD = cw8Var.a.d(string);
                yz5VarD.j(1, this.b);
                int i = 2;
                for (Long l : list) {
                    if (l == null) {
                        yz5VarD.W(i);
                    } else {
                        yz5VarD.j(i, l.longValue());
                    }
                    i++;
                }
                aec aecVar3 = cw8Var.a;
                aecVar3.c();
                try {
                    yz5VarD.n();
                    aecVar3.r();
                    aecVar3.l();
                    return jue.a;
                } catch (Throwable th2) {
                    aecVar3.l();
                    throw th2;
                }
            case 2:
                udc udcVar = (udc) this.o;
                tdc tdcVar = udcVar.f;
                aecVar = udcVar.a;
                yz5 yz5VarF2 = tdcVar.f();
                yz5VarF2.j(1, this.b);
                String str2 = (String) this.c;
                if (str2 == null) {
                    yz5VarF2.W(2);
                } else {
                    yz5VarF2.f(2, str2);
                }
                try {
                    aecVar.c();
                    try {
                        yz5VarF2.m();
                        aecVar.r();
                        tdcVar.u(yz5VarF2);
                        return jue.a;
                    } finally {
                    }
                } catch (Throwable th3) {
                    tdcVar.u(yz5VarF2);
                    throw th3;
                }
            default:
                StringBuilder sbL2 = hr1.l("DELETE FROM folder_and_chats WHERE folderId IN (");
                Collection<String> collection = (Collection) this.c;
                int size = collection.size();
                a06.e(sbL2, size);
                sbL2.append(") AND chatId = ");
                sbL2.append("?");
                String string2 = sbL2.toString();
                udc udcVar2 = (udc) this.o;
                yz5 yz5VarD2 = udcVar2.a.d(string2);
                int i2 = 1;
                for (String str3 : collection) {
                    if (str3 == null) {
                        yz5VarD2.W(i2);
                    } else {
                        yz5VarD2.f(i2, str3);
                    }
                    i2++;
                }
                yz5VarD2.j(size + 1, this.b);
                aecVar = udcVar2.a;
                aecVar.c();
                try {
                    yz5VarD2.n();
                    aecVar.r();
                    aecVar.l();
                    return jue.a;
                } finally {
                }
        }
    }

    public /* synthetic */ lm4(Object obj, Collection collection, long j, int i) {
        this.a = i;
        this.o = obj;
        this.c = collection;
        this.b = j;
    }
}
