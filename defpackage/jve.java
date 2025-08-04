package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class jve extends ol implements qce, tna {
    public static final /* synthetic */ int w0 = 0;
    public final long X;
    public final long Y;
    public final boolean Z;
    public final long o;

    public jve(long j, long j2, long j3, long j4, boolean z) {
        super(j);
        this.o = j2;
        this.X = j3;
        this.Y = j4;
        this.Z = z;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        udd.q("jve", "onSuccess: " + ((q89) lbeVar));
        vo8 vo8VarQ = p().q(this.X);
        if (vo8VarQ == null) {
            return;
        }
        if (vo8VarQ.z0 == ls8.DELETED) {
            return;
        }
        p().x(vo8VarQ, bp8.Y);
        l().c(new ove(this.o, this.X, 0));
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        udd.p("jve", "onFail", uaeVar);
        vo8 vo8VarQ = p().q(this.X);
        if (vo8VarQ == null) {
            return;
        }
        if (vo8VarQ.z0 == ls8.DELETED || iu7.F(uaeVar.b)) {
            return;
        }
        f();
        l().c(new jh0(this.a, uaeVar));
    }

    @Override // defpackage.tna
    public final int e() {
        long j;
        long j2;
        Object next;
        List listH = t().h(this.a, una.f1);
        ArrayList arrayList = new ArrayList();
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            jve jveVar = (jve) ((zde) it.next()).f;
            if (jveVar != null) {
                arrayList.add(jveVar);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            j = this.X;
            j2 = this.o;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it2.next();
            jve jveVar2 = (jve) next;
            if (jveVar2.o == j2 && jveVar2.X == j) {
                break;
            }
        }
        if (((jve) next) != null) {
            udd.q("jve", "onPreExecute: found later task, REMOVE");
            return 3;
        }
        vo8 vo8VarQ = p().q(j);
        i22 i22VarB = m().B(j2);
        if (vo8VarQ != null) {
            if (vo8VarQ.z0 != ls8.DELETED && i22VarB != null && (i22VarB.A() || i22VarB.O())) {
                if (vo8VarQ.c == 0) {
                    udd.q("jve", "onPreExecute: message serverId == 0, REMOVE");
                    return 3;
                }
                if (i22VarB.b.a != 0 || m().P(i22VarB)) {
                    return 1;
                }
                udd.q("jve", "onPreExecute: chat serverId == 0, SKIP");
                return 2;
            }
        }
        udd.q("jve", "onPreExecute: message or chat not found, REMOVE");
        return 3;
    }

    @Override // defpackage.tna
    public final void f() {
        t().d(this.a);
        vo8 vo8VarQ = p().q(this.X);
        if (vo8VarQ != null) {
            p().x(vo8VarQ, bp8.w0);
            l().c(new ove(this.o, this.X, 0));
        }
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.UpdateFireTimeProtoTask updateFireTimeProtoTask = new Tasks.UpdateFireTimeProtoTask();
        updateFireTimeProtoTask.requestId = this.a;
        updateFireTimeProtoTask.chatId = this.o;
        updateFireTimeProtoTask.messageId = this.X;
        updateFireTimeProtoTask.fireTime = this.Y;
        updateFireTimeProtoTask.notifySender = this.Z;
        return gr8.toByteArray(updateFireTimeProtoTask);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.f1;
    }

    @Override // defpackage.ol
    public final ibe i() {
        i22 i22VarB;
        vo8 vo8VarQ = p().q(this.X);
        if (vo8VarQ == null || (i22VarB = m().B(this.o)) == null) {
            return null;
        }
        long j = i22VarB.b.a;
        zy zyVarF = fu7.f(vo8VarQ.D0);
        if (zyVarF == null) {
            zyVarF = new zy();
        }
        zy zyVar = zyVarF;
        List list = vo8VarQ.V0;
        return new pn2(j, vo8VarQ.c, vo8VarQ.w0, zyVar, list != null ? fu7.v(list) : null, new nd4(this.Y, this.Z));
    }
}
